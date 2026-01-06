<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
		<!DOCTYPE html>
		<html>

		<head>
			<title>Gestor de Pensum - Registro</title>
			<link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
				integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T"
				crossorigin="anonymous">
		</head>

		<body>

			<header>
				<nav class="navbar navbar-expand-md navbar-dark" style="background-color: #39adb5">
					<div>
						<a href="https://www.sena.edu.co" class="navbar-brand"> App Gestor de Pensum </a>
					</div>
				</nav>
			</header>
			<br>
			<div class="container col-md-5">
				<div class="card">
					<div class="card-body">
						<form action="insertar" method="post">
							<caption>
								<h2>
									Registrar Estudiante
								</h2>
							</caption>

							<fieldset class="form-group">
								<label>Nombre</label> <input type="text" class="form-control" name="nombre"
									required="required">
							</fieldset>

							<fieldset class="form-group">
								<label>Correo</label> <input type="email" class="form-control" name="correo"
									required="required">
							</fieldset>

							<fieldset class="form-group">
								<label>Semestre</label> <input type="number" class="form-control" name="semestre"
									required="required">
							</fieldset>

							<button type="submit" class="btn btn-success">Guardar</button>
						</form>
					</div>
				</div>
			</div>
		</body>

		</html>