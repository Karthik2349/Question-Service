package com.example.karthik.QuestionService.model;

import lombok.Data;

@Data
public class QuestionWrapper {
    private int id;
    private String question;
    private String option1;
    private String option2;
    private String option3;

    public QuestionWrapper(int id, String option4, String option3, String option2, String option1, String question) {
        this.id = id;
        this.option4 = option4;
        this.option3 = option3;
        this.option2 = option2;
        this.option1 = option1;
        this.question = question;
    }

    private String option4;
}
