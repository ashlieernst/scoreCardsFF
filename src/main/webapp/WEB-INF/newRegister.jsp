<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
    
    <%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!-- for rendering errors on PUT routes -->
<%@ page isErrorPage="true" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register</title>
<link rel="stylesheet" href="/css/style.css" media="all">

<link rel="stylesheet" href="/webjars/bootstrap/css/bootstrap.min.css"/>

<link rel="stylesheet" href="css/main.css"/>

<script src="/webjars/bootstrap/js/bootstrap.min.js"></script>
</head>
<body>
	<nav class="navbar navbar-expand-lg bg-body-tertiary border-bottom">
  <div class="container-fluid">
   <img src="/images/FFLogo.png" alt="Logo" style="height:40px;">
    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav" aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
      <span class="navbar-toggler-icon"></span>
    </button>
    <div class="collapse navbar-collapse" id="navbarNav">
      <ul class="navbar-nav">
      </ul>
    </div>
  </div>
</nav>
<div class="d-flex justify-content-evenly mt-4">
<div class="d-flex justify-content-evenly p-4 shadow rounded bg-light" style="width:500px;">
	
	<div class="">
	<form:form class="p-5" action="/register" method="POST" modelAttribute="registerUser">
	<div class="mb-3">

    <form:input path="email" type="email" class="form-control" id="" aria-describedby="" placeholder="Email"/>
    <form:errors path="email"/>
  </div>
  <div class="mb-3">
    
    <form:input path="password" type="password" class="form-control" id="" aria-describedby="" placeholder="Password"/>
    <form:errors path="password"/>
  </div>
  <div class="mb-3">
    
    <form:input path="confirm" type="password" class="form-control" id="" aria-describedby="" placeholder="Confirm Password"/>
    <form:errors path="confirm"/>
  </div>
   <button type="submit" class="btn btn-light btn-outline-dark">Create</button>
	</form:form>
	
	</div>
</div>
</div>
</body>
</html>