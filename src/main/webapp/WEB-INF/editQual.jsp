<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
    
    <%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
    
    <%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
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
	<h4 class="fw-bold mt-2 m-3">${employee.firstName} ${employee.lastName}'s Qualitative</h4>
	<p>
		<a href="<c:url value='/employee/scorecard/${employee.id}' />" class="btn btn-light btn-outline-dark mt-3 me-3">Back to Scorecard</a>
	</p>
	</div>
	<div class="d-flex">

	<div class="container mt-2">

    <form:form method="POST"  action="/qualitative/${qualitative.id}/update" modelAttribute="qualitative" class="p-4 shadow rounded bg-light" style="max-width: 600px;">
   
      <input type="hidden" name="_method" value="put"/>
        <form:hidden path="id" />
        <form:hidden path="employee.id" />
  <div class="row mb-2">
     <div class="col-md-6">
       <div class="mb-2">
    <form:label path="quarter" class="form-label">Quarter</form:label>
    <form:input path="quarter" class="form-control" id=""/>
	</div>
	<div class="mb-2">
    <label for= "communicationReliability" class="form-label">Communication/Reliability</label>
    <form:select path="communicationReliability" class="form-select mb-2">
    	<form:option value="" disabled="true" selected="true">Select</form:option>
        <form:option value="areaOfConcern" label="Area of Concern"/>
        <form:option value="developmentArea" label="Development Area"/>
        <form:option value="meets" label="Meets"/>
        <form:option value="Exceeds" label="Exceeds"/>
        <form:option value="roleModel" label="Role Model"/>
    </form:select>
    </div>
    <div class="mb-2">
    
     <label for="consistencyOfProtocols" class="form-label">Consistency of Protocols</label>
    <form:select path="consistencyOfProtocols" class="form-select mb-2">
    	<form:option value="" disabled="true" selected="true">Select</form:option>
        <form:option value="areaOfConcern" label="Area of Concern"/>
        <form:option value="developmentArea" label="Development Area"/>
        <form:option value="meets" label="Meets"/>
        <form:option value="Exceeds" label="Exceeds"/>
        <form:option value="roleModel" label="Role Model"/>
    </form:select>
    </div>
   <div class="mb-2">
    
     <label for="deliverWow" class="form-label">Delight Clients/Deliver WOW</label>
    <form:select path="deliverWow" class="form-select mb-2">
    	<form:option value="" disabled="true" selected="true">Select</form:option>
        <form:option value="areaOfConcern" label="Area of Concern"/>
        <form:option value="developmentArea" label="Development Area"/>
        <form:option value="meets" label="Meets"/>
        <form:option value="Exceeds" label="Exceeds"/>
        <form:option value="roleModel" label="Role Model"/>
    </form:select>
    </div>
    <div class="mb-2">
    
     <label for="educationTraining" class="form-label">Education/Training</label>
    <form:select path="educationTraining" class="form-select mb-2">
    	<form:option value="" disabled="true" selected="true">Select</form:option>
        <form:option value="areaOfConcern" label="Area of Concern"/>
        <form:option value="developmentArea" label="Development Area"/>
        <form:option value="meets" label="Meets"/>
        <form:option value="Exceeds" label="Exceeds"/>
        <form:option value="roleModel" label="Role Model"/>
    </form:select>
    </div>
    <div class="mb-2">
    
    <label for="attitudeConfidenceDressCode" class="form-label">Attitude/Confidence/DressCode</label>
    <form:select path="attitudeConfidenceDressCode" class="form-select mb-2">
    	<form:option value="" disabled="true" selected="true">Select</form:option>
        <form:option value="areaOfConcern" label="Area of Concern"/>
        <form:option value="developmentArea" label="Development Area"/>
        <form:option value="meets" label="Meets"/>
        <form:option value="Exceeds" label="Exceeds"/>
        <form:option value="roleModel" label="Role Model"/>
    </form:select>
    </div>
     <div class="mb-2">
    
    <label for="sanitation" class="form-label">Sanitation</label>
    <form:select path="sanitation" class="form-select mb-2">
    	<form:option value="" disabled="true" selected="true">Select</form:option>
        <form:option value="areaOfConcern" label="Area of Concern"/>
        <form:option value="developmentArea" label="Development Area"/>
        <form:option value="meets" label="Meets"/>
        <form:option value="Exceeds" label="Exceeds"/>
        <form:option value="roleModel" label="Role Model"/>
    </form:select>
    </div>
    
    </div>
    
    <div class="col-md-6">
    <div class="mb-2">
    <form:label path="areasOfStrength" class="form-label">Key Area(s)of Strength</form:label>
    <form:input path="areasOfStrength" class="form-control mb-2" type="text-area" style=" height: 100px;" />
    </div>
    <div class="mb-2">
    <form:label path="areasToStrive" class="form-label">Area(s) to Strive for</form:label>
    <form:input path="areasToStrive" class="form-control mb-2" type="text-area" style=" height: 100px;" />
    </div>
    <div class="mb-2">
    <form:label path="score" class="form-label">Score(1 to 5)</form:label>
    <form:input path="score" class="form-control mb-2" />
    </div>
    <div class="mb-2">
     <form:label path="newPay" class="form-label"> Current Pay</form:label>
    <form:input path="newPay" class="form-control"/>
    </div>
    <div class="mb-2">
    <form:label path="commission" class="form-label">Commission</form:label>
    <form:input path="commission" class="form-control"/>
    </div>
    <div class="d-flex justify-content-end mt-3">
    <button type="submit" class="btn btn-secondary">Save</button>
    </div>
    </div>
    </div>
	</form:form>
	</div>
<div class="container">
<table class="table table-striped-columns">
  <thead>
    <tr>
      <th scope="col"><h4>Qualitative Rating Considerations</h4></th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <th scope="row">Communication</th>
      <td>High integrity/strong communication/attendance/reliability</td>
    </tr>
    <tr>
      <th scope="row">Consistency</th>
      <td>Consistent protocols/client consult and aftercare</td>
    </tr>
    <tr>
      <th scope="row">Delight clients</th>
      <td>Client reviews/rebooking</td>
    </tr>
    <tr>
      <th scope="row">Education</th>
      <td>Training/up-to-date with online and hands on training</td>
    </tr>
    <tr>
      <th scope="row">Attitude/Confidence</th>
      <td>Humble/positive + dress code/personal brand</td>
    </tr>
    <tr>
      <th scope="row">Sanitation</th>
      <td></td>
    </tr>
  </tbody>
</table>
</div>
</div>

<script>
window.addEventListener("DOMContentLoaded", () => {
  const select = document.getElementById("quarterSelect");
  if (!select) return;

  const today = new Date();
  const month = today.getMonth();
  const year = today.getFullYear();

  let quarter;
  if (month < 3) quarter = "Q1";
  else if (month < 6) quarter = "Q2";
  else if (month < 9) quarter = "Q3";
  else quarter = "Q4";

  const valueToSelect = `${quarter}-${year}`;
  select.value = valueToSelect;
});
</script>
</body>
</html>