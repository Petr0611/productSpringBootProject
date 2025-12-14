package org.example.productspringbootproject.service.util;

import org.example.productspringbootproject.dto.RequestProductDto;
import org.example.productspringbootproject.entity.Product;
import org.springframework.stereotype.Service;

@Service
public class Converter {

    public Product getProductFromDto(RequestProductDto requestProductDto) {
        return Product.builder()
                .name(requestProductDto.getName())
                .build();
    }

}
