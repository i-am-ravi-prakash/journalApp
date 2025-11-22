package com.ravii.journalApp.controller;

import com.ravii.journalApp.entity.JournalEntry;
import com.ravii.journalApp.service.JournalEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/journal/")
public class JournalEntryController {

    @Autowired
    private JournalEntryService journalEntryService;

    @GetMapping
    public List<JournalEntry> getAll(){
        return journalEntryService.getAll();
    }

    @PostMapping
    public JournalEntry createEntry(@RequestBody JournalEntry newJournalEntry){
        newJournalEntry.setDate(LocalDateTime.now());
        journalEntryService.saveEntry(newJournalEntry);
        return newJournalEntry;
    }

    @GetMapping("id/{journalId}")
    public JournalEntry getJournalEntryById(@PathVariable ObjectId journalId){
        return journalEntryService.findById(journalId).orElse(null);
    }

    @DeleteMapping("id/{journalId}")
    public boolean deleteJournalById(@PathVariable ObjectId journalId){
        journalEntryService.deleteById(journalId);
        return true;
    }

    @PutMapping("id/{journalId}")
    public JournalEntry updateJournalById(@PathVariable ObjectId journalId, @RequestBody JournalEntry updatedEntry){
        JournalEntry oldEntry = journalEntryService.findById(journalId).orElse(null);
        if(oldEntry != null){
            oldEntry.setTitle(updatedEntry.getTitle() != null && !updatedEntry.getTitle().equals("") ? updatedEntry.getTitle() : oldEntry.getTitle());
            oldEntry.setContent(updatedEntry.getContent() != null && !updatedEntry.getContent().equals("") ? updatedEntry.getContent() : oldEntry.getContent());
        }
        journalEntryService.saveEntry(oldEntry);
        return oldEntry;
    }

}
