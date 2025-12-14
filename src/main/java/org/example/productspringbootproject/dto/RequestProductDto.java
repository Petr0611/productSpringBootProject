package org.example.productspringbootproject.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RequestProductDto {

    @NotBlank(message = "Название продукта не может быть пустым")
    @Size(min = 2, max = 15, message = "Длинна названия продукта должна содержать от 2 до 15 символов")
    private String name;

    @NotNull(message = "Цена продукта не может быть пустой")
    @Positive(message = "Цена должна быть положительной")
    private Double price;

    private Integer categoryId;
}
