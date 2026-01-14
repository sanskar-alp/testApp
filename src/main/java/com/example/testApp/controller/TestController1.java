package com.example.testApp.controller;


import com.example.testApp.dto.request.UserCreateRequestDTO;
import com.example.testApp.entity.EventDoc;
import com.example.testApp.entity.UserEntity;
import com.example.testApp.repository.EventRepository;
import com.example.testApp.repository.UserRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/test")
public class TestController1 {

    private final UserRepository userRepository;
    private final EventRepository eventRepository;

    public TestController1(UserRepository userRepository,
                            EventRepository eventRepository) {
        this.userRepository = userRepository;
        this.eventRepository = eventRepository;
    }

    @PostMapping("/write")
    @Transactional
    public Map<String, Object> write(@RequestBody UserCreateRequestDTO userCreateRequestDTO) {
        UserEntity user = new UserEntity();
        user.setName(userCreateRequestDTO.getName());
        user = userRepository.save(user);

        EventDoc event = new EventDoc();
        event.setType("USER_CREATED - "+userCreateRequestDTO.getName());
        event = eventRepository.save(event);

        return Map.of(
                "postgresUserId", user.getId(),
                "mongoEventId", event.getId()
        );
    }

    @GetMapping("/read")
    public Map<String, Object> read() {
        List<UserEntity> users = userRepository.findAll();
        List<EventDoc> events = eventRepository.findAll();

        return Map.of(
                "usersFromPostgres", users,
                "eventsFromMongo", events
        );
    }
}
