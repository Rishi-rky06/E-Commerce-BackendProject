package com.example.Minor_Project.dto;

import com.example.Minor_Project.entity.OrderItem;
import lombok.*;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemDto {
    private Long id;
    private Integer quantity;
    private Double price;
    private String productName;
    private Double totalPrice;


    public static OrderItemDto mapOrderItemToDto(OrderItem orderItem){
        OrderItemDto orderItemDto = OrderItemDto.builder()
                .id(orderItem.getId())
                .price(orderItem.getPrice())
                .quantity(orderItem.getQuantity())
                .totalPrice(orderItem.getPrice()*orderItem.getQuantity())
                .productName(orderItem.getProduct().getName())
                .build();
        return orderItemDto;
    }
}
