package com.engineeringdigest.journalApp.controller;

import com.engineeringdigest.journalApp.entity.JournalEntry;
import com.engineeringdigest.journalApp.entity.User;
import com.engineeringdigest.journalApp.service.JournalEntryService;
import com.engineeringdigest.journalApp.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/journal")
public class JournalEntryControllerV2 {

    @Autowired
    private JournalEntryService journalEntryService;

    @Autowired
    private UserService userService;


    @GetMapping("{userName}")
    public ResponseEntity<List<JournalEntry>> getAllJournalEntriesOfUser(@PathVariable String userName)
    {
        User user=userService.findByuserName(userName);
        List<JournalEntry> all= user.getJournalEntries();

        if(all != null && !all.isEmpty())
        {
            return new ResponseEntity<>(all, HttpStatus.OK);

        }
        else
        {
            return new ResponseEntity<>( HttpStatus.BAD_REQUEST);
        }

    }

    @PostMapping("{userName}")
    public ResponseEntity<JournalEntry>
    createEntry(@RequestBody JournalEntry demojournalEntry,@PathVariable String userName) //@org.jetbrains.annotations.NotNull
    {
        try {

            journalEntryService.saveEntry(demojournalEntry,userName);
            return new ResponseEntity<>(demojournalEntry, HttpStatus.OK);
        } catch (Exception e)
        {
            return new ResponseEntity<>( HttpStatus.BAD_REQUEST);
        }

    }

    @GetMapping("id/{myId}")
    public ResponseEntity<JournalEntry> getJournalEntryByID(@PathVariable ObjectId myId) {
        
        Optional<JournalEntry> journalEntry=journalEntryService.findById(myId);
        if (journalEntry.isPresent())
        {
            
            return new ResponseEntity<>(journalEntry.get(), HttpStatus.OK);
            
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }


    @DeleteMapping("id/{userName}/{myId}")
//    @GetMapping("id/remove/{myId}")
    public ResponseEntity<JournalEntry>  removeJournalEntryByID(@PathVariable ObjectId myId,@PathVariable String userName) {

        Optional<JournalEntry> journalEntry=journalEntryService.findById(myId);
        if (journalEntry.isPresent())
        {
            journalEntryService.deleteByID(myId,userName);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);

        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }



    }

    //PutMapping
   // @GetMapping("id/update/{Id}")
     @PutMapping("id/{userName}/{Id}")
     public ResponseEntity<JournalEntry> updateJournalEntryByID
    (@PathVariable ObjectId Id, @RequestBody JournalEntry newJournalEntry,@PathVariable String userName) {
        JournalEntry oldJournalEntry= journalEntryService.findById(Id).orElse(null);

        if(oldJournalEntry!=null)
        {
            oldJournalEntry.setTitle(
                    newJournalEntry.getTitle() != null  && !newJournalEntry.getTitle().equals("")?
                            newJournalEntry.getTitle() : oldJournalEntry.getTitle());

            oldJournalEntry.setContent(
                    newJournalEntry.getContent() != null && !newJournalEntry.getContent().equals("")?
                            newJournalEntry.getContent() : oldJournalEntry.getContent());

            journalEntryService.saveEntry(oldJournalEntry);

            return new ResponseEntity<>(oldJournalEntry, HttpStatus.OK);

        }
        else
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);

        }


    }


}
