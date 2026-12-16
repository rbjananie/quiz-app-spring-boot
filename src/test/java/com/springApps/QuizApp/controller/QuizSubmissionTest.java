package com.springApps.QuizApp.controller;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.springApps.QuizApp.entity.Question;
import com.springApps.QuizApp.entity.Quiz;
import com.springApps.QuizApp.repository.QuizRepository;
import com.springApps.QuizApp.service.QuizService;

class QuizSubmissionTest {
    private MockMvc mvc;

    @BeforeEach
    void setUp() {
        QuizRepository repository = mock(QuizRepository.class);
        Question first = question(17L, "public");
        Question second = question(12L, "string");
        Quiz quiz = new Quiz();
        quiz.setQuestions(List.of(second, first));
        when(repository.findById(1L)).thenReturn(Optional.of(quiz));

        QuizService service = new QuizService();
        ReflectionTestUtils.setField(service, "quizRepository", repository);
        QuizController controller = new QuizController();
        ReflectionTestUtils.setField(controller, "quizService", service);
        mvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void scoresPostmanRequestByQuestionId() throws Exception {
        mvc.perform(post("/quiz/submit/1").contentType(MediaType.APPLICATION_JSON)
                .content("[{\"id\":17,\"response\":\"public\"},{\"id\":12,\"response\":\"string\"}]"))
                .andExpect(status().isOk()).andExpect(content().string("2"));
    }

    @Test
    void acceptsExistingFieldNamesAndScoresWrongAnswers() throws Exception {
        mvc.perform(post("/quiz/submit/1").contentType(MediaType.APPLICATION_JSON)
                .content("[{\"questionId\":17,\"answer\":\"wrong\"}]"))
                .andExpect(status().isOk()).andExpect(content().string("0"));
    }

    @Test
    void rejectsMissingAnswers() throws Exception {
        mvc.perform(post("/quiz/submit/1").contentType(MediaType.APPLICATION_JSON)
                .content("[{\"id\":17}]"))
                .andExpect(status().isBadRequest());
    }

    private static Question question(Long id, String answer) {
        Question question = new Question();
        question.setId(id);
        question.setCorrectAnswer(answer);
        return question;
    }
}