package org.example.productspringbootproject.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.productspringbootproject.entity.Category;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResponseProductDto {
    private Integer id;
    private String name;
    private Double price;
    private Category category;

}
