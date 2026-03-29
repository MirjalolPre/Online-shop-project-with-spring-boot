package com.mirjalol.onlineshop.mapper;

import com.mirjalol.onlineshop.dto.request.RegisterRequest;
import com.mirjalol.onlineshop.dto.response.AuthResponse;
import com.mirjalol.onlineshop.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "password", ignore = true)
    User toEntity(RegisterRequest request);

    @Mapping(target = "token", ignore = true)
    @Mapping(target = "role", expression = "java(user.getRole().name())")
    AuthResponse toAuthResponse(User user);
}