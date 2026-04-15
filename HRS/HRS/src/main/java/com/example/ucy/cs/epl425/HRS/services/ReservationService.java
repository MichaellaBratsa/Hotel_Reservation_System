package com.example.ucy.cs.epl425.HRS.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.ucy.cs.epl425.HRS.entities.Person;
import com.example.ucy.cs.epl425.HRS.entities.Reservation;
import com.example.ucy.cs.epl425.HRS.repositories.PersonRepository;
import com.example.ucy.cs.epl425.HRS.repositories.ReservationRepository;

@Service
public class ReservationService {

    @Autowired
    ReservationRepository reservationRepository;

    @Autowired
    PersonRepository personRepository;

    public Reservation createReservation(Reservation reservation, Long pid) {

        Person person = personRepository.findById(pid)
                .orElseThrow(() -> new RuntimeException("Person not found"));

        reservation.setPersonId(pid);

        return reservationRepository.save(reservation);
    }

}
