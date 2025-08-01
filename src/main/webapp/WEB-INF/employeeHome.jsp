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

<script src="/webjars/bootstrap/js/bootstrap.bundle.min.js"></script>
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
        <li clas="nav-item">
        	<a class="nav-link fw-bold fs-4" href="/register">Add Manager</a>
        	</li>
        <li class="nav-item">
        	<a class="nav-link fw-bold fs-4" href="/upload">Upload Excel</a>
        	</li>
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

<div class="d-flex justify-content-evenly mt-4">
<div class="col-2 p-3 mb-2 mt-2">
<div class="btn-group dropend mb-4">
  <button type="button" class="btn btn-secondary dropdown-toggle" data-bs-toggle="dropdown" aria-expanded="false">
    West Loop Scorecards
  </button>
  <ul class="dropdown-menu dropdown-menu-end">
    <c:forEach var="oneEmployee" items="${westLoopEmployees}">
      <li>
        <div class="dropdown-item d-flex justify-content-between align-items-center">
          <a href="/employee/scorecard/${oneEmployee.id}" class="text-decoration-none text-dark">
            <c:out value="${oneEmployee.firstName}" /> <c:out value="${oneEmployee.lastName}" />
          </a>
          <a href="/employee/terminate/${oneEmployee.id}" class="text-danger ms-3">Remove</a>
        </div>
      </li>
    </c:forEach>
  </ul>
</div>

<div class="btn-group dropend mb-4">
  <button type="button" class="btn btn-secondary dropdown-toggle" data-bs-toggle="dropdown" aria-expanded="false">
    Bucktown Scorecards
  </button>
  <ul class="dropdown-menu dropdown-menu-end ">
    <c:forEach var="oneEmployee" items="${buckTownEmployees}">
      <li>
        <div class="dropdown-item d-flex justify-content-between align-items-center">
          <a href="/employee/scorecard/${oneEmployee.id}" class="text-decoration-none text-dark">
            <c:out value="${oneEmployee.firstName}" /> <c:out value="${oneEmployee.lastName}" />
          </a>
          <a href="/employee/terminate/${oneEmployee.id}" class="text-danger ms-3">Remove</a>
        </div>
      </li>
    </c:forEach>
  </ul>
</div>
<div class="btn-group dropend mb-4">
  <button type="button" class="btn btn-secondary dropdown-toggle" data-bs-toggle="dropdown" aria-expanded="false">
    Lincoln Park Scorecards
  </button>
  <ul class="dropdown-menu dropdown-menu-end">
    <c:forEach var="oneEmployee" items="${lincolnParkEmployees}">
      <li>
        <div class="dropdown-item d-flex justify-content-between align-items-center">
          <a href="/employee/scorecard/${oneEmployee.id}" class="text-decoration-none text-dark">
            <c:out value="${oneEmployee.firstName}" /> <c:out value="${oneEmployee.lastName}" />
          </a>
          <a href="/employee/terminate/${oneEmployee.id}" class="text-danger ms-3">Remove</a>
        </div>
      </li>
    </c:forEach>
  </ul>
</div>
<div class="btn-group dropend mb-4">
  <button type="button" class="btn btn-secondary dropdown-toggle" data-bs-toggle="dropdown" aria-expanded="false">
    Naperville Scorecards
  </button>
  <ul class="dropdown-menu dropdown-menu-end">
    <c:forEach var="oneEmployee" items="${napervilleEmployees}">
      <li>
        <div class="dropdown-item d-flex justify-content-between align-items-center">
          <a href="/employee/scorecard/${oneEmployee.id}" class="text-decoration-none text-dark">
            <c:out value="${oneEmployee.firstName}" /> <c:out value="${oneEmployee.lastName}" />
          </a>
          <a href="/employee/terminate/${oneEmployee.id}" class="text-danger ms-3">Remove</a>
        </div>
      </li>
    </c:forEach>
  </ul>
</div>
<div class="btn-group dropend mb-4">
  <button type="button" class="btn btn-secondary dropdown-toggle" data-bs-toggle="dropdown" aria-expanded="false">
    Highland Park Scorecards
  </button>
  <ul class="dropdown-menu dropdown-menu-end">
    <c:forEach var="oneEmployee" items="${highlandParkEmployees}">
      <li>
        <div class="dropdown-item d-flex justify-content-between align-items-center">
          <a href="/employee/scorecard/${oneEmployee.id}" class="text-decoration-none text-dark">
            <c:out value="${oneEmployee.firstName}" /> <c:out value="${oneEmployee.lastName}" />
          </a>
          <a href="/employee/terminate/${oneEmployee.id}" class="text-danger ms-3">Remove</a>
        </div>
      </li>
    </c:forEach>
  </ul>
</div>
<div class="btn-group dropend mb-4">
  <button type="button" class="btn btn-secondary dropdown-toggle" data-bs-toggle="dropdown" aria-expanded="false">
    St. Paul Scorecards
  </button>
  <ul class="dropdown-menu dropdown-menu-end">
    <c:forEach var="oneEmployee" items="${stPaulEmployees}">
      <li>
        <div class="dropdown-item d-flex justify-content-between align-items-center">
          <a href="/employee/scorecard/${oneEmployee.id}" class="text-decoration-none text-dark">
            <c:out value="${oneEmployee.firstName}" /> <c:out value="${oneEmployee.lastName}" />
          </a>
          <a href="/employee/terminate/${oneEmployee.id}" class="text-danger ms-3">Remove</a>
        </div>
      </li>
    </c:forEach>
  </ul>
</div>
</div>

  <div class="d-flex justify-content-evenly p-4 shadow rounded bg-light mt-2" style="width:400px;">  
<form:form action="/addEmployee" method="POST" modelAttribute="employee" class="">
	<h4 class="mb-4">Add Employee</h4>
	<div class="mb-3">
		<form:label path="firstName" for="firstName" class="form-label">First Name</form:label>
		<form:input path="firstName" type="text" class="form-control" id=""></form:input>
		</div>
		<div class="mb-3">
		<form:label path="lastName" for="firstName" class="form-label">Last Name</form:label>
		<form:input path="lastName" class="form-control" />
		</div>
		<div class="locationSelect mb-3">
		<form:label path="location" for="location" class="form-label">Location</form:label>
		<form:select path="location" class="form-control">
    	<form:option value="" label="-- Select Location --" />
    	<form:option value="West Loop" label="West Loop" />
    	<form:option value="Buck Town" label="Bucktown" />
    	<form:option value="Lincoln Park" label="Lincoln Park" />
    	<form:option value="Naperville" label="Naperville" />
    	<form:option value="Highland Park" label="Highland Park" />
    	<form:option value="St. Paul" label="St. Paul" />
    
		</form:select>
		</div>
		<button type="submit" class="btn btn-light btn-outline-dark">Add</button>
		
		</form:form>
		</div>
		
		</div>
</body>
</html>