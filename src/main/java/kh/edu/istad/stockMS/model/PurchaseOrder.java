package kh.edu.istad.stockMS.model;


import jakarta.persistence.*;
        import lombok.*;

        import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "purchase_orders")
public class PurchaseOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true, nullable = false)
    private String poNumber;
    private LocalDate orderDate;
    private LocalDate expectedDate;
    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    private PurchaseOrderStatus status;

    @ManyToOne
    @JoinColumn(name = "supplier")
    private Supplier supplier;

    @OneToMany(mappedBy = "purchaseOrder")
    private List<PurchaseOrderDetail> details = new ArrayList<>();

}
