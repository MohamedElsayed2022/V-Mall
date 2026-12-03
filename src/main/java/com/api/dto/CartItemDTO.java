package com.api.dto;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartItemDTO  {
    private Long id;
    private ProductMinDTO product ;
    private Integer quantity;
    private BigDecimal subtotal;

}
