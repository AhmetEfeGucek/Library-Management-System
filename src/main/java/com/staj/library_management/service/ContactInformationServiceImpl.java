package com.staj.library_management.service;
import com.staj.library_management.model.ContactInformation;
import com.staj.library_management.repository.ContactInformationRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ContactInformationServiceImpl implements ContactInformationService{
    private final ContactInformationRepository contactInformationRepository;
    public ContactInformationServiceImpl(ContactInformationRepository contactInformationRepository){
        this.contactInformationRepository = contactInformationRepository;
    }
    @Override
    public ContactInformation saveContactInformation(ContactInformation contactInformation){
        return contactInformationRepository.save(contactInformation);
    }
    @Override
    public List<ContactInformation> getAllContactInformation(){
        return contactInformationRepository.findAll();
    }
    @Override
    public ContactInformation getContactInformationById(Long id){
        return contactInformationRepository.findById(id).orElse(null);
    }
    @Override
    public void deleteContactInformation(Long id){
        contactInformationRepository.deleteById(id);
    }
}