package com.staj.library_management.model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
@Entity
@Table(name = "contact_informations")
public class ContactInformation{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String phoneNumber;
    private String alternativeEmail;
    @OneToOne
    @JoinColumn(name = "user_id")
    @JsonIgnore
    private User user;
    public ContactInformation(){
    }
    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id = id;
    }
    public String getPhoneNumber(){
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber){
        this.phoneNumber = phoneNumber;
    }
    public String getAlternativeEmail(){
        return alternativeEmail;
    }
    public void setAlternativeEmail(String alternativeEmail){
        this.alternativeEmail = alternativeEmail;
    }
    public User getUser(){
        return user;
    }
    public void setUser(User user){
        this.user = user;
    }
}