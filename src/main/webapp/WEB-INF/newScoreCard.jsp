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
<h4 class="fw-bold mt-3 m-3">${employee.firstName} ${employee.lastName}'s ScoreCard</h4>
<p>
<a href="<c:url value='/employee/scorecard/${employee.id}' />" class="btn btn-light btn-outline-dark mt-3 me-3">Back to Scorecard</a>
</p>
    </div>
    
<div class="d-flex justify-content-evenly">

<div class="p-4 shadow rounded bg-light mt-2" >

	<form:form action="/new/scorecard" method="POST" modelAttribute="scoreCard" style="max-width: 500px;"  >
    <form:hidden path="employee.id"  />
    <div class="row mb-3">
     <div class="col-md-4">
      <div class="mb-2">
    <form:label path="quarter" class="form-label">Quarter</form:label>
    <form:input path="quarter" class="form-control" id=""/>
    <form:errors path="quarter" cssClass="text-danger" />
	</div>
    
 	<div class="mb-2">
    <form:label path="utilization" class="form-label">Utilization</form:label>
    <form:input path="utilization" class="form-control" />
    <form:errors path="utilization" cssClass="text-danger" />
    </div>
    <div class="mb-2">
    <form:label path="specificRequests" class="form-label">Specific Requests</form:label>
    <form:input path="specificRequests" class="form-control" />
    <form:errors path="specificRequests" cssClass="text-danger" />
    </div>
    <div class="mb-2">
    <form:label path="productRetail" class="form-label">Product to Retail</form:label>
    <form:input path="productRetail" class="form-control" />
    <form:errors path="productRetail" cssClass="text-danger" />
    </div>
    <div class="mb-2">
    <form:label path="averageTicket" class="form-label">Average Ticket</form:label>
    <form:input path="averageTicket" class="form-control"/>
    <form:errors path="averageTicket" cssClass="text-danger" />
   </div>
    </div>
    
      <div class="col-md-4">
      <div class="mb-2">
       <form:label path="totalMembers" class="form-label">Total Members</form:label>
    	<form:input path="totalMembers" class="form-control" />
    	<form:errors path="totalMembers" cssClass="text-danger" />
    	</div>
    <div class="mb-2">
    <form:label path="utilPoints" class="form-label">Util Points</form:label>
    <form:input path="utilPoints" class="form-control" id="utilPoints" />
    <form:errors path="utilPoints" cssClass="text-danger" />
    </div>
    <div class="mb-2">
    <form:label path="requestPoints" class="form-label">Request Points</form:label>
    <form:input path="requestPoints" class="form-control" id="requestPoints" />
    <form:errors path="requestPoints" cssClass="text-danger" />
    </div>
    <div class="mb-2">
    <form:label path="productPoints" class="form-label">Product Points</form:label>
    <form:input path="productPoints" class="form-control" id="productPoints"/>
    <form:errors path="productPoints" cssClass="text-danger" />
    </div>
    <div class="mb-2">
    <form:label path="avgTicketPoints" class="form-label">Ticket Points</form:label>
    <form:input path="avgTicketPoints" class="form-control" id="avgTicketPoints"/>
    <form:errors path="avgTicketPoints" cssClass="text-danger" />
    </div>
    </div>
    
    <div class="col-md-4">
    <div class="mb-2">
    <form:label path="qualPoints" class="form-label">Qualitative Points
    <small class="form-text text-muted form-label">*Enter Qualitative Point</small>
    </form:label>
    <form:input path="qualPoints" class="form-control" id="qualPoints" />
    <form:errors path="qualPoints" cssClass="text-danger" />
    </div>
    <div class="mb-2">
    <form:label path="totalPoints" class="form-label">Total Points</form:label>
    <form:input path="totalPoints" class="form-control" id="totalPoints" readonly="true"  />
    <form:errors path="totalPoints" cssClass="text-danger" />
    </div>
    <div class="mb-2">
    <form:label path="commCalc" class="form-label">Comm Calc</form:label>
    <form:input path="commCalc" class="form-control" id="commCalc" readonly="true"/>
    <form:errors path="commCalc" cssClass="text-danger"  />
    </div>
    <div style="height: 85px;"></div>
    <button type="submit" class="btn btn-secondary ms-5 ">Save</button>
    </div>
    </div>
</form:form>
</div>

<div class="mt-2">
<table class="table table-striped-columns table-sm text-center" style="max-width: 200px;">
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
<script>
function calculateTotalPoints() {
  const fields = ["utilPoints", "requestPoints", "productPoints", "avgTicketPoints", "qualPoints"];
  let sum = 0;

  fields.forEach(id => {
    const val = parseInt(document.getElementById(id).value) || 0;
    sum += val;
  });

  const commissionMap = {
		  7: 0.0,
		  8: 0.0,
		  9: 0.0,
		  10: 0.0,
		  11: 1.5,
		  12: 2.0,
		  13: 2.5,
		  14: 3.0,
		  15: 3.5,
		  16: 4.0,
		  17: 4.5,
		  18: 5.0,
		  19: 5.5,
		  20: 6.0,
		  21: 6.5,
		  22: 7.0,
		  23: 7.5,
		  24: 7.75,
		  25: 8.0
		};

		document.getElementById("totalPoints").value = sum;

		let commission = commissionMap[sum] ?? 0.0; 

		document.getElementById("commCalc").value = commission;

}


["utilPoints", "requestPoints", "productPoints", "avgTicketPoints", "qualPoints"].forEach(id => {
  const input = document.getElementById(id);
  if (input) input.addEventListener("input", calculateTotalPoints);
});


window.addEventListener("DOMContentLoaded", calculateTotalPoints);
</script>
</body>
</html>