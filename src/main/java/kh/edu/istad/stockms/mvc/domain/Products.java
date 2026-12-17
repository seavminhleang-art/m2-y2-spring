package kh.edu.istad.stockms.mvc.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "products")

public class Products {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id ;
    @Column(nullable = false,length = 100)
    private String name ;
    @Column(nullable = false)
    private BigDecimal price ;
    @Column(nullable = false)
    private Integer qty ;

    @Column(length = 250,columnDefinition="TEXT")

    private String description ;
    @Column(nullable = false)
    private Boolean isAvailable;

    @ManyToOne
    @JoinColumn(name = "categories_id")
    private Category category ;
}
