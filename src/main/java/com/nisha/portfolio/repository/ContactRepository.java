package com.nisha.portfolio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nisha.portfolio.model.ContactForm;

public interface ContactRepository extends JpaRepository<ContactForm, Long> {
}

