package com.staj.library_management.service;
import com.staj.library_management.model.ContactInformation;
import java.util.List;
public interface ContactInformationService{
    ContactInformation saveContactInformation(ContactInformation contactInformation);
    List<ContactInformation> getAllContactInformation();
    ContactInformation getContactInformationById(Long id);
    void deleteContactInformation(Long id);
}