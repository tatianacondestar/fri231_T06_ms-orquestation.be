package pe.vallegrande.ms_users.service;

import pe.vallegrande.ms_users.model.UserModel;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UserService {

    Flux<UserModel> findAll();
    Mono<UserModel> findById(String id);
    Mono<UserModel> save(UserModel user);
    Mono<UserModel> update(String id, UserModel user);
    Mono<Void> delete(String id);
}