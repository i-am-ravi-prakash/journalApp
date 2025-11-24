package com.ravii.journalApp.controller;

import com.ravii.journalApp.entity.User;
import com.ravii.journalApp.service.UserServices;
import com.ravii.journalApp.utility.Constants;
import com.ravii.journalApp.utility.Utilities;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserServices userServices;

    @GetMapping
    public ResponseEntity<?> getAllUsers(){
        List<User> allExistingUsers = userServices.getAll();
        if(Utilities.isEmpty(allExistingUsers)){
            return new ResponseEntity<>(Constants.NO_USER_FOUND, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(allExistingUsers, HttpStatus.OK);
    }

    @GetMapping("/id/{userId}")
    public ResponseEntity<User> getUserById(@PathVariable ObjectId userId){
        Optional<User> user = userServices.findById(userId);
        if(user.isPresent()){
            return new ResponseEntity<>(user.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody User user){
        try{
            userServices.saveEntry(user);
            return new ResponseEntity<>(Constants.USER_CREATION_SUCCESS_MESSAGE, HttpStatus.CREATED);
        }catch (Exception ex){
            return new ResponseEntity<>(Constants.INTERNAL_SERVER_ERROR, HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @PutMapping("/{userName}")
    public ResponseEntity<?> updateUser(@RequestBody User user, @PathVariable String userName){
        User existingUser = userServices.findByUserName(userName);
        if(!Utilities.isEmpty(existingUser)){
            existingUser.setUserName(user.getUserName());
            existingUser.setPassword(user.getPassword());
            userServices.saveEntry(existingUser);
            return new ResponseEntity<>(Constants.USER_UPDATE_SUCCESS_MESSAGE, HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(Constants.USER_NOT_FOUND_ERROR_MESSAGE, HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/id/{userId}")
    public ResponseEntity<?> deleteUserById(@PathVariable ObjectId userId){
        Optional<User> user = userServices.findById(userId);
        if(user.isPresent()){
            userServices.deleteById(userId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(Constants.USER_NOT_FOUND_ERROR_MESSAGE, HttpStatus.NOT_FOUND);
    }
}
