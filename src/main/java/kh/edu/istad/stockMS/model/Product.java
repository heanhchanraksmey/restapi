package kh.edu.istad.stockMS.model;

import jakarta.persistence.*;
import lombok.*;


import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name= "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false, unique = true, length = 60)
    private String skuCode;

    @Column(nullable = false, length = 100)
    private String  name;
    @Column(columnDefinition = "TEXT")
    private String  description;
    @Column(nullable = false)
    private BigDecimal unitPrice;

    @Column(nullable = false)
    private BigDecimal priceOut;

    @Column(nullable = false)
    private Boolean isAvailable;

    private Integer alertQuantity;

    private String UnitOfMeasure;

    @ManyToOne
    private Category category;

    @ManyToOne
    private Supplier supplier;

    @OneToMany(mappedBy = "product")
    private List<Inventory> inventories;

}
