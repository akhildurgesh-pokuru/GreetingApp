
package com.example.greetingapp.controller;

import com.example.greetingapp.model.Greeting;
import com.example.greetingapp.service.GreetingService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/greeting")
public class GreetingController {

    private final GreetingService greetingService;

    public GreetingController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    // UC1: Return JSON for different HTTP methods

    @GetMapping("/test")
    public Map<String, String> testGet() {
        return Map.of("message", "Hello from GET");
    }

    @PostMapping("/test")
    public Map<String, String> testPost() {
        return Map.of("message", "Hello from POST");
    }

    @PutMapping("/test")
    public Map<String, String> testPut() {
        return Map.of("message", "Hello from PUT");
    }

    @DeleteMapping("/test")
    public Map<String, String> testDelete() {
        return Map.of("message", "Hello from DELETE");
    }

    // UC2: Return Hello World using Service Layer

    @GetMapping("/hello")
    public Map<String, String> simpleGreeting() {
        return Map.of("message", greetingService.getGreeting());
    }

    // UC3: Greeting using First Name and Last Name

    @GetMapping
    public Map<String, String> getGreeting(
            @RequestParam(required = false) String firstName,
            @RequestParam(required = false) String lastName) {

        String message = greetingService.getGreeting(firstName, lastName);

        return Map.of("message", message);
    }

    // UC4: Save Greeting Message in Repository

    @PostMapping
    public Greeting saveGreeting(
            @RequestParam(required = false) String firstName,
            @RequestParam(required = false) String lastName) {

        return greetingService.saveGreeting(firstName, lastName);
    }

    // UC5: Find Greeting Message by ID

    @GetMapping("/{id}")
    public Greeting findGreetingById(@PathVariable Long id) {
        return greetingService.findGreetingById(id);
    }

    // UC6: List All Greeting Messages

    @GetMapping("/all")
    public List<Greeting> getAllGreetings() {
        return greetingService.getAllGreetings();
    }

    // UC7: Edit Greeting Message

    @PutMapping("/{id}")
    public Greeting updateGreeting(
            @PathVariable Long id,
            @RequestBody Greeting greeting) {

        return greetingService.updateGreeting(id, greeting.getMessage());
    }

    // UC8: Delete Greeting Message

    @DeleteMapping("/{id}")
    public Map<String, String> deleteGreeting(@PathVariable Long id) {

        greetingService.deleteGreeting(id);

        return Map.of("message", "Greeting deleted successfully");
    }
}
