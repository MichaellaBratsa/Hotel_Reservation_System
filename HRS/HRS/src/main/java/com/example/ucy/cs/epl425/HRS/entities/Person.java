package com.example.ucy.cs.epl425.HRS.entities;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "persons")
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "role_id")
    private Role roleId;

    private String username;
    private String password;
    private String firstname;
    private String lastname;
    private String city;

    
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date dateOfBirth;

    public Person(Role roleId, String username, String password, String firstname, String lastname, String city,
            Date dateOfBirth) {
        this.roleId = roleId;
        this.username = username;
        this.password = password;
        this.firstname = firstname;
        this.lastname = lastname;
        this.city = city;
        this.dateOfBirth = dateOfBirth;
    }

    public Person() {
    }

    // Getter methods
    public int getId() {
        return this.id;
    }

    public Role getRoleId() {
        return this.roleId;
    }

    public String getUsername() {
        return this.username;
    }

    public String getPassword() {
        return this.password;
    }

    public String getFirstname() {
        return this.firstname;
    }

    public String getLastname() {
        return this.lastname;
    }

    public String getCity() {
        return this.city;
    }

    public Date getDateOfBirth() {
        return this.dateOfBirth;
    }

    // Setter methods
    public void setRoleId(Role newRoleId) {
        this.roleId = newRoleId;
    }

    public void setUsername(String newUsername) {
        this.username = newUsername;
    }

    public void setPassword(String newPassword) {
        this.password = newPassword;
    }

    public void setFirstname(String newFirstname) {
        this.firstname = newFirstname;
    }

    public void setLastname(String newLastname) {
        this.lastname = newLastname;
    }

    public void setCity(String newCity) {
        this.city = newCity;
    }

    public void setDate(Date newDateOfBirth) {
        this.dateOfBirth = newDateOfBirth;
    }

    @Override
    public String toString() {
        return "Person [id=" + this.id + ", roleId=" + this.roleId.toString() + ", username=" + this.username + ", password="
                + this.password + ", firstname=" + this.firstname + ", lastname=" + this.lastname + ", city="
                + this.city + ", date of birth=" + this.dateOfBirth.toString() + "]";
    }
}
