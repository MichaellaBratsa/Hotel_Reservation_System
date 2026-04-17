package com.example.ucy.cs.epl425.HRS.entities;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "reservations")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "person_id")
    private long personId;
    
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date startDate;
    
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date endDate;

    private boolean valid;

    public Reservation(long personId, Date startDate, Date endDate, boolean valid) {
        this.personId = personId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.valid = valid;
    }

    public Reservation() {
    }

    public long getReservationId() {
        return this.id;
    }

    public long getPersonId() {
        return this.personId;
    }

    public Date getStartDate() {
        return this.startDate;
    }

    public Date getEndDate() {
        return this.endDate;
    }

    public boolean isValid() {
        return this.valid;
    }

    public void setPersonId(long personId) {
        this.personId = personId;
    }

    public void setStartDate(Date date) {
        this.startDate = date;
    }

    public void setEndDate(Date date) {
        this.endDate = date;
    }

    public void setValid(boolean valid) {
        this.valid = valid;
    }

}