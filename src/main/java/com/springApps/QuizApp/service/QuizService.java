package com.springApps.QuizApp.service;

import java.util.List;
import java.util.Optional;
import java.util.HashSet;
import java.util.Set;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.springApps.QuizApp.entity.Question;
import com.springApps.QuizApp.entity.QuestionWrapper;
import com.springApps.QuizApp.entity.Quiz;
import com.springApps.QuizApp.entity.Response;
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

    

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Long quizId) {
        Optional<Quiz> quiz = quizRepository.findById(quizId);
        if (!quiz.isPresent()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        List<QuestionWrapper> questionWrappers = quiz.get().getQuestions().stream().map(q -> {
            QuestionWrapper qw = new QuestionWrapper();
            qw.setId(q.getId());
            qw.setQuestionText(q.getQuestionText());
            qw.setOptionA(q.getOptionA());
            qw.setOptionB(q.getOptionB());
            qw.setOptionC(q.getOptionC());
            qw.setOptionD(q.getOptionD());
            return qw;
        }).toList();

        return new ResponseEntity<>(questionWrappers, HttpStatus.OK);
    }



    @Transactional(readOnly = true)
    public ResponseEntity<Integer> calculateScore(Long id, List<Response> responses) {
        Quiz quiz = quizRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Quiz not found"));
        Map<Long, Question> questionsById = quiz.getQuestions().stream()
                .collect(Collectors.toMap(Question::getId, question -> question));
        Set<Long> answeredQuestions = new HashSet<>();
        int score = 0;

        if (responses == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Responses are required");
        }
        for (Response response : responses) {
            if (response == null || response.getId() == null || response.getAnswer() == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Each response must contain id and response");
            }
            Question question = questionsById.get(response.getId());
            if (question == null || !answeredQuestions.add(response.getId())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Question ID is invalid or duplicated");
            }
            if (response.getAnswer().equals(question.getCorrectAnswer())) {
                score++;
            }
        }
        return new ResponseEntity<>(score, HttpStatus.OK);
    }

}
