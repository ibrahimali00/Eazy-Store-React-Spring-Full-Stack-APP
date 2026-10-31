package com.eazybytes.eazybytes.controller;

import com.eazybytes.eazybytes.dto.ContactDto;
import com.eazybytes.eazybytes.dto.ContactInfoDto;
import com.eazybytes.eazybytes.dto.ProductDto;
import com.eazybytes.eazybytes.service.IContactService;
import com.eazybytes.eazybytes.service.IproductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/contacts")
@RequiredArgsConstructor
public class ContactController {

    private final IContactService iContactService;
    private final ContactInfoDto contactInfoDto;



    @PostMapping
    public ResponseEntity<String> saveContact (@Valid @RequestBody   ContactDto contactDto) {

         iContactService.saveContact(contactDto);

         return ResponseEntity.status(HttpStatus.CREATED)
                    .body( "Request processed successfully");

    }

    @GetMapping
    public ResponseEntity<ContactInfoDto> getInfoContact () {
        return ResponseEntity.ok(contactInfoDto);
    }
}
