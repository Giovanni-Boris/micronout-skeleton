package example.micronaut.controller;

import example.micronaut.domain.entities.User;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Delete;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.PathVariable;
import io.micronaut.http.annotation.Post;
import io.micronaut.http.annotation.Put;
import io.micronaut.validation.Validated;
import jakarta.validation.Valid;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import example.micronaut.repository.UserRepository;

@Controller("/users")
@Validated
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Get
    public Flux<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Get("/{id}")
    public Mono<User> getUserById(@PathVariable Long id) {
        return userRepository.findById(id);
    }

    @Get("/username/{username}")
    public Mono<User> getUserByUsername(@PathVariable String username) {
        return userRepository.findByUsername(username);
    }

    @Post
    public Mono<User> createUser(@Body @Valid User user) {
        return userRepository.save(user);
    }

    @Put("/{id}")
    public Mono<User> updateUser(@PathVariable Long id, @Body @Valid User user) {
        user.setId(id);
        return userRepository.update(user);
    }

    @Delete("/{id}")
    public Mono<Long> deleteUser(@PathVariable Long id) {
        return userRepository.deleteById(id);
    }

}