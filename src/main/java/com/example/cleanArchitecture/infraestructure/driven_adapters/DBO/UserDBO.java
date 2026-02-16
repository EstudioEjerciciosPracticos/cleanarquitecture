package com.example.cleanArchitecture.infraestructure.driven_adapters.DBO;


import com.example.cleanArchitecture.domain.model.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name = "users")
@Getter
public class UserDBO {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String email;

    public UserDBO() {
    }

    public UserDBO(Integer id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public static UserDBO fromDomain(User user) {
        UserDBO userDBO = new UserDBO(user.getId(), user.getName(), user.getEmail());
        return userDBO;
    }

    public User toDomain() {
        User user = new User(this.id, this.name, this.email);
        return user;
    }
}
