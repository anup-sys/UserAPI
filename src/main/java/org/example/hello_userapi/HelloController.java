package org.example.hello_userapi;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class HelloController {
    @GetMapping("/")
    public String home() {
        return "Hello Anup";
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello World";
    }

    @GetMapping("/greet/{name}")
    public String greet(@PathVariable String name) {
        return "Hello " + name;
    }

    @GetMapping("/user")
    public User getUser() {
        return new User(1, "Alice");
    }

    @GetMapping("/users")
    public List<User> getUsers() {
        return List.of(
                new User(1, "Alice"),
                new User(2, "Bob"),
                new User(3, "Anup")
        );
    }
}

