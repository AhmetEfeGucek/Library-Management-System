package com.staj.library_management.service;
import com.staj.library_management.model.Address;
import java.util.List;
public interface AddressService{
    Address saveAddress(Address address);
    List<Address> getAllAddresses();
    Address getAddressById(Long id);
    void deleteAddress(Long id);
}