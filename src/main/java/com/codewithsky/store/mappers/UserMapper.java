package com.codewithsky.store.mappers;

import com.codewithsky.store.dtos.RegisterUserRequest;
import com.codewithsky.store.dtos.UserDto;
import com.codewithsky.store.entities.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(User user);
    User toEntity(RegisterUserRequest request);
}
