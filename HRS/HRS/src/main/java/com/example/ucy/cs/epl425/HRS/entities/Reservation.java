package com.example.ucy.cs.epl425.HRS.entities;

import java.time.LocalDate;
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
@Table(name = "reservations")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name = "person_id")
    private Person person;

    private LocalDate startDate;
    private LocalDate endDate;

    private boolean valid;

    public Reservation(Person person, LocalDate startDate, LocalDate endDate, boolean valid) {
        this.person = person;
        this.startDate = startDate;
        this.endDate = endDate;
        this.valid = valid;
    }

    public Reservation() {
    }

    public long getId() {
        return this.id;
    }

    public Person getPerson() {
        return person;
    }

    public LocalDate getStartDate() {
        return this.startDate;
    }

    public LocalDate getEndDate() {
        return this.endDate;
    }

    public boolean isValid() {
        return this.valid;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    public void setStartDate(LocalDate date) {
        this.startDate = date;
    }

    public void setEndDate(LocalDate date) {
        this.endDate = date;
    }

    public void setValid(boolean valid) {
        this.valid = valid;
    }

}