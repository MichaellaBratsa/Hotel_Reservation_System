package com.example.ucy.cs.epl425.HRS.services;

// import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.ucy.cs.epl425.HRS.entities.Person;
import com.example.ucy.cs.epl425.HRS.entities.Reservation;
import com.example.ucy.cs.epl425.HRS.entities.Role;
import com.example.ucy.cs.epl425.HRS.repositories.PersonRepository;
import com.example.ucy.cs.epl425.HRS.repositories.ReservationRepository;
import com.example.ucy.cs.epl425.HRS.repositories.RoleRepository;

@Service
public class PersonService {

    @Autowired
    PersonRepository personRepository;
    @Autowired
    ReservationRepository reservationRepository;
    @Autowired
    RoleRepository roleRepository;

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

    public void deletePersonById(long id) {
        this.personRepository.deleteById(id);
    }

    public Person createPerson(Person person, Long rid) {

        Role role = roleRepository.findById(rid)
                .orElseThrow(() -> new RuntimeException("Role not found"));

        person.setRole(role);

        return personRepository.save(person);
    }

    public Person savePerson(Person person) {
        return this.personRepository.save(person);
    }

    public Person updatePersonRole(Long id, Long rid, Person personDetails) {

        Person person = personRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Person not found"));

        Role role = roleRepository.findById(rid)
                .orElseThrow(() -> new RuntimeException("Role not found"));

        // update role
        person.setRole(role);

        person.setUsername(personDetails.getUsername());
        person.setPassword(personDetails.getPassword());
        person.setFirstname(personDetails.getFirstname());
        person.setLastname(personDetails.getLastname());
        person.setCity(personDetails.getCity());
        person.setDateOfBirth(personDetails.getDateOfBirth());

        return personRepository.save(person);
    }

    @Service
    public class CustomUserDetailsService implements UserDetailsService {

        @Autowired
        private PersonRepository personRepository;

        @Override
        public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

            Person person = personRepository.findByUsername(username);

            if (person == null) {
                throw new UsernameNotFoundException("User not found");
            }

            return new org.springframework.security.core.userdetails.User(
                    person.getUsername(),
                    person.getPassword(),
                    List.of(new SimpleGrantedAuthority(person.getRole().getName())));
        }
    }

    public List<Person> getPersonsByCity(String city) {
        return personRepository.findByCityContainingIgnoreCase(city);
    }

    public Person findByPerson(String username) {
        return personRepository.findByUsername(username);
    }
}
