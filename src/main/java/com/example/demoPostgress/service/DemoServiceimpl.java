package com.example.demoPostgress.service;

import com.example.demoPostgress.entity.User;
import com.example.demoPostgress.repository.DemoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DemoServiceimpl {
    @Autowired
    private DemoRepository demoRepository;
    public User save(User user) {
        User save = demoRepository.save(user);
        return save;
    }
}
