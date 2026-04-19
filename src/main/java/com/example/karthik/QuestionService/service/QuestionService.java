package com.example.karthik.QuestionService.service;

import com.example.karthik.QuestionService.model.Question;
import com.example.karthik.QuestionService.model.QuestionWrapper;
import com.example.karthik.QuestionService.model.Response;
import com.example.karthik.QuestionService.repository.QuestionDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuestionService {
    @Autowired
    QuestionDao questionDao;
    public ResponseEntity<String> createQuestion(Question question) {
        try {
            if (questionDao.findById(question.getId()).isEmpty()) {
                questionDao.save(question);
                return ResponseEntity.status(HttpStatus.CREATED)
                        .body("Successfully saved");
            } else {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body("Question Already Exists");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<String>("Saving Unsuccessful",HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<Question> getQuestionById(int id) {
        try {
            Optional<Question> question = questionDao.findById(id);
            if (question.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(null);
            } else {
                return ResponseEntity.status(HttpStatus.OK)
                        .body(question.orElse(null));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<Question>(new Question(),HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<String> updateQuestion(Question question) {
        try {
            if (questionDao.findById(question.getId()).isEmpty()) {
                questionDao.save(question);
                return ResponseEntity.status(HttpStatus.OK)
                        .body("Successfully saved");
            } else {
                questionDao.save(question);
                return ResponseEntity.status(HttpStatus.OK)
                        .body("Question Updated");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<String>("update unsuccessful",HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>> getAllQuestions() {
        try {
            List<Question> questions = questionDao.findAll();
            return ResponseEntity.status(HttpStatus.OK)
                    .body(questions);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<List<Question>>(new ArrayList<Question>(),HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>> getQuestionsByTopic(String topic) {
        try {
            List<Question> questionByTopic = questionDao.findByTopic(topic);
            return ResponseEntity.status(HttpStatus.OK)
                    .body(questionByTopic);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<List<Question>>(new ArrayList<Question>(),HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Integer>> getQuestionsForQuiz(String topic, int numQuestions) {
        List<Integer> questionsFromDb= questionDao.getQuestions(topic,numQuestions);
        return new ResponseEntity<>(questionsFromDb,HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionForQuizbyIds(List<Integer> questionIds) {
        List<Question> questionsFromDb = questionDao.getQuestionForQuizbyIds(questionIds);
        List<QuestionWrapper> questionsToQuizApp = new ArrayList<>();
        for(Question q: questionsFromDb){
            QuestionWrapper qw = new QuestionWrapper(q.getId(),q.getOption4(),q.getOption3(),q.getOption2(),q.getOption1(),q.getQuestion());
            questionsToQuizApp.add(qw);
        }
        return new ResponseEntity<>(questionsToQuizApp,HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(List<Response> responses) {
        int score = 0;
        for(Response r: responses){
            Optional<Question> q = questionDao.findById(r.getId());
            if(r.getResponse().equals(q.get().getAnswer())){
                score++;
            }
        }
        return new ResponseEntity<>(score,HttpStatus.OK);
    }
}
