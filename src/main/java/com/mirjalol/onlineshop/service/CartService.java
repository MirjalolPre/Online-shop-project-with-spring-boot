package com.mirjalol.onlineshop.service;

import com.mirjalol.onlineshop.dto.request.CartRequest;
import com.mirjalol.onlineshop.dto.response.CartItemResponse;
import java.util.List;

public interface CartService {
    CartItemResponse addToCart(CartRequest request, String email);
    List<CartItemResponse> getCart(String email);
    void removeFromCart(Long cartItemId, String email);
    void clearCart(String email);
}