package com.eazybytes.eazybytes.repository;

import com.eazybytes.eazybytes.entity.Contact;
import com.eazybytes.eazybytes.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {

    List<Contact> findByStatus(String status);
}
