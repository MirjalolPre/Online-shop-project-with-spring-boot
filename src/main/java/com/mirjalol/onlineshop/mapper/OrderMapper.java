package com.mirjalol.onlineshop.mapper;

import com.mirjalol.onlineshop.dto.response.OrderItemResponse;
import com.mirjalol.onlineshop.dto.response.OrderResponse;
import com.mirjalol.onlineshop.entity.Order;
import com.mirjalol.onlineshop.entity.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(target = "status", expression = "java(order.getStatus().name())")
    OrderResponse toResponse(Order order);

    @Mapping(target = "productName", source = "product.name")
    OrderItemResponse toItemResponse(OrderItem orderItem);
}