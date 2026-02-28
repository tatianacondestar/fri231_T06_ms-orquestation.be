package pe.vallegrande.ms_users.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import pe.vallegrande.ms_users.model.UserModel;
import reactor.core.publisher.Flux;

public interface UserRepository extends ReactiveMongoRepository<UserModel, String> {

    Flux<UserModel> findByNameContainingIgnoreCase(String name);
}