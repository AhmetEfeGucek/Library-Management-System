package com.staj.library_management.controller;
import com.staj.library_management.model.Address;
import com.staj.library_management.service.AddressService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/addresses")
public class AddressController{
    private final AddressService addressService;
    public AddressController(AddressService addressService){
        this.addressService = addressService;
    }
    @PostMapping
    public Address createAddress(@RequestBody Address address){
        return addressService.saveAddress(address);
    }
    @GetMapping
    public List<Address> getAllAddresses(){
        return addressService.getAllAddresses();
    }
    @GetMapping("/{id}")
    public Address getAddressById(@PathVariable Long id){
        return addressService.getAddressById(id);
    }
    @DeleteMapping("/{id}")
    public void deleteAddress(@PathVariable Long id){
        addressService.deleteAddress(id);
    }
}