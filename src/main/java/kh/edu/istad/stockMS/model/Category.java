package kh.edu.istad.stockMS.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name= "categories")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false,length = 30)
    private String name;
    @Column(length = 255)
    private String icon;

    @ManyToOne
    @JoinColumn(name = "parent-id")
    private Category parentCategory;

    @OneToMany(mappedBy = "category")
    private List<Product> products;
}
