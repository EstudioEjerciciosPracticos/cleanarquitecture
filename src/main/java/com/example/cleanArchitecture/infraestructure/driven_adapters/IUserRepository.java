package com.example.cleanArchitecture.infraestructure.driven_adapters;

import com.example.cleanArchitecture.infraestructure.driven_adapters.DBO.UserDBO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface IUserRepository extends JpaRepository<UserDBO, Integer> {

}
