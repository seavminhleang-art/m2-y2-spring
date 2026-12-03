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
@Table(name = "customers")
public class Customer {
    @Id
    private UUID id ;
    @Column(nullable = false,unique = true,length = 10)
    private String phoneNumber ;
    @Column (nullable = false,length = 50)
    private String email;
    @Column(nullable = false,length = 30)
    private String address;
    @Column(nullable = false)
    private Boolean isDeleted;
    @OneToOne
    private User user;
}
