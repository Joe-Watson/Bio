package com.testing.demo.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.testing.demo.entity.JournalEntry;

@RestController
@RequestMapping("/journal")
public class SimpleController {
//TODO

    private Map<Long, JournalEntry> journEntries = new HashMap<>();

    @GetMapping("/abc")
    public List<JournalEntry> getAll() {
        return new ArrayList<>(journEntries.values());
    }

    @PostMapping("/abc")

    public boolean createEntry(@RequestBody JournalEntry myEntry) {
        //TODO 
        journEntries.put(myEntry.getId(), myEntry);
        return true;
    }
}
