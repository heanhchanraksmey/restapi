package kh.edu.istad.stockMS.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter

@NoArgsConstructor
@Entity
@Table(name = "stock_transection")
public class StockTransection {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @ManyToOne
    private Product product;
    @ManyToOne
    private Warehouse warehouse;

    @Column(nullable = false)
    private Integer quantity;

    @Enumerated(EnumType.STRING)
    @Column(length = 10, nullable = false)
    private StockTransectionType type;

    @Column(length = 150)
    private String note;

    @Column(length = 50)
    private String reference;

    @Column(nullable = false)
    private Instant createdAt;
}
