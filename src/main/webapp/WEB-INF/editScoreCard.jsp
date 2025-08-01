<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
      <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
    
    <%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
    <%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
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

<div class="d-flex justify-content-between">
<h4 class="fw-bold mt-3 m-3">${employee.firstName} ${employee.lastName}'s ScoreCard</h4>
<p>
<a href="<c:url value='/employee/scorecard/${employee.id}' />" class="btn btn-light btn-outline-dark mt-3 me-3">Back to Scorecard</a>
</p>
    </div>
<div class="d-flex justify-content-evenly">
<div class="container-sm mt-2">
<form:form action="/scorecard/${scorecard.id}/update" method="POST" modelAttribute="scorecard" class="p-4 shadow rounded bg-light" style="max-width: 600px;">
      
        <input type="hidden" name="_method" value="put"/>
        <form:hidden path="id" />
        <form:hidden path="employee.id" />

<div class="row mb-3">
     <div class="col-md-4">
      <div class="mb-2">
    <form:label path="quarter" class="form-label">Quarter</form:label>
    <form:input path="quarter" class="form-control" id=""/>
	</div>
    
 	<div class="mb-2">
    <form:label path="utilization" class="form-label">Utilization</form:label>
    <form:input path="utilization" class="form-control" />
    </div>
    <div class="mb-2">
    <form:label path="specificRequests" class="form-label">Specific Requests</form:label>
    <form:input path="specificRequests" class="form-control" />
    </div>
    <div class="mb-2">
    <form:label path="productRetail" class="form-label">Product to Retail</form:label>
    <form:input path="productRetail" class="form-control" />
    </div>
    <div class="mb-2">
    <form:label path="averageTicket" class="form-label">Average Ticket</form:label>
    <form:input path="averageTicket" class="form-control" />
   </div>
    </div>
    
      <div class="col-md-4">
      <div class="mb-2">
       <form:label path="totalMembers" class="form-label">Total Members</form:label>
    	<form:input path="totalMembers" class="form-control" />
    	</div>
    <div class="mb-2">
    <form:label path="utilPoints" class="form-label">Util Points</form:label>
    <form:input path="utilPoints" class="form-control" id="utilPoints" />
    </div>
    <div class="mb-2">
    <form:label path="requestPoints" class="form-label">Request Points</form:label>
    <form:input path="requestPoints" class="form-control" id="requestPoints"  />
    </div>
    <div class="mb-2">
    <form:label path="productPoints" class="form-label">Product Points</form:label>
    <form:input path="productPoints" class="form-control" id="productPoints"/>
    </div>
    <div class="mb-2">
    <form:label path="avgTicketPoints" class="form-label">Ticket Points</form:label>
    <form:input path="avgTicketPoints" class="form-control" id="avgTicketPoints"  />
    </div>
    </div>
    
    <div class="col-md-4">
    <div class="mb-2">
    <form:label path="qualPoints" class="form-label">Qualitative Points
    <small class="form-text text-muted form-label">*Enter Qualitative Point</small>
    </form:label>
    <form:input path="qualPoints" class="form-control" id="qualPoints"  />
    </div>
    <div class="mb-2">
    <form:label path="totalPoints" class="form-label">Total Points</form:label>
    <form:input path="totalPoints" class="form-control" id="totalPoints" readonly="true"  />
    </div>
    <div class="mb-2">
    <form:label path="commCalc" class="form-label">Comm Calc</form:label>
    <form:input path="commCalc" class="form-control" id="commCalc" readonly="true" />
    </div>
    <div style="height: 85px;"></div>
    <button type="submit" class="btn btn-secondary ms-5 ">Save</button>
    </div>
    </div>
</form:form>
</div>

<div class="mt-2">
<table class="table table-striped-columns table-sm">
  <thead class="">
    <tr>
      <th scope="col">Points</th>
      <th scope="col">Utilization</th>
      <th scope="col">Specific Requests</th>
      <th scope="col">Product/Service Ratio</th>
      <th scope="col">Average Ticket</th>
      <th scope="col">Client Ratings/Qualitative Feedback </th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <th scope="row">1</th>
      <td>0%</td>
      <td>0%</td>
      <td>0%</td>
      <td>$ 90</td>
      <td>Room for Improvement</td>
    </tr>
    <tr>
      <th scope="row">2</th>
      <td>65%</td>
      <td>20%</td>
      <td>6%</td>
      <td>$ 100</td>
      <td>Meets Expectations/Development Areas</td>
    </tr>
    <tr>
      <th scope="row">3</th>
      <td>70%</td>
      <td>30%</td>
      <td>9%</td>
      <td>$ 110</td>
      <td>Meets all Expectations</td>
    </tr>
    <tr>
      <th scope="row">4</th>
      <td>75%</td>
      <td>40%</td>
      <td>12%</td>
      <td>$ 120</td>
      <td>Meets + Exceeds some Expectations</td>
      </tr>
      <tr>
      <th scope="row">5</th>
      <td>80%</td>
      <td>40%</td>
      <td>15%</td>
      <td>$ 130</td>
      <td>Role Model</td>
  </tbody>
</table>
</div>
</div>
</body>
</html>