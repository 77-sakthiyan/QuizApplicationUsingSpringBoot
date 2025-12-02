package com.telusko.spring_quizapp_sec26.Controller;

import com.telusko.spring_quizapp_sec26.Service.QuizService;
import com.telusko.spring_quizapp_sec26.model.Question;
import com.telusko.spring_quizapp_sec26.model.QuestionWrapper;
import com.telusko.spring_quizapp_sec26.model.Quiz;
import com.telusko.spring_quizapp_sec26.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {
    @Autowired
    QuizService quizservice;
    @PostMapping("create")
    public ResponseEntity<String> createQuiz(@RequestParam String category,@RequestParam Integer numq,@RequestParam String title){
        return quizservice.createQuiz(category,numq,title);
    }

    @GetMapping("/get/{id}")
    public  ResponseEntity<List<QuestionWrapper>> getquizquestion(@PathVariable Integer id){
        return  quizservice.getquizquestion(id);
    }

    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> getresult(@PathVariable Integer id, @RequestBody List<Response> response){
        return quizservice.getresult(id,response);
    }
}
