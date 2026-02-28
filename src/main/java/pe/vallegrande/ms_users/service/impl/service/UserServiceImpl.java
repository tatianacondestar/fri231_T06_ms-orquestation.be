package pe.vallegrande.ms_users.service.impl.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.vallegrande.ms_users.model.UserModel;
import pe.vallegrande.ms_users.repository.UserRepository;
import pe.vallegrande.ms_users.service.UserService;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository repository;

    @Override
    public Flux<UserModel> findAll() {
        return repository.findAll();
    }

    @Override
    public Mono<UserModel> findById(String id) {
        return repository.findById(id);
    }

    @Override
    public Mono<UserModel> save(UserModel user) {
        return repository.save(user);
    }

    @Override
    public Mono<UserModel> update(String id, UserModel user) {
        return repository.findById(id)
                .flatMap(existing -> {
                    existing.setName(user.getName());
                    existing.setEmail(user.getEmail());
                    return repository.save(existing);
                });
    }

    @Override
    public Mono<Void> delete(String id) {
        return repository.deleteById(id);
    }
}