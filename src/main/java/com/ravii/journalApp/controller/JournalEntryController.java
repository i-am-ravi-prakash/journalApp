package com.ravii.journalApp.controller;

import com.ravii.journalApp.entity.JournalEntry;
import com.ravii.journalApp.utility.Utilities;
import org.springframework.web.bind.annotation.*;

import java.sql.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/_journal/")
public class JournalEntryController {

    private Map<Long, JournalEntry> journalEntries = new HashMap<>();

    @GetMapping
    public List<JournalEntry> getAll(){
        return new ArrayList<>(journalEntries.values());
    }

    @PostMapping
    public boolean createEntry(@RequestBody JournalEntry newJournalEntry){
        //long journalID = Utilities.generateLongID();
        journalEntries.put(newJournalEntry.getId(), newJournalEntry);
        return true;
    }

    @GetMapping("id/{journalId}")
    public JournalEntry getById(@PathVariable Long journalId){
        return journalEntries.get(journalId);
    }

    @DeleteMapping("id/{journalId}")
    public JournalEntry deleteJournalById(@PathVariable Long journalId){
        return journalEntries.remove(journalId);
    }

    @PutMapping("id/{journalId}")
    public JournalEntry updateJournalById(@PathVariable Long journalId, @RequestBody JournalEntry updatedEntry){
        return journalEntries.put(journalId, updatedEntry);
    }

}
