package com.staj.library_management.model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;
@Entity
@Table(name = "users")
public class User{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String password;
    private String email;
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private Address address;
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private ContactInformation contactInformation;
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Borrowing> borrowings;
    public User(){
    }
    public User(String username, String password, String email){
        this.username = username;
        this.password = password;
        this.email = email;
    }
    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id = id;
    }
    public String getUsername(){
        return username;
    }
    public void setUsername(String username){
        this.username = username;
    }
    public String getPassword(){
        return password;
    }
    public void setPassword(String password){
        this.password = password;
    }
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public Address getAddress(){
        return address;
    }
    public void setAddress(Address address){
        this.address = address;
    }
    public ContactInformation getContactInformation(){
        return contactInformation;
    }
    public void setContactInformation(ContactInformation contactInformation){
        this.contactInformation = contactInformation;
    }
    public List<Borrowing> getBorrowings(){
        return borrowings;
    }
    public void setBorrowings(List<Borrowing> borrowings){
        this.borrowings = borrowings;
    }
}