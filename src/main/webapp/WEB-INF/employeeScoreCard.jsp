<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <title>ScoreCard Home</title>
  <link rel="stylesheet" href="/css/style.css" media="all" />
  <link rel="stylesheet" href="/webjars/bootstrap/css/bootstrap.min.css" />
  <script src="/webjars/bootstrap/js/bootstrap.min.js"></script>
</head>
<body>
<nav class="navbar navbar-expand-lg bg-body-tertiary border-bottom ">
  <div class="container-fluid">
    <a href="/home">
      <img src="/images/FFLogo.png" alt="Logo" style="height:40px;" />
      <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav" 
              aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
        <span class="navbar-toggler-icon"></span>
      </button>
    </a>
    <div class="collapse navbar-collapse" id="navbarNav">
      <ul class="navbar-nav ms-auto">
        <li class="nav-item">
          <a class="nav-link fw-bold fs-4" href="/terminated">Past Employees</a>
        </li>
        <li class="nav-item">
          <a class="nav-link fw-bold fs-4 text-end" href="/logout">Logout</a>
        </li>
      </ul>
    </div>
  </div>
</nav>

<div class="d-flex m-3">
  <h4 class="fw-bold mt-1">${employee.firstName} ${employee.lastName}'s Scorecard and Qualitative</h4>

  <p>
    <a class="btn btn-light btn-outline-dark ms-4" href="/new/scorecard?employee_id=${employee.id}">New Scorecard</a>
  </p>
  <p>
    <a class="btn btn-light btn-outline-dark ms-4" href="/new/qualitative?employee_id=${employee.id}">New Qualitative</a>
  </p>

</div>

<div style="display: flex; flex-direction: column; align-items: center; justify-content: center;">
  <div class="p-2 bd-highlight mb-3" style="max-height: 175px; overflow-y: auto; mb-4; max-width:1200px;">
    <table class="table table-bordered text-center table-responsive-sm">
      <thead>
        <tr class="table-light">
          <th>Quantitative Avg/tot</th>
          <th>Utilization ${avgUtilization}%</th>
          <th>Specific Requests ${avgSpecificRequests}%</th>
          <th>Product to Retail ${avgProductRetail}%</th>
          <th>Average Ticket $${avgTicket} </th>
          <th>Total Members <br><fmt:formatNumber value="${avgTotalMembers}" type="number" maxFractionDigits="0" /></th>
          <th>Util Points <fmt:formatNumber value="${avgUtilPoints}" type="number" maxFractionDigits="0" /></th>
          <th>Request Points <br><fmt:formatNumber value="${avgRequestPoints}" type="number" maxFractionDigits="0" /></th>
          <th>Product Points <br><fmt:formatNumber value="${avgProductPoints}" type="number" maxFractionDigits="0" /></th>
          <th>Avg Ticket Points <fmt:formatNumber value="${avgTicketPoints}" type="number" maxFractionDigits="0" /></th>
          <th>Qual Points <fmt:formatNumber value="${avgQualPoints}" type="number" maxFractionDigits="0" /></th>
          <th>Total Points <fmt:formatNumber value="${avgTotalPoints}" type="number" maxFractionDigits="0" /></th>
          <th>Comm Calc ${avgCommCalc }% </th>
          <th>Actions</th>
        </tr>
        <tr>
      </thead>
      <tbody>
  
      <c:forEach var="scorecard" items="${submittedScorecards}">
        <tr>
          <td>${scorecard.quarter}</td>
          <td>${scorecard.utilization}%</td>
          <td>${scorecard.specificRequests}%</td>
          <td>${scorecard.productRetail}%</td>
          <td>$${scorecard.averageTicket}</td>
          <td>${scorecard.totalMembers}</td>
          <td>${scorecard.utilPoints}</td>
          <td>${scorecard.requestPoints}</td>
          <td>${scorecard.productPoints}</td>
          <td>${scorecard.avgTicketPoints}</td>
          <td>${scorecard.qualPoints}</td>
          <td>${scorecard.totalPoints}</td>
          <td>${scorecard.commCalc}%</td>
          <td>
            <a href="/edit/scorecard/${scorecard.id}">Edit</a>
            <form action="/delete/scorecard/${scorecard.id}" method="POST" style="display:inline;">
              <input type="hidden" name="_method" value="delete" />
              <button type="submit" class="btn btn-link text-danger p-0" style="text-decoration: underline;">Delete</button>
            </form>
          </td>
        </tr>
      </c:forEach>
