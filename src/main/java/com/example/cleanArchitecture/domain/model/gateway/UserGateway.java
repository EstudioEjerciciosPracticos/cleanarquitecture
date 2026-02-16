package com.example.cleanArchitecture.domain.model.gateway;

import com.example.cleanArchitecture.domain.model.User;

import java.util.List;

public interface UserGateway {

    void createUser(User user);
    List<User> getUsers();

}
