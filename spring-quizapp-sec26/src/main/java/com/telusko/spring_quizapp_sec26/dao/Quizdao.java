package com.telusko.spring_quizapp_sec26.dao;

import com.telusko.spring_quizapp_sec26.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Quizdao extends JpaRepository<Quiz,Integer> {
}
