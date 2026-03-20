package com.engineeringdigest.journalApp.service;

import com.engineeringdigest.journalApp.entity.JournalEntry;
import com.engineeringdigest.journalApp.entity.User;
import com.engineeringdigest.journalApp.repository.JournalEntryRepository;
import com.engineeringdigest.journalApp.repository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
public class UserService {

    @Autowired
    public UserRepository userRepository;

    public void saveEntry(User user)
    {
        try {

            userRepository.save(user);
        }catch(Exception e) {
            throw new RuntimeException(e);
        }
    }


    public List<User> getAll()
    {


        return userRepository.findAll();
    }

    public Optional<User> findById(ObjectId ID)
    {
        return userRepository.findById(ID);
    }

    public void deleteByID(ObjectId ID)
    {
        userRepository.deleteById(ID);
    }

    public User findByuserName(String userName)
    {
        return userRepository.findByuserName(userName);
    }

}
