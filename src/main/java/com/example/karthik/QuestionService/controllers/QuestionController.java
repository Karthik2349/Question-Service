package com.example.karthik.QuestionService.controllers;


import com.example.karthik.QuestionService.model.Question;
import com.example.karthik.QuestionService.model.QuestionWrapper;
import com.example.karthik.QuestionService.model.Response;
import com.example.karthik.QuestionService.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {
    
    @Autowired
    QuestionService questionService;
    
    @PostMapping("create")
    public ResponseEntity<String> createQuestion(@RequestBody Question question){
        return questionService.createQuestion(question);
    }
    @GetMapping("getQuestion/{id}")
    public ResponseEntity<Question> getQuestionById(@PathVariable int id){
        return questionService.getQuestionById(id);
    }
    @GetMapping("getAllQuestions")
    public ResponseEntity<List<Question>> getQuestionById(){
        return questionService.getAllQuestions();
    }
    @GetMapping("getQuestionsByTopic/{topic}")
    public ResponseEntity<List<Question>> getQuestionByTopic(@PathVariable String topic){
        return questionService.getQuestionsByTopic(topic);
    }
    @PutMapping("update")
    public ResponseEntity<String> updateQuestion(@RequestBody Question question){
        return questionService.updateQuestion(question);
    }
    
    @GetMapping("generate")
    public ResponseEntity<List<Integer>> getQuestionsForQuiz(@RequestParam  String topic,@RequestParam int numQuestions){
        return questionService.getQuestionsForQuiz(topic,numQuestions);
    }
    
    @PostMapping("getQuestionForQuizbyIds")
    public ResponseEntity<List<QuestionWrapper>> getQuestionForQuizbyIds(@RequestBody List<Integer> questionIds){
        return questionService.getQuestionForQuizbyIds(questionIds);
    }
    
    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses){
        return questionService.getScore(responses);
    }
}
