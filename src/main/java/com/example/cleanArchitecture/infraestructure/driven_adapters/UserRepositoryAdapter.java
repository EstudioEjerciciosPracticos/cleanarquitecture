package com.example.cleanArchitecture.infraestructure.driven_adapters;

import com.example.cleanArchitecture.domain.model.User;
import com.example.cleanArchitecture.domain.model.gateway.UserGateway;
import com.example.cleanArchitecture.infraestructure.driven_adapters.DBO.UserDBO;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepositoryAdapter implements UserGateway {

    private final IUserRepository userRepository;

    public UserRepositoryAdapter(IUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void createUser(User user) {
        userRepository.save(UserDBO.fromDomain(user));
    }

    @Override
    public List<User> getUsers() {
        List<User> users = userRepository.findAll().stream()
                .map(UserDBO::toDomain)
                .toList();

        return users;
    }
}
