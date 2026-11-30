package com.example.springboot.employee;

import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@AllArgsConstructor
public class UserService  {

    @Autowired
    private UserRepo userRepo;

    private static final Logger logger =
            LoggerFactory.getLogger(UserService.class);

    private static final Set<String> Allowed_Emails = new HashSet<>(
            Arrays.asList(
                    "yaho.com",
                    "NeoSoft.com",
                    "RSL.com",
                    "FSl.com",
                    "BiraSoft.com"
            )
    );

    public UserEntity saveUser(UserEntity userEntity)throws IllegalAccessException {
        String email = userEntity.getEmail();
        String domain = email.substring(email.lastIndexOf("@")+1);

        if (!Allowed_Emails.contains(domain)){
            logger.error(
                    "This Email domain not allowed",
                    userEntity.getEmail()
            );

            throw new IllegalAccessException(
                    "Email domain is not allowed"
            ) ;
        }

        if (userEntity.getAge()<18){
            logger.error(
                    "User age is below 18 ",
                    userEntity.getEmail(),
                    userEntity.getAge()
            );
            throw new IllegalAccessException(
                    "User must be 18 0r above"
            );
        }
        return userRepo.save(userEntity);
    }

    public List<UserEntity> getAll(){
        return userRepo.findAll();
    }

}
