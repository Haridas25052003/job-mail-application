package com.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.model.EmailRequest;

public interface EmailRequestRepository extends JpaRepository<EmailRequest,Long>{

}
