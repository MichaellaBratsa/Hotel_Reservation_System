package com.example.ucy.cs.epl425.HRS.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.ucy.cs.epl425.HRS.entities.Person;
import com.example.ucy.cs.epl425.HRS.services.PersonService;
import com.example.ucy.cs.epl425.HRS.services.ReservationService;
import com.example.ucy.cs.epl425.HRS.services.RoleService;

@RestController
@RequestMapping("/api")
public class PersonController {

    @Autowired
    PersonService personService;
    @Autowired
    RoleService roleService;
    @Autowired
    ReservationService reservationService;

    @GetMapping("/persons")
    public ResponseEntity<List<Person>> getAllPersons(
            @RequestParam(required = false) String city) {

        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();

            boolean isManager = auth.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().equals("MANAGER"));

            if (!isManager) {
                return new ResponseEntity<>(HttpStatus.FORBIDDEN);
            }
            List<Person> persons;

            if (city != null && !city.isEmpty()) {
                persons = personService.getPersonsByCity(city);
            } else {
                persons = personService.getAllPersons();
            }

            if (persons.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
            }

            return ResponseEntity.ok(persons);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/persons/{id}")
    public ResponseEntity<Person> getPersonById(@PathVariable("id") long id) {
        Person person = personService.getPersonById(id);
        if (person != null) {
            return new ResponseEntity<>(person, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/persons/{id}")
    public ResponseEntity<Object> deletePersonById(@PathVariable("id") long id) {
        Person person = personService.getPersonById(id);

        if (person != null) {
            personService.deletePersonById(id);
            return new ResponseEntity<>("Person with ID " + id + " deleted successfully!", HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/persons")
    public ResponseEntity<Object> deleteAllPersons() {
        try {
            List<Person> persons;

            persons = personService.getAllPersons();
            if (persons.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
            }

            for (Person p : persons) {
                long id = p.getId();
                personService.deletePersonById(id);
            }

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body("All persons deleted successfully!");
    }

    @PostMapping("/persons/roleid/{rid}")
    public ResponseEntity<?> createPerson(@PathVariable Long rid, @RequestBody Person person) {

        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();

            boolean isManager = auth.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().equals("MANAGER"));

            if (!isManager) {
                return new ResponseEntity<>("You do not have permission. Only managers can create persons.",
                        HttpStatus.FORBIDDEN);
            }
            Person saved = personService.createPerson(person, rid);
            return new ResponseEntity<>(saved, HttpStatus.OK);

        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/persons/{id}/roleid/{rid}")
    public ResponseEntity<Person> updatePersonRole(@PathVariable Long id,
            @PathVariable Long rid,
            @RequestBody Person personDetails) {
        try {
            Person updated = personService.updatePersonRole(id, rid, personDetails);
            return new ResponseEntity<>(updated, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

}
