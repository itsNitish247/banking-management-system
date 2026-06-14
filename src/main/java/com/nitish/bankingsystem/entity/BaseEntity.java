package com.nitish.bankingsystem.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

public class BaseEntity {
	
	@Column(updatable = false)
	private LocalDateTime createdAt;
	
			
	private LocalDateTime updatedAt;
	
	@PrePersist
	protected void onCreate() {
		createdAt=LocalDateTime.now();
		updatedAt=LocalDateTime.now();
	}
	
	@PreUpdate
	protected void onUpdate() {
		updatedAt =  LocalDateTime.now();
	}

}
