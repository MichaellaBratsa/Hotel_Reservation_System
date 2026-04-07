package com.example.ucy.cs.epl425.HRS.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ucy.cs.epl425.HRS.entities.Person;
import com.example.ucy.cs.epl425.HRS.repositories.PersonRepository;

@Service
public class PersonService {

    @Autowired PersonRepository personRepository;

    public List<Person> getAllPersons() {
        List<Person> persons = new ArrayList<Person>();
        
        this.personRepository.findAll().forEach(persons::add);
        return persons;
    }

}
