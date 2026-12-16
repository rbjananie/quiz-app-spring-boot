package com.springApps.QuizApp.entity;

import com.fasterxml.jackson.annotation.JsonAlias;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class Response {

    @JsonAlias("questionId")
    private Long id;

    @JsonAlias("response")
    private String answer;

}
