package com.example.cleanArchitecture.infraestructure.entry_points;


import com.example.cleanArchitecture.domain.model.User;
import com.example.cleanArchitecture.domain.usecase.UserUseCase;
import com.example.cleanArchitecture.infraestructure.entry_points.DTO.UserDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/user", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class UserEntryPoint {

    private final UserUseCase userUseCase;

    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody UserDTO userDTO){
        User user = new User(userDTO.getId(), userDTO.getName(), userDTO.getEmail());

        String message = userUseCase.createUser(user);
        return new ResponseEntity<>(message, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<UserDTO>> getUsers(){

        List<UserDTO> userDTO = userUseCase.getUsers().stream()
                .map( user -> new UserDTO(user.getId(), user.getName(), user.getEmail()))
                .toList();

        return new ResponseEntity<>(userDTO, HttpStatus.OK);
    }
}
