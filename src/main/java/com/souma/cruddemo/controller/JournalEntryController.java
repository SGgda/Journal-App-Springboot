package com.souma.cruddemo.controller;

import com.souma.cruddemo.model.JournalEntry;
import com.souma.cruddemo.service.JournalEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/journals")
public class JournalEntryController {

    @Autowired
    JournalEntryService journalEntryService;

    @PostMapping
    public boolean createEntry(@RequestBody JournalEntry journalEntry){
        System.out.println("Saving to mongoDB database...");
        journalEntryService.saveEntry(journalEntry);
        return true;
    }

    @GetMapping
    public List<JournalEntry> getEntry(){
        System.out.println("Fetching all Journals");
        return journalEntryService.getAllJournals();
    }

    @GetMapping("/{id}")
    public Optional<JournalEntry> getEntryById(@PathVariable String id){
        return journalEntryService.getBYId(id);
    }

    @DeleteMapping("/{id}")
    public void  deleteEntry(@PathVariable String id){
        journalEntryService.deleteAllById(id);


    }

}
