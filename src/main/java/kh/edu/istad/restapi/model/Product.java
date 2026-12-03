package kh.edu.istad.restapi.model;

import jakarta.persistence.*;
import lombok.*;


import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name= "m2_products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false, length = 100)
    private String  name;
    @Column(columnDefinition = "TEXT")
    private String  description;
    @Column(nullable = false)
    private BigDecimal price;
    @Column(nullable = false)
    private Integer quantity;
    @Column(nullable = false)
    private Boolean isAvailable;

    @ManyToOne
    private Category category;

}
