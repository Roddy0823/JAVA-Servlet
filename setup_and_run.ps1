$ErrorActionPreference = "Stop"

# URLs for dependencies (Using Archive to ensure stability)
$mavenUrl = "https://archive.apache.org/dist/maven/maven-3/3.9.6/binaries/apache-maven-3.9.6-bin.zip"
$tomcatUrl = "https://archive.apache.org/dist/tomcat/tomcat-9/v9.0.85/bin/apache-tomcat-9.0.85.zip"

# Directories
$scriptDir = $PSScriptRoot
$depsDir = Join-Path $scriptDir "deps"
$mavenDir = Join-Path $depsDir "apache-maven-3.9.6"
$tomcatDir = Join-Path $depsDir "apache-tomcat-9.0.85"

# Create deps directory
if (-not (Test-Path $depsDir)) {
    New-Item -ItemType Directory -Force -Path $depsDir | Out-Null
}

# --- 1. Setup Maven ---
if (-not (Test-Path "$mavenDir\bin\mvn.cmd")) {
    Write-Host "Downloading Maven..." -ForegroundColor Cyan
    $mavenZip = Join-Path $depsDir "maven.zip"
    Invoke-WebRequest -Uri $mavenUrl -OutFile $mavenZip
    
    Write-Host "Extracting Maven..." -ForegroundColor Cyan
    Expand-Archive -Path $mavenZip -DestinationPath $depsDir -Force
    Remove-Item $mavenZip
}
else {
    Write-Host "Maven already installed." -ForegroundColor Green
}

# Add Maven to PATH for this session
$env:PATH = "$mavenDir\bin;$env:PATH"
Write-Host "Maven available at: $(Get-Command mvn | Select-Object -ExpandProperty Source)" -ForegroundColor Gray

# --- 2. Setup Tomcat ---
if (-not (Test-Path "$tomcatDir\bin\catalina.bat")) {
    Write-Host "Downloading Tomcat..." -ForegroundColor Cyan
    $tomcatZip = Join-Path $depsDir "tomcat.zip"
    Invoke-WebRequest -Uri $tomcatUrl -OutFile $tomcatZip
    
    Write-Host "Extracting Tomcat..." -ForegroundColor Cyan
    Expand-Archive -Path $tomcatZip -DestinationPath $depsDir -Force
    Remove-Item $tomcatZip
}
else {
    Write-Host "Tomcat already installed." -ForegroundColor Green
}

# --- 3. Build Project ---
Write-Host "Building Project with Maven..." -ForegroundColor Cyan
# Limpieza profunda antes de construir para evitar conflictos de clases antiguas
if (Test-Path "target") {
    Remove-Item -Path "target" -Recurse -Force -ErrorAction SilentlyContinue
}
mvn clean package -DskipTests
if ($LASTEXITCODE -ne 0) {
    Write-Error "Maven Build Failed"
}

# --- 4. Deploy ---
$warFile = Join-Path $scriptDir "target\pensum-manager.war"
if (-not (Test-Path $warFile)) {
    Write-Error "WAR file not found at $warFile"
}

Write-Host "Deploying WAR to Tomcat..." -ForegroundColor Cyan
# Limpiar despliegues anteriores para evitar conflictos (404)
$oldWar = "$tomcatDir\webapps\pensum-manager.war"
$oldDir = "$tomcatDir\webapps\pensum-manager"
if (Test-Path $oldWar) { Remove-Item -Path $oldWar -Force -ErrorAction SilentlyContinue }
if (Test-Path $oldDir) { Remove-Item -Path $oldDir -Recurse -Force -ErrorAction SilentlyContinue }

Copy-Item -Path $warFile -Destination "$tomcatDir\webapps\pensum-manager.war" -Force

# --- 5. Run Tomcat ---
if (-not $env:JAVA_HOME) {
    Write-Host "JAVA_HOME not set. Attempting to detect..." -ForegroundColor Yellow
    try {
        $javaExe = (Get-Command java -ErrorAction Stop).Source
        # Should be ...\bin\java.exe. Go up two levels.
        $javaBin = Split-Path $javaExe -Parent
        $javaHome = Split-Path $javaBin -Parent
        $env:JAVA_HOME = $javaHome
        Write-Host "Set JAVA_HOME to: $env:JAVA_HOME" -ForegroundColor Green
    }
    catch {
        Write-Warning "Could not auto-detect JAVA_HOME. Tomcat might fail if it's not set."
    }
}

# Change port to 8081 to avoid conflicts
$serverXml = Join-Path $tomcatDir "conf\server.xml"
$content = Get-Content $serverXml
if ($content -match 'port="8080"') {
    Write-Host "Changing Tomcat port to 8081..." -ForegroundColor Cyan
    ($content -replace 'port="8080"', 'port="8081"') | Set-Content $serverXml
}

# Matar procesos antiguos en el puerto 8081
$tcpConnection = Get-NetTCPConnection -LocalPort 8081 -ErrorAction SilentlyContinue
if ($tcpConnection) {
    $pidToKill = $tcpConnection.OwningProcess
    Write-Host "Matando proceso antiguo en puerto 8081 (PID: $pidToKill)..." -ForegroundColor Yellow
    Stop-Process -Id $pidToKill -Force -ErrorAction SilentlyContinue
    Start-Sleep -Seconds 2
}

Write-Host "Iniciando Tomcat..." -ForegroundColor Cyan
Write-Host "La aplicación estará disponible en: http://localhost:8081/pensum-manager" -ForegroundColor Green
Write-Host "Presiona Ctrl+C para detener." -ForegroundColor Yellow

# Execute Catalina run (blocks the console so we can see logs)
$env:CATALINA_HOME = $tomcatDir
& "$tomcatDir\bin\catalina.bat" run
