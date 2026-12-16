package com.springApps.QuizApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.springApps.QuizApp.entity.Question;
import com.springApps.QuizApp.entity.Quiz;
import com.springApps.QuizApp.repository.QuestionRepository;
import com.springApps.QuizApp.repository.QuizRepository;

/**
 * QuizService
 */
@Service
public class QuizService {

    @Autowired
    QuizRepository quizRepository;

    @Autowired
    QuestionRepository questionRepository;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {


        List<Question> questions = questionRepository.findRandomQuestionsByCategory(category, numQ);

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);
        quizRepository.save(quiz);
        
        
        return new ResponseEntity<>("Quiz created successfully", HttpStatus.CREATED);
    }

}
