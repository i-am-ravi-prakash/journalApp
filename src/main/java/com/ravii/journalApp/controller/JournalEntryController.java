package com.ravii.journalApp.controller;

import com.ravii.journalApp.entity.JournalEntry;
import com.ravii.journalApp.entity.User;
import com.ravii.journalApp.service.JournalEntryService;
import com.ravii.journalApp.service.UserServices;
import com.ravii.journalApp.utility.Utilities;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/journal/")
public class JournalEntryController {

    @Autowired
    private JournalEntryService journalEntryService;
    @Autowired
    private UserServices userServices;

    @GetMapping("{userName}")
    public ResponseEntity<?> getAllJournalEntriesOfUser(@PathVariable String userName) {
        User user = userServices.findByUserName(userName);
        List<JournalEntry> allJournalEntries = user.getJournalEntries();
        if (!Utilities.isEmpty(allJournalEntries)) {
            return new ResponseEntity<>(allJournalEntries, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("{userName}")
    public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry newJournalEntry, @PathVariable String userName) {
        try {
            journalEntryService.saveEntry(newJournalEntry, userName);
            return new ResponseEntity<>(newJournalEntry, HttpStatus.CREATED);
        } catch (Exception ex) {
            return new ResponseEntity<>(newJournalEntry, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("id/{journalId}")
    public ResponseEntity<JournalEntry> getJournalEntryById(@PathVariable ObjectId journalId) {
        Optional<JournalEntry> journalEntry = journalEntryService.findById(journalId);
        if (journalEntry.isPresent()) {
            return new ResponseEntity<>(journalEntry.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("id/{userName}/{journalId}")
    public ResponseEntity<JournalEntry> deleteJournalById(@PathVariable ObjectId journalId, @PathVariable String userName) {
        journalEntryService.deleteById(journalId, userName);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("id/{userName}/{journalId}")
    public ResponseEntity<JournalEntry> updateJournalById(@PathVariable ObjectId journalId, @RequestBody JournalEntry updatedEntry, @PathVariable String userName) {
        JournalEntry oldEntry = journalEntryService.findById(journalId).orElse(null);
        if (oldEntry != null) {
            oldEntry.setTitle(!Utilities.isEmpty(updatedEntry.getTitle()) ? updatedEntry.getTitle() : oldEntry.getTitle());
            oldEntry.setContent(!Utilities.isEmpty(updatedEntry.getContent()) ? updatedEntry.getContent() : oldEntry.getContent());
            journalEntryService.saveEntry(oldEntry);
            return new ResponseEntity<>(oldEntry, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

}
