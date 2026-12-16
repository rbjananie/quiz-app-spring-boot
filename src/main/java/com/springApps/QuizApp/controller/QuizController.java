package com.springApps.QuizApp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.http.ResponseEntity;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.springApps.QuizApp.entity.Question;
import com.springApps.QuizApp.entity.QuestionWrapper;
import com.springApps.QuizApp.entity.Response;
import com.springApps.QuizApp.service.QuizService;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/quiz")
public class QuizController {

    @Autowired
    QuizService quizService;

    @PostMapping("/create")
    public ResponseEntity<String> createQuiz(
            @RequestParam("category") String category,
            @RequestParam("numQ") int numQ,
            @RequestParam("title") String title) {

        return quizService.createQuiz(category, numQ, title);
    }

    @GetMapping("/get/{quizId}")
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(@PathVariable Long quizId) {
        return quizService.getQuizQuestions(quizId);
    }

    @PostMapping("/submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable Long id, @RequestBody List<Response> responses) {
        return quizService.calculateScore(id, responses);
    }
    

}
