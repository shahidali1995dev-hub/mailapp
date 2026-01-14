package com.example.randommail.controller;

import com.example.randommail.model.Message;
import com.example.randommail.repository.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/messages")
@CrossOrigin(origins = "*")
public class MessageController {

    @Autowired
    private MessageRepository messageRepository;

    @PostMapping
    public ResponseEntity<?> sendMessage(@RequestBody Message msg) {
        messageRepository.save(msg);
        return ResponseEntity.ok(Map.of("message", "sent", "id", msg.getId()));
    }

    @GetMapping("/inbox/{userId}")
    public ResponseEntity<List<Message>> inbox(@PathVariable String userId) {
        return ResponseEntity.ok(messageRepository.findByToUserIdOrderByCreatedAtDesc(userId));
    }

    @GetMapping("/sent/{userId}")
    public ResponseEntity<List<Message>> sent(@PathVariable String userId) {
        return ResponseEntity.ok(messageRepository.findByFromUserIdOrderByCreatedAtDesc(userId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> view(@PathVariable String id) {
        var m = messageRepository.findById(id);
        return m.isPresent() ? ResponseEntity.ok(m.get()) : ResponseEntity.notFound().build();
    }
}
