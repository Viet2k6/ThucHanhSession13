package re.edu.hackathon.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponseDto {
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
}
