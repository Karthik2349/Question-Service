package com.example.karthik.QuestionService.repository;

import com.example.karthik.QuestionService.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionDao extends JpaRepository<Question, Integer> {
    
    List<Question> findByTopic(String topic);

    @Query("SELECT q.id from Question q where q.topic = :topic ORDER BY RANDOM() LIMIT :numQuestions")
    List<Integer> getQuestions(String topic, int numQuestions);

    @Query("SELECT q from Question q WHERE q.id IN (:questionIds)")
    List<Question> getQuestionForQuizbyIds(List<Integer> questionIds);
}
