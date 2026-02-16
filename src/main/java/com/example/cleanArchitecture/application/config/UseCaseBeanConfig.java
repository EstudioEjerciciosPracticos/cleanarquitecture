package com.example.cleanArchitecture.application.config;

import com.example.cleanArchitecture.domain.model.gateway.UserGateway;
import com.example.cleanArchitecture.domain.usecase.UserUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseBeanConfig {

    @Bean
    public UserUseCase UserUseCase(UserGateway userGateway) {
        return new UserUseCase(userGateway);
    }
}
