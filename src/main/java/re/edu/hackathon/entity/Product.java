package re.edu.hackathon.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "products")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String code;

    private String name;

    private String sku;

    private String description;

    private Integer stockQuantity;

    private Double unitPrice;

    private String category;

    private String brand;

    private String weight;

    private String color;

    private boolean isDeleted = false;
}
