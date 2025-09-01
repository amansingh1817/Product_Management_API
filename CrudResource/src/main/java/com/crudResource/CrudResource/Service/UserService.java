package com.crudResource.CrudResource.Service;


import com.crudResource.CrudResource.DTO.RegisterRequest;
import com.crudResource.CrudResource.Entity.User;

public interface UserService {


        User registerUser(RegisterRequest registerRequest);


        User loadUserByUsername(String username);


        boolean existsByUsername(String username);


        boolean existsByEmail(String email);
    }

