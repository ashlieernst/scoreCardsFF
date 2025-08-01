package com.ashlieernst.scoreCardsFF.models;

import java.math.BigDecimal;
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
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name="qualitatives")
public class Qualitative {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotNull
	private String quarter;
	
	@NotNull
	private String communicationReliability;
	
	@NotNull
	private String consistencyOfProtocols;
	
	@NotNull
	private String deliverWow;
	
	@NotNull
	private String educationTraining;
	
	@NotNull
	private String attitudeConfidenceDressCode;
	
	@NotNull
	private String sanitation;
	
	@NotNull
	@Column(columnDefinition = "TEXT")
	private String areasOfStrength;
	
	@NotNull
	@Column(columnDefinition = "TEXT")
	private String areasToStrive;
	
	@NotNull
	private int score;

	//@NotNull
	private Double newPay;
	
	//@NotNull
	private BigDecimal commission;
	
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

	public String getCommunicationReliability() {
		return communicationReliability;
	}

	public void setCommunicationReliability(String communicationReliability) {
		this.communicationReliability = communicationReliability;
	}

	public String getConsistencyOfProtocols() {
		return consistencyOfProtocols;
	}

	public void setConsistencyOfProtocols(String consistencyOfProtocols) {
		this.consistencyOfProtocols = consistencyOfProtocols;
	}

	public String getDeliverWow() {
		return deliverWow;
	}

	public void setDeliverWow(String deliverWow) {
		this.deliverWow = deliverWow;
	}

	public String getEducationTraining() {
		return educationTraining;
	}

	public void setEducationTraining(String educationTraining) {
		this.educationTraining = educationTraining;
	}

	public String getAttitudeConfidenceDressCode() {
		return attitudeConfidenceDressCode;
	}

	public void setAttitudeConfidenceDressCode(String attitudeConfidenceDressCode) {
		this.attitudeConfidenceDressCode = attitudeConfidenceDressCode;
	}

	public String getSanitation() {
		return sanitation;
	}

	public void setSanitation(String sanitation) {
		this.sanitation = sanitation;
	}

	public String getAreasOfStrength() {
		return areasOfStrength;
	}

	public void setAreasOfStrength(String areasOfStrength) {
		this.areasOfStrength = areasOfStrength;
	}

	public String getAreasToStrive() {
		return areasToStrive;
	}

	public void setAreasToStrive(String areasToStrive) {
		this.areasToStrive = areasToStrive;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}
	
	public Double getNewPay() {
		return newPay;
	}

	public void setNewPay(Double newPay) {
		this.newPay = newPay;
	}

	public BigDecimal getCommission() {
		return commission;
	}

	public void setCommission(BigDecimal commission) {
		this.commission = commission;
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
	
	public Qualitative() {
		
	}

	public Qualitative(Long id, String quarter, String communicationReliability, String consistencyOfProtocols,
			String deliverWow, String educationTraining, String attitudeConfidenceDressCode, String sanitation,
			String areasOfStrength, String areasToStrive, int score, Double newPay, BigDecimal commission,
			Date createdAt, Date updatedAt, Employee employee) {

		this.id = id;
		this.quarter = quarter;
		this.communicationReliability = communicationReliability;
		this.consistencyOfProtocols = consistencyOfProtocols;
		this.deliverWow = deliverWow;
		this.educationTraining = educationTraining;
		this.attitudeConfidenceDressCode = attitudeConfidenceDressCode;
		this.sanitation = sanitation;
		this.areasOfStrength = areasOfStrength;
		this.areasToStrive = areasToStrive;
		this.score = score;
		this.newPay = newPay;
		this.commission = commission;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
		this.employee = employee;
	}
}
