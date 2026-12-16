package com.springApps.QuizApp.entity;

import lombok.Data;

//It hides only the correct answer to the question

@Data
public class QuestionWrapper {

    private Long id;

    private String questionText;
    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;

}
