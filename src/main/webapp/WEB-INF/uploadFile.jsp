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
<div class="">

<div class="d-flex justify-content-around">
<form action="/uploadMultipleExcel" method="POST" enctype="multipart/form-data" class="mb-4" >
  <input type="hidden" name="employeeName" value="${employee.firstName} ${employee.lastName}" />
  <div class="mt-3 d-flex align-items-center gap-2">
    <label for="excelFile" class="form-label fw-bold">Upload Excel File</label>
    <input type="file" name="excelFile" class="form-control" accept=".xls,.xlsx" required />
   
    <button type="submit" class="btn btn-sm btn-secondary">Upload</button>
   
    </div>
    </form>
    </div>
<div class="d-flex justify-content-center mb-3">
	<h4 class="text-center">Uploaded Boulevard Data</h4>
	<div class="">
	<small class="form-text text-muted form-label ms-4 mt-4">*Uploaded data from Boulevard,
	ready to go into employee scorecard.</small>
	</div>
	</div>
	
<div class="d-flex justify-content-center">

<div style="max-height: 400px; max-width:1000px; overflow-y: auto;">
    <table class="table table-bordered text-center table-responsive-sm">
        <thead>
            <tr class="table-light">
            	<th>Quarter</th>
            	<th>Location</th>
                <th>Employee</th>
                <th>Utilization</th>
                <th>Specific Requests</th>
                <th>Product/Retail</th>
                <th>Average Ticket</th>
                <th>Total Members</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="entry" items="${unsubmittedScorecards}">
            <c:if test="${previousLocation != entry.employee.location}">
        <tr class="table-light">
          <td colspan="100%"><strong>${entry.employee.location}</strong></td>
        </tr>
        <c:set var="previousLocation" value="${entry.employee.location}" scope="page" />
      </c:if>
                <tr>
                	<td>${entry.quarter}</td>
                	<td>${entry.employee.location}</td>
                    <td>${entry.employee.firstName} ${entry.employee.lastName}</td>
                    <td>${entry.utilization}%</td>
                    <td>${entry.specificRequests}%</td>
                    <td>${entry.productRetail}%</td>
                    <td>$${entry.averageTicket}</td>
                    <td>${entry.totalMembers}</td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    </div>

</div>
</div>
</body>
</html>
