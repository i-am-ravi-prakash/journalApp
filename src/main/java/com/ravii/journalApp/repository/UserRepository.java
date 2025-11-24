package com.ravii.journalApp.repository;

import com.ravii.journalApp.entity.JournalEntry;
import com.ravii.journalApp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, ObjectId> {

    User findByUserName(String userName);
}
