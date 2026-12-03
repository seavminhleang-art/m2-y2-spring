package kh.edu.istad.api_mvc.mvc.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;
@Getter
@Setter
@NoArgsConstructor

@Entity
@Table(name="users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id ;
    @Column(nullable = false ,length = 250)
    private String name ;
    @Column(nullable = false)
    private String password ;
    @Column(nullable = false)
    private Boolean isActive ;
    @OneToOne(mappedBy = "user")

private Customer customer ;

}
