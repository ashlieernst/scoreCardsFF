package com.ashlieernst.scoreCardsFF.models;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name="scorecards")
public class ScoreCard {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String quarter;
	
	@NotNull(message = "Utilization is required")
	private Double utilization;
	
	@NotNull(message = "Specific requests are required")
	private Double specificRequests;
	
	@NotNull(message = "Product to Retail is required")
	private Double productRetail;
	
	@NotNull(message = "Average ticket is required")
	@Min(value = 0, message = "Average ticket must be positive")
	private Double averageTicket;
	
	@NotNull(message = "Total members is required")
	private Integer totalMembers;
	
	@NotNull(message = "Util Points is required")
	private Integer utilPoints;
	
	@NotNull(message = "Request Points are required")
	private Integer requestPoints;
	
	@NotNull(message = "Product Points are required")
	private Integer productPoints;
	
	@NotNull(message = "Ticket Points are required")
	private Integer avgTicketPoints;
	
	@NotNull(message = "Qual Points are required")
	private Integer qualPoints;
	
	@NotNull(message = "Total Points are required")
	private Integer totalPoints;
	
	@NotNull(message = "Comm Calc is required")
	private double commCalc;
	
	@Column(nullable = false)
	private boolean submitted = false;

	
	@Column(updatable=false)
	private Date createdAt;
	private Date updatedAt;
	
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="employee_id")
    private Employee employee;
	
	@PrePersist
	protected void onCreate() {
	    this.createdAt = new Date();
	}

	@PreUpdate
	protected void onUpdate() {
	    this.updatedAt = new Date();
	}
	
	public ScoreCard() {
		
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getQuarter() {
		return quarter;
	}

	public void setQuarter(String quarter) {
		this.quarter = quarter;
	}

	public Double getUtilization() {
		return utilization;
	}

	public void setUtilization(Double utilization) {
		this.utilization = utilization;
	}

	public Double getSpecificRequests() {
		return specificRequests;
	}

	public void setSpecificRequests(Double specificRequests) {
		this.specificRequests = specificRequests;
	}

	public Double getProductRetail() {
		return productRetail;
	}

	public void setProductRetail(Double productRetail) {
		this.productRetail = productRetail;
	}

	public Double getAverageTicket() {
		return averageTicket;
	}

	public void setAverageTicket(Double averageTicket) {
		this.averageTicket = averageTicket;
	}

	public Integer getTotalMembers() {
		return totalMembers;
	}

	public void setTotalMembers(Integer totalMembers) {
		this.totalMembers = totalMembers;
	}

	public Integer getUtilPoints() {
		return utilPoints;
	}

	public void setUtilPoints(Integer utilPoints) {
		this.utilPoints = utilPoints;
	}

	public Integer getProductPoints() {
		return productPoints;
	}

	public void setProductPoints(Integer productPoints) {
		this.productPoints = productPoints;
	}

	public Integer getAvgTicketPoints() {
		return avgTicketPoints;
	}

	public void setAvgTicketPoints(Integer avgTicketPoints) {
		this.avgTicketPoints = avgTicketPoints;
	}

	public Integer getQualPoints() {
		return qualPoints;
	}

	public void setQualPoints(Integer qualPoints) {
		this.qualPoints = qualPoints;
	}

	public Integer getTotalPoints() {
		return totalPoints;
	}

	public void setTotalPoints(Integer totalPoints) {
		this.totalPoints = totalPoints;
	}

	public double getCommCalc() {
		return commCalc;
	}

	public void setCommCalc(double commCalc) {
		this.commCalc = commCalc;
	}

	public Date getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}

	public Date getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(Date updatedAt) {
		this.updatedAt = updatedAt;
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}
	
	public boolean isSubmitted() {
		return submitted;
	}

	public void setSubmitted(boolean submitted) {
		this.submitted = submitted;
	}

	public ScoreCard(Long id, String quarter, Double utilization, Double specificRequests, Double productRetail,
			Double averageTicket, Integer totalMembers, Integer utilPoints, Integer productPoints, Integer avgTicketPoints,
			Integer qualPoints, Integer totalPoints, double commCalc, Date createdAt, Date updatedAt, Employee employee) {
	
		this.id = id;
		this.quarter = quarter;
		this.utilization = utilization;
		this.specificRequests = specificRequests;
		this.productRetail = productRetail;
		this.averageTicket = averageTicket;
		this.totalMembers = totalMembers;
		this.utilPoints = utilPoints;
		this.productPoints = productPoints;
		this.avgTicketPoints = avgTicketPoints;
		this.qualPoints = qualPoints;
		this.totalPoints = totalPoints;
		this.commCalc = commCalc;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
		this.employee = employee;
	}

	public Integer getRequestPoints() {
		return requestPoints;
	}

	public void setRequestPoints(Integer requestPoints) {
		this.requestPoints = requestPoints;
	}

}
