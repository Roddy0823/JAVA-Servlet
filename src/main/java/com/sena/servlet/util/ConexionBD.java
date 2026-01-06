package com.sena.servlet.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase de utilidad para gestionar la conexión a la base de datos SQLite.
 * Utiliza el patrón Singleton para obtener la conexión.
 */
public class ConexionBD {
    // Definimos la URL de conexión a la base de datos SQLite
    // El archivo 'pensum_manager.db' se creará en el directorio raíz del proyecto
    private static final String URL = "jdbc:sqlite:pensum_manager.db";

    /**
     * Obtiene una conexión activa a la base de datos.
     * 
     * @return Objeto Connection de JDBC.
     * @throws SQLException Si ocurre un error de conexión o no se encuentra el
     *                      driver.
     */
    public static Connection getConexion() throws SQLException {
        try {
            // Cargamos el driver de SQLite
            Class.forName("org.sqlite.JDBC");
            // Retornamos la conexión establecida
            return DriverManager.getConnection(URL);
        } catch (ClassNotFoundException e) {
            throw new SQLException("El Driver JDBC para SQLite no fue encontrado.", e);
        }
    }
}
