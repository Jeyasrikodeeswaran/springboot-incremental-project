package com.examly.springapp.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long Id;
     private String name;
     private String email;
     private String phone;
     private String specialization;
     private int roomNumber;
     
     public Doctor(){

     }
    
     
     public Long getId() {
        return Id;
    }


     public void setId(Long id) {
         Id = id;
     }


     public String getName() {
         return name;
     }


     public void setName(String name) {
         this.name = name;
     }


     public String getEmail() {
         return email;
     }


     public void setEmail(String email) {
         this.email = email;
     }


     public String getPhone() {
         return phone;
     }


     public void setPhone(String phone) {
         this.phone = phone;
     }


     public String getSpecialization() {
         return specialization;
     }


     public void setSpecialization(String specialization) {
         this.specialization = specialization;
     }


     public int getRoomNumber() {
         return roomNumber;
     }


     public void setRoomNumber(int roomNumber) {
         this.roomNumber = roomNumber;
     }


     public Doctor(Long Id, String name, String specialization, String phone,int roomNumber, String email) {
        this.Id = Id;
        this.name = name;
        this.specialization = specialization;
        this.phone = phone;
        this.email=email;
        this.roomNumber=roomNumber;
    }

     
}
