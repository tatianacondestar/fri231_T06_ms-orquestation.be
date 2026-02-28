package pe.vallegrande.ms_users.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import pe.vallegrande.ms_users.model.UserModel;
import pe.vallegrande.ms_users.service.UserService;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@CrossOrigin("*")
public class UserRest {

    private final UserService service;

    @GetMapping
    public Flux<UserModel> list() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Mono<UserModel> getById(@PathVariable String id) {
        return service.findById(id);
    }

    @PostMapping
    public Mono<UserModel> create(@RequestBody UserModel user) {
        return service.save(user);
    }

    @PutMapping("/{id}")
    public Mono<UserModel> update(@PathVariable String id, @RequestBody UserModel user) {
        return service.update(id, user);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable String id) {
        return service.delete(id);
    }

    @GetMapping("/search/{name}")
    public Flux<UserModel> searchByName(@PathVariable String name) {
        return service.findAll()
                .filter(u -> u.getName().toLowerCase().contains(name.toLowerCase()));
    }

    // ENDPOINT DE SALUD PARA DOCKER
    @GetMapping("/health")
    public Mono<String> health() {
        return Mono.just("OK");
    }
}