package com.staj.library_management.repository;
import com.staj.library_management.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AddressRepository extends JpaRepository<Address, Long>{
}