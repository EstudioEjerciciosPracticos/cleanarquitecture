package com.example.cleanArchitecture.domain.usecase;

import com.example.cleanArchitecture.domain.model.User;
import com.example.cleanArchitecture.domain.model.gateway.UserGateway;
import com.example.cleanArchitecture.infraestructure.driven_adapters.IUserRepository;
import lombok.RequiredArgsConstructor;

import java.lang.classfile.instruction.ReturnInstruction;
import java.util.List;



public class UserUseCase {

    private final UserGateway userGateway;

    public UserUseCase(UserGateway userGateway) {
        this.userGateway = userGateway;
    }

    public String createUser(User user){
        userGateway.createUser(user);
        return  "User created";
    }

    public List<User> getUsers(){
        return userGateway.getUsers();
    }

}
