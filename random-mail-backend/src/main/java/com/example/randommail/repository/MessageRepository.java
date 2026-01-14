package com.example.randommail.repository;

import com.example.randommail.model.Message;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface MessageRepository extends MongoRepository<Message, String> {
    List<Message> findByToUserIdOrderByCreatedAtDesc(String toUserId);
    List<Message> findByFromUserIdOrderByCreatedAtDesc(String fromUserId);
}
