package com.engineeringdigest.journalApp.service;

import com.engineeringdigest.journalApp.entity.JournalEntry;
import com.engineeringdigest.journalApp.entity.User;
import com.engineeringdigest.journalApp.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
public class JournalEntryService {

    @Autowired
    public JournalEntryRepository journalEntryRepository;

    @Autowired UserService userService;

    @Transactional
    public void saveEntry(JournalEntry journalEntry, String userName)
    {

        try {
            User user=userService.findByuserName(userName);
            journalEntry.setDate(LocalDateTime.now());
            JournalEntry save = journalEntryRepository.save(journalEntry);
            user.getJournalEntries().add(save);
            userService.saveEntry(user);
        }catch(Exception e) {
            throw new RuntimeException("ERROR:" ,e);
        }
    }

    public void saveEntry(JournalEntry journalEntry)
    {

        try {
            journalEntryRepository.save(journalEntry);
        }catch(Exception e) {
            throw new RuntimeException(e);
        }
    }



    public List<JournalEntry> getAll()
    {

        System.out.println("service");
        return journalEntryRepository.findAll();
    }

    public Optional<JournalEntry> findById(ObjectId ID)
    {
        return journalEntryRepository.findById(ID);
    }

    public void deleteByID(ObjectId ID, String userName)
    {
        User user=userService.findByuserName(userName);
        user.getJournalEntries().removeIf(x -> x.getId().equals(ID));
        userService.saveEntry(user);
        journalEntryRepository.deleteById(ID);
    }

}
