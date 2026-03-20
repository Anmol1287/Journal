package com.engineeringdigest.journalApp.controller;

import com.engineeringdigest.journalApp.entity.JournalEntry;
import com.engineeringdigest.journalApp.entity.User;
import com.engineeringdigest.journalApp.service.JournalEntryService;
import com.engineeringdigest.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {


    @Autowired
    private UserService userService;


    @GetMapping
    public ResponseEntity<List<User>> getAll()
    {

        List<User> all= userService.getAll();

        if(all != null && !all.isEmpty())
        {
            return new ResponseEntity<>(all, HttpStatus.OK);

        }
        else
        {
            return new ResponseEntity<>( HttpStatus.BAD_REQUEST);
        }

    }

    @PostMapping
    public void createUser(@RequestBody User user)
    {
        userService.saveEntry(user);
    }

    @PutMapping("/{userName}")
    public ResponseEntity<?> updateUser(@RequestBody User newuser,@PathVariable String userName)
    {
        User olduser = userService.findByuserName(userName);
        if(olduser!= null)
        {
            olduser.setUserName(newuser.getUserName());
            olduser.setPassword(newuser.getPassword());
            userService.saveEntry(olduser);
            //return new ResponseEntity<>(olduser, HttpStatus.OK);
            return new ResponseEntity<>(olduser,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
