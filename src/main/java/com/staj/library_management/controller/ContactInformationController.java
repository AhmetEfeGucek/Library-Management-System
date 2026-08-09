package com.staj.library_management.controller;
import com.staj.library_management.model.ContactInformation;
import com.staj.library_management.service.ContactInformationService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/contact-informations")
public class ContactInformationController{
    private final ContactInformationService contactInformationService;
    public ContactInformationController(ContactInformationService contactInformationService){
        this.contactInformationService = contactInformationService;
    }
    @PostMapping
    public ContactInformation createContactInformation(@RequestBody ContactInformation contactInformation){
        return contactInformationService.saveContactInformation(contactInformation);
    }
    @GetMapping
    public List<ContactInformation> getAllContactInformation(){
        return contactInformationService.getAllContactInformation();
    }
    @GetMapping("/{id}")
    public ContactInformation getContactInformationById(@PathVariable Long id){
        return contactInformationService.getContactInformationById(id);
    }
    @DeleteMapping("/{id}")
    public void deleteContactInformation(@PathVariable Long id){
        contactInformationService.deleteContactInformation(id);
    }
}