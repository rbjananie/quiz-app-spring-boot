package com.springApps.QuizApp.repository;

import org.springframework.stereotype.Repository;

import com.springApps.QuizApp.entity.Quiz;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizRepository extends JpaRepository<Quiz, Long> {

}
