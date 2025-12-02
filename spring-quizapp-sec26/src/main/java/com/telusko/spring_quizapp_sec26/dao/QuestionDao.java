package com.telusko.spring_quizapp_sec26.dao;

import com.telusko.spring_quizapp_sec26.model.Question;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface QuestionDao extends JpaRepository<Question, Integer> {
    List<Question> findByCategory(String category);

    @Query(value = "SELECT * FROM question q Where q.category=:category ORDER BY RANDOM() LIMIT :numq",nativeQuery = true)
    List<Question> findRandomQuestionsByCategory(@Param("category") String category, @Param("numq") Integer numq);
}