</tbody>
</table>
</div>

<div class="p-2 bd-highlight mb-3" style="max-height: 175px; overflow-y: auto; max-width:1200px;">

<table class="table table-bordered text-center table-responsive-sm w-100" style="table-layout: fixed;">
  <colgroup>
    <col style="width: 10%;">
    <col style="width: 12%;">
    <col style="width: 12%;">
    <col style="width: 12%;">
    <col style="width: 12%;">
    <col style="width: 16%;">
    <col style="width: 12%;">
    <col style="width: 8%;">
    <col style="width: 8%;">
  </colgroup>

      <thead>
        <tr class="table-light">
          <th>Quarter</th>
          <th>Communication/ 
          Reliability</th>
          <th>Consistency of
          Protocols</th>
          <th>Delight/
          Deliver WOW</th>
          <th>Education/ 
          Training</th>
          <th>Attitude/Confidence/ 
          <br>Dress Code</th>
          <th>Sanitation</th>
          <th>Score<br>(1 to 5)</th>
          <th>Actions</th>
        </tr>
      </thead>
      <tbody>
        <c:forEach var="qualitative" items="${qualitative}">
          <tr>
            <td>${qualitative.quarter}</td>
            <td><span class="label-${fn:toLowerCase(qualitative.communicationReliability)}">${qualitativeLabels[qualitative.communicationReliability]}</span></td>
            <td><span class="label-${fn:toLowerCase(qualitative.consistencyOfProtocols)}">${qualitativeLabels[qualitative.consistencyOfProtocols]}</span></td>
            <td><span class="label-${fn:toLowerCase(qualitative.deliverWow)}">${qualitativeLabels[qualitative.deliverWow]}</span></td>
            <td><span class="label-${fn:toLowerCase(qualitative.educationTraining)}">${qualitativeLabels[qualitative.educationTraining]}</span></td>
            <td><span class="label-${fn:toLowerCase(qualitative.attitudeConfidenceDressCode)}">${qualitativeLabels[qualitative.attitudeConfidenceDressCode]}</span></td>
            <td><span class="label-${fn:toLowerCase(qualitative.sanitation)}">${qualitativeLabels[qualitative.sanitation]}</span></td>
            <td>${qualitative.score}</td>
            <td>
              <a href="/edit/qualitative/${qualitative.id}">Edit</a>
              <br>
              <form action="/delete/qualitative/${qualitative.id}" method="POST" style="display:inline;">
                <input type="hidden" name="_method" value="delete" />
                <button type="submit" class="btn btn-link text-danger p-0" style="text-decoration: underline;">Delete</button>
              </form>
            </td>
          </tr>
        </c:forEach>
      </tbody>
    </table>
  </div>
<div class="p-2 bd-highlight" style="max-height: 175px; overflow-y: auto; max-width:1200px;">
  <table class="table table-bordered text-center table-responsive-sm w-100" style="table-layout: fixed;">
   <colgroup>
    <col style="width: 10%;">
    <col style="width: 30%;">
    <col style="width: 30%;">
    <col style="width: 12%;">
    <col style="width: 12%;">
  </colgroup>
  
    <thead>
      <tr class="table-light">
      	<th>Quarter</th>
        <th>Key Area(s) of Strength</th>
        <th>Area(s) to Strive for</th>
        <th>Pay</th>
        <th>Commission</th>
      </tr>
    </thead>
    <tbody>
      <c:forEach var="qualitative" items="${qualitative}">
        <tr>
        	<td>${qualitative.quarter}</td>
          <td style="padding: 4px;">${qualitative.areasOfStrength}</td>
          <td>${qualitative.areasToStrive}</td>
          <td>${qualitative.newPay}</td>
          <td>${qualitative.commission}</td>
        </tr>
      </c:forEach>
    </tbody>
  </table>
</div>
</div>
</body>
</html>