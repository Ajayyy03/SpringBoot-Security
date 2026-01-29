package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.entity.Demo;

@Repository
public interface DemoRepository extends JpaRepository<Demo, Integer> {

	Demo getByName(String name);
}
