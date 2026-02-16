package com.example.cleanArchitecture.infraestructure.entry_points.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
@AllArgsConstructor
public class UserDTO {

    private Integer id;
    private String name;
    private String email;


    /*    fromDomain(User user){
        return new UserDTO()
    }

    toDomain(){

    }*/

}
