package com.staj.library_management.service;
import com.staj.library_management.model.Address;
import com.staj.library_management.repository.AddressRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class AddressServiceImpl implements AddressService{
    private final AddressRepository addressRepository;
    public AddressServiceImpl(AddressRepository addressRepository){
        this.addressRepository = addressRepository;
    }
    @Override
    public Address saveAddress(Address address){
        return addressRepository.save(address);
    }
    @Override
    public List<Address> getAllAddresses(){
        return addressRepository.findAll();
    }
    @Override
    public Address getAddressById(Long id){
        return addressRepository.findById(id).orElse(null);
    }
    @Override
    public void deleteAddress(Long id){
        addressRepository.deleteById(id);
    }
}