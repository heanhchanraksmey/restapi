package kh.edu.istad.restapi.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name= "m2_users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(length = 50, nullable = false)
    private String name;
    @Column(length = 32, nullable = false, unique = true)
    private String username;
    @Column(nullable = false)
    private String password;
    @Column(nullable = false)
    private Boolean inactive;

    @OneToOne(mappedBy = "user")
    private Customer customer;

    public void setEmail(String mail) {
    }

    public void setIsActive(boolean b) {
        this.inactive = !b;
    }
}
