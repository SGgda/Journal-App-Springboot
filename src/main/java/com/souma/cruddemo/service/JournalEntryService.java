package com.souma.cruddemo.service;
import com.souma.cruddemo.model.JournalEntry;
import com.souma.cruddemo.repository.JournalEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Component
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    public void saveEntry(JournalEntry journalEntry){
        journalEntryRepository.save(journalEntry);
    }

    public List<JournalEntry> getAllJournals(){
        return journalEntryRepository.findAll();
    }

    public Optional<JournalEntry> getBYId(String id){
        return journalEntryRepository.findById(id);
    }

    public void deleteAllById(String id){

        journalEntryRepository.deleteById(id);

    }






}
