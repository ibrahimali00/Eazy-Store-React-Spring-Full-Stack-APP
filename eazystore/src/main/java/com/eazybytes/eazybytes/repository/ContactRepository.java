package com.eazybytes.eazybytes.repository;

import com.eazybytes.eazybytes.entity.Contact;
import com.eazybytes.eazybytes.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {

    List<Contact> findByStatus(String status);

    @Query(name = "Contact.findByStatus")
    List<Contact> fetchByStatus(String status);


    List<Contact> findByStatusWithNatvieQuery(String status);
}
