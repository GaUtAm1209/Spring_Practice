package com.project.profile.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ReportedPost")
public class ReportedPost {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "reportedpost_seq")
    @SequenceGenerator(name = "reportedpost_seq", sequenceName = "reportedpost_seq", allocationSize = 1)
    private Long id;

    
    public Long getId() {
		return id;
	}
	public ReportedPost(Long id, String createdBy, String modifiedBy, LocalDateTime createdOn,
			LocalDateTime modifiedOn) {
		super();
		this.id = id;
		this.createdBy = createdBy;
		this.modifiedBy = modifiedBy;
		this.createdOn = createdOn;
		this.modifiedOn = modifiedOn;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public String getModifiedBy() {
		return modifiedBy;
	}
	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}
	public LocalDateTime getCreatedOn() {
		return createdOn;
	}
	public void setCreatedOn(LocalDateTime createdOn) {
		this.createdOn = createdOn;
	}
	public LocalDateTime getModifiedOn() {
		return modifiedOn;
	}
	public void setModifiedOn(LocalDateTime modifiedOn) {
		this.modifiedOn = modifiedOn;
	}
	private String createdBy;
    private String modifiedBy;
    @Override
	public String toString() {
		return "ReportedPost [id=" + id + ", createdBy=" + createdBy + ", modifiedBy=" + modifiedBy + ", createdOn="
				+ createdOn + ", modifiedOn=" + modifiedOn + "]";
	}
	private LocalDateTime createdOn;
    private LocalDateTime modifiedOn;


    // getters and setters
}
