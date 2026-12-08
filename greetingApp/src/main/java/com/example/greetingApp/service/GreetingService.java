
package com.example.greetingapp.service;

import com.example.greetingapp.model.Greeting;
import com.example.greetingapp.repository.GreetingRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class GreetingService {

    private final GreetingRepository greetingRepository;

    public GreetingService(GreetingRepository greetingRepository) {
        this.greetingRepository = greetingRepository;
    }

    // UC2: Return Simple Greeting Message

    public String getGreeting() {
        return "Hello World";
    }

    // UC3: Greeting using First Name and Last Name

    public String getGreeting(String firstName, String lastName) {

        if (firstName != null && !firstName.isBlank()
                && lastName != null && !lastName.isBlank()) {

            return "Hello " + firstName + " " + lastName;

        } else if (firstName != null && !firstName.isBlank()) {

            return "Hello " + firstName;

        } else if (lastName != null && !lastName.isBlank()) {

            return "Hello " + lastName;

        } else {

            return getGreeting();
        }
    }

    // UC4: Save Greeting Message in Repository

    public Greeting saveGreeting(String firstName, String lastName) {

        String message = getGreeting(firstName, lastName);

        Greeting greeting = new Greeting(message);

        return greetingRepository.save(greeting);
    }

    // UC5: Find Greeting Message by ID

    public Greeting findGreetingById(Long id) {

        return greetingRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Greeting not found with ID: " + id
                ));
    }

    // UC6: List All Greeting Messages

    public List<Greeting> getAllGreetings() {

        return greetingRepository.findAll();
    }

    // UC7: Edit Greeting Message

    public Greeting updateGreeting(Long id, String message) {

        Greeting greeting = findGreetingById(id);

        greeting.setMessage(message);

        return greetingRepository.save(greeting);
    }

    // UC8: Delete Greeting Message

    public void deleteGreeting(Long id) {

        Greeting greeting = findGreetingById(id);

        greetingRepository.delete(greeting);
    }
}
