package com.staj.library_management.repository;
import com.staj.library_management.model.ContactInformation;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ContactInformationRepository extends JpaRepository<ContactInformation, Long>{
}