package com.mirjalol.onlineshop.service;

import com.mirjalol.onlineshop.dto.response.OrderResponse;
import java.util.List;

public interface OrderService {
    OrderResponse placeOrder(String email);
    List<OrderResponse> getMyOrders(String email);
    OrderResponse getById(Long id, String email);
}