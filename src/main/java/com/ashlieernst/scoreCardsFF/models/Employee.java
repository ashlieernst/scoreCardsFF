package com.ashlieernst.scoreCardsFF.models;


import java.util.Date;

import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table(name="employees")
public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String firstName;
	
	private String lastName;
	
	private String location;
	
	//private String email;
	
	@Column(updatable=false)
	private Date createdAt;
	private Date updatedAt;
	
	 @OneToMany(cascade = CascadeType.ALL,mappedBy="employee", fetch = FetchType.LAZY)
	    private Set<ScoreCard> scorecards;
	 
	 @OneToMany(cascade = CascadeType.ALL, mappedBy="employee", fetch = FetchType.LAZY)
	 	private Set<Qualitative> qualitatives;
	 
	 @ManyToOne(fetch = FetchType.LAZY)
	 @JoinColumn(name = "user_id")
	 private User user;
	
	 @Column(name = "is_terminated", nullable = false)
	 private Boolean terminated = false;
	
	@PrePersist
    protected void onCreate() {
    	this.createdAt = new Date();
    }

    @PreUpdate
    protected void onUpdate() {
    	this.updatedAt = new Date();
    }
    
    public Employee() {}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	
	@Transient
	public String getFullName() {
	    return firstName + " " + lastName;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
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

	public Set<ScoreCard> getScorecards() {
		return scorecards;
	}

	public void setScorecards(Set<ScoreCard> scorecards) {
		this.scorecards = scorecards;
	}

	public Set<Qualitative> getQualitatives() {
		return qualitatives;
	}

	public void setQualitatives(Set<Qualitative> qualitatives) {
		this.qualitatives = qualitatives;
	}
	
	public Boolean getTerminated() {
		return terminated;
	}

	public void setTerminated(Boolean terminated) {
		this.terminated = terminated;
	}

	public Employee(Long id, String firstName, String lastName, String location, Date createdAt, Date updatedAt,
			Set<ScoreCard> scorecards, Set<Qualitative> qualitatives, User user, Boolean terminated) {
	
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.location = location;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
		this.scorecards = scorecards;
		this.qualitatives = qualitatives;
		this.user = user;
		this.terminated = terminated;
	}

	
    
    

	
	
	

}
