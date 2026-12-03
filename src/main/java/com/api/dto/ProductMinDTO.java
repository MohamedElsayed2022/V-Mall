package com.api.dto;

import com.api.base.BaseEntity;
import lombok.*;

import java.math.BigDecimal;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductMinDTO  {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private int quantity;
}
