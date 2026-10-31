package com.eazybytes.eazybytes.service.imp;

import com.eazybytes.eazybytes.constansts.ApplicationConstant;
import com.eazybytes.eazybytes.dto.ContactDto;
import com.eazybytes.eazybytes.dto.ContactResponseDto;
import com.eazybytes.eazybytes.dto.ProductDto;
import com.eazybytes.eazybytes.entity.Contact;
import com.eazybytes.eazybytes.entity.Product;
import com.eazybytes.eazybytes.exception.ResourceNotFoundException;
import com.eazybytes.eazybytes.repository.ContactRepository;
import com.eazybytes.eazybytes.repository.ProductRepository;
import com.eazybytes.eazybytes.service.IContactService;
import com.eazybytes.eazybytes.service.IproductService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class IContactServiceImp implements IContactService {


    private final ContactRepository contactRepository;

    @Override
    public boolean saveContact(ContactDto contactDto) {

            Contact contact = transformToEntity(contactDto) ;
            contactRepository.save(contact);
            return true;


    }

    @Override
    public List<ContactResponseDto> getAllOpenMessages() {
       List<Contact> contacts =   contactRepository.fetchByStatus(ApplicationConstant.OPEN_MESSAGE);
        return contacts.stream().map(this::mapToContactResponseDTO).collect(Collectors.toList());
    }

    @Override
    public void updateMessageStatus(Long contactId, String status) {
        Contact contact = contactRepository.findById(contactId).orElseThrow(
                () -> new ResourceNotFoundException("Contact", "ContactID", contactId.toString())
        );
        contact.setStatus(status);
        contactRepository.save(contact);
    }

    private ContactResponseDto mapToContactResponseDTO(Contact contact) {
        return new ContactResponseDto(
                contact.getContactId(),
                contact.getName(),
                contact.getEmail(),
                contact.getMobileNumber(),
                contact.getMessage(),
                contact.getStatus()
        );
    }

    private Contact transformToEntity (ContactDto contactDto) {
        Contact contact = new Contact();
        BeanUtils.copyProperties(contactDto, contact);
        contact.setStatus(ApplicationConstant.OPEN_MESSAGE);
        return contact;
    }


}
