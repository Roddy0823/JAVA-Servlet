<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
		<!DOCTYPE html>
		<html>

		<head>
			<title>Gestor de Pensum - Estudiantes</title>
			<link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
				integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T"
				crossorigin="anonymous">
		</head>

		<body>

			<header>
				<nav class="navbar navbar-expand-md navbar-dark" style="background-color: #39adb5">
					<div>
						<a href="<%=request.getContextPath()%>/" class="navbar-brand"> App Gestor de Pensum </a>
					</div>

					<ul class="navbar-nav">
						<li><a href="<%=request.getContextPath()%>/lista" class="nav-link">Estudiantes</a></li>
					</ul>
				</nav>
			</header>
			<br>

			<div class="container">
				<h3 class="text-center">Lista de Estudiantes</h3>
				<hr>
				<div class="container text-left">

					<a href="<%=request.getContextPath()%>/nuevo" class="btn btn-success">Agregar Estudiante</a>
				</div>
				<br>
				<table class="table table-bordered">
					<thead>
						<tr>
							<th>ID</th>
							<th>Nombre</th>
							<th>Correo</th>
							<th>Semestre</th>
							<th>Acciones</th>
						</tr>
					</thead>
					<tbody>
						<!-- Iteramos sobre la lista de estudiantes usando JSTL -->
						<c:forEach var="estudiante" items="${listaEstudiantes}">
							<tr>
								<td>
									<c:out value="${estudiante.id}" />
								</td>
								<td>
									<c:out value="${estudiante.nombre}" />
								</td>
								<td>
									<c:out value="${estudiante.correo}" />
								</td>
								<td>
									<c:out value="${estudiante.semestre}" />
								</td>
								<td>
									<a href="editar?id=<c:out value='${estudiante.id}' />"
										class="btn btn-warning">Editar</a>
									&nbsp;&nbsp;&nbsp;&nbsp;
									<a href="eliminar?id=<c:out value='${estudiante.id}' />"
										class="btn btn-danger">Eliminar</a>
								</td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>
		</body>

		</html>