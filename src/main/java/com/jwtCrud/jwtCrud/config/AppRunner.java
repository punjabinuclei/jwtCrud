package com.jwtCrud.jwtCrud.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.jwtCrud.jwtCrud.model.Role;
import com.jwtCrud.jwtCrud.model.User;
import com.jwtCrud.jwtCrud.repo.RoleRepo;
import com.jwtCrud.jwtCrud.repo.UserRepo;

@Component
public class AppRunner implements ApplicationRunner {

    @Autowired
    RoleRepo roleRepo;

    @Autowired
    UserRepo userRepo;

    @Override
    public void run(ApplicationArguments args) throws Exception {

        Role role1 = new Role();
        role1.setRoleName("ADMIN");

        Role role2 = new Role();
        role2.setRoleName("USER");

        // Save Role
        Role saveRole1 = roleRepo.save(role1);
        Role saveRole2 = roleRepo.save(role2);

        User user = new User();
        user.setEmail("guppi@0204");
        user.setPass("1234");
        user.setRole(saveRole1);

        User user2 = new User();
        user2.setEmail("namit@0204");
        user2.setPass("1234");
        user2.setRole(saveRole2);

        userRepo.save(user);
        userRepo.save(user2);
    }

}
