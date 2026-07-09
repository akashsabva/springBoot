package com.codewithsky.store.controller;

import com.codewithsky.store.dtos.RegisterUserRequest;
import com.codewithsky.store.dtos.UserDto;
import com.codewithsky.store.entities.User;
import com.codewithsky.store.mappers.UserMapper;
import com.codewithsky.store.repositories.UserRepository;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Iterator;
import java.util.Set;

@Getter
@AllArgsConstructor
@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @GetMapping
    public Iterable<UserDto> getAllUsers(
            @RequestParam(required = false, defaultValue = "name", name = "sort") String sort
    ) {
        if(!Set.of("name", "email").contains(sort))
            sort = "name";
//        return userRepository.findAll().stream().map(user -> new UserDto(user.getID(), user.getNAME(), user.getEMAIL())).toList();
        return userRepository.findAll(Sort.by(sort.toUpperCase()))
                .stream()
                .map(userMapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUser(@PathVariable Integer id) {
        var user = userRepository.findById(id).orElse(null);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(userMapper.toDto(user));
    }

    @PostMapping
    public UserDto createUser(@RequestBody RegisterUserRequest request) {
        var user = userMapper.toEntity(request);
        System.out.println(user);
        return null;
    }

}
