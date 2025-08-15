package com.example.demoPostgress.repository;

import com.example.demoPostgress.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DemoRepository extends JpaRepository<User,String> {

}
