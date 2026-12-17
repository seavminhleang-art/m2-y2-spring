package kh.edu.istad.stockms.mvc.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name= "categories")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer id ;
    @Column(nullable = false,length = 100)
    private String name ;
    @Column(nullable = false,length = 255)
    private String icon ;




    @OneToMany(mappedBy = "category")
  private List<Products> products;
}
