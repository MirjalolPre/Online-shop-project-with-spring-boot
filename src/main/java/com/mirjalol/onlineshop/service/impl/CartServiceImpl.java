package com.mirjalol.onlineshop.service.impl;

import com.mirjalol.onlineshop.dto.request.CartRequest;
import com.mirjalol.onlineshop.dto.response.CartItemResponse;
import com.mirjalol.onlineshop.entity.CartItem;
import com.mirjalol.onlineshop.entity.Product;
import com.mirjalol.onlineshop.entity.User;
import com.mirjalol.onlineshop.exception.ResourceNotFoundException;
import com.mirjalol.onlineshop.mapper.CartMapper;
import com.mirjalol.onlineshop.repository.CartItemRepository;
import com.mirjalol.onlineshop.repository.ProductRepository;
import com.mirjalol.onlineshop.repository.UserRepository;
import com.mirjalol.onlineshop.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final CartMapper cartMapper;

    @Override
    public CartItemResponse addToCart(CartRequest request, String email) {
        User user = getUser(email);
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product not found"));

        CartItem cartItem = cartItemRepository
                .findByUserAndProductId(user, request.getProductId())
                .orElse(CartItem.builder()
                        .user(user)
                        .product(product)
                        .quantity(0)
                        .build());

        cartItem.setQuantity(cartItem.getQuantity() + request.getQuantity());
        return cartMapper.toResponse(cartItemRepository.save(cartItem));
    }

    @Override
    public List<CartItemResponse> getCart(String email) {
        User user = getUser(email);
        return cartItemRepository.findByUser(user)
                .stream()
                .map(cartMapper::toResponse)
                .toList();
    }

    @Override
    public void removeFromCart(Long cartItemId, String email) {
        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cart item not found"));
        cartItemRepository.delete(cartItem);
    }

    @Override
    @Transactional
    public void clearCart(String email) {
        User user = getUser(email);
        cartItemRepository.deleteByUser(user);
    }

    private User getUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));
    }
}