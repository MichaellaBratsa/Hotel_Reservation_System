package com.example.ucy.cs.epl425.HRS.services;

// import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ucy.cs.epl425.HRS.entities.Person;
import com.example.ucy.cs.epl425.HRS.repositories.PersonRepository;

@Service
public class PersonService {

    @Autowired
    PersonRepository personRepository;

    public List<Person> getAllPersons() {
        return personRepository.findAll();
    }

    public Person getPersonById(Long id) {
        Optional<Person> person = this.personRepository.findById(id);
        if (person.isPresent())
            return person.get();
        else
            return null;
    }

    public void deletePersonById(Long id) {
        this.personRepository.deleteById(id);
    }

}
