package com.telusko.spring_quizapp_sec26.Service;

import com.telusko.spring_quizapp_sec26.dao.QuestionDao;
import com.telusko.spring_quizapp_sec26.model.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;



@Service
public class QuestionService {
    @Autowired
    QuestionDao dao;

    public ResponseEntity<List<Question>> getAllstudents(){
        try {
            List<Question> q=dao.findAll(Sort.by("id"));
            return new ResponseEntity<>(q, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();

        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);


    }



    public ResponseEntity<String> addquestion(Question question) {
        try {
            dao.save(question);
            return new ResponseEntity<>("success",HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>("",HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {
        try {
            return new ResponseEntity<>(dao.findByCategory(category), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<Void> deletequestion(Integer id) {
        try{
           dao.deleteById(id);
           return new ResponseEntity<>(HttpStatus.OK);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return new ResponseEntity<>(null,HttpStatus.BAD_REQUEST);
    }


    public ResponseEntity<String> updateQuestion(Question Question) {
        try {
            dao.save(Question);
            return new ResponseEntity<>("updated", HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(" ", HttpStatus.BAD_REQUEST);
    }
}
