<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<title>Pensum Manager - Register</title>
<link rel="stylesheet"
	href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
	integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T"
	crossorigin="anonymous">
</head>
<body>

	<header>
		<nav class="navbar navbar-expand-md navbar-dark"
			style="background-color: #39adb5">
			<div>
				<a href="https://www.sena.edu.co" class="navbar-brand"> App Pensum Manager </a>
			</div>
		</nav>
	</header>
	<br>
	<div class="container col-md-5">
		<div class="card">
			<div class="card-body">
				<form action="insert" method="post">
					<caption>
						<h2>
							Register Student
						</h2>
					</caption>

					<fieldset class="form-group">
						<label>Name</label> <input type="text"
							class="form-control" name="name" required="required">
					</fieldset>

					<fieldset class="form-group">
						<label>Email</label> <input type="email"
							class="form-control" name="email" required="required">
					</fieldset>

					<fieldset class="form-group">
						<label>Semester</label> <input type="number"
							class="form-control" name="semester" required="required">
					</fieldset>

					<button type="submit" class="btn btn-success">Save</button>
				</form>
			</div>
		</div>
	</div>
</body>
</html>
