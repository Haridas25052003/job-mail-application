package com.demo.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;

@Entity
public class GeneratedEmail {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private String subject;
	
	@Column(columnDefinition="TEXT")
	private String body;
	
	private LocalDateTime createdAt;
	
	@ManyToOne
	private EmailRequest emailRequest;
	
	@PrePersist
	public void onCreate() {
		this.createdAt=LocalDateTime.now();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getBody() {
		return body;
	}

	public void setBody(String body) {
		this.body = body;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

//	public void setCreatedAt(LocalDateTime createdAt) {
//		this.createdAt = createdAt;
//	}

	public EmailRequest getEmailRequest() {
		return emailRequest;
	}

	public void setEmailRequest(EmailRequest emailRequest) {
		this.emailRequest = emailRequest;
	}
	
	
	

}
