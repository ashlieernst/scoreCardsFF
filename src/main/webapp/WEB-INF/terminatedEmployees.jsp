<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
    
    <%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
    
    <%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!-- for rendering errors on PUT routes -->
<%@ page isErrorPage="true" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ScoreCard Home</title>
<link rel="stylesheet" href="/css/style.css" media="all">

<link rel="stylesheet" href="/webjars/bootstrap/css/bootstrap.min.css"/>

<link rel="stylesheet" href="css/main.css"/>

<script src="/webjars/bootstrap/js/bootstrap.min.js"></script>
</head>
<body>
	<nav class="navbar navbar-expand-lg bg-body-tertiary border-bottom ">
  <div class="container-fluid">
    <a href="/home">
   <img src="/images/FFLogo.png" alt="Logo" style="height:40px;">
    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav" aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
      <span class="navbar-toggler-icon"></span>
    </button> </a>
  
    <div class="collapse navbar-collapse" id="navbarNav">
       
        <ul class="navbar-nav ms-auto">

        <li class="nav-item">
           <a class="nav-link fw-bold fs-4"  href="/terminated">Past Employees</a>
           </li>
         <li class="nav-item">
        	<a class="nav-link fw-bold fs-4 text-end " href="/logout">Logout</a>
        </li>
       
      </ul>
    </div>
  </div>
</nav>

<div class="p-4 shadow rounded bg-light mt-4" style="max-width: 600px;">
    <h4 class="fw-bold m-3">Terminated Employee Scorecards</h4>
    
    <div class="row">
     
        <div class="col">
            <ul class="list-group list-group-flush">

    <c:if test="${not empty employees}">
      <c:forEach var="employee" items="${employees}">  
            <li class="list-group-item list-group-item-action mb-1">
                        <a href="/employees/${employee.id}" class="link-dark">
                            <c:out value="${employee.firstName} ${employee.lastName }"/> |
                               <a class="" href="/employee/delete/${employee.id}">Remove</a>
                        </a> 
                    </li>
                </c:forEach>
          
    </c:if>
</ul>
    <c:if test="${empty employees}">
        <p>No terminated employees found.</p>
    </c:if>
    </div>
    </div>
    </div>

</body>
</html>
