package com.telusko.spring_quizapp_sec26.Controller;

import com.telusko.spring_quizapp_sec26.Service.QuestionService;
import com.telusko.spring_quizapp_sec26.model.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {

    @Autowired
    QuestionService service;


    @GetMapping("/allquestions")
    public List<Question> getallquestons(){
        return service.getAllstudents().getBody();
    }

    @PostMapping("/addonequestion")
    public ResponseEntity<String>   addquestion(@RequestBody Question question){
        return service.addquestion(question);
    }

    @GetMapping("category/{category}")
    public ResponseEntity<List<Question>> getquestion(@PathVariable String category){
        return service.getQuestionsByCategory(category);
    }

    @DeleteMapping("id/{id}")
    public ResponseEntity<Void> deletequestion(@PathVariable Integer id){
        service.deletequestion(id);
        return null;
    }

    @PutMapping("update")
    public ResponseEntity<String> updateQuestion(@RequestBody Question question){
        return service.updateQuestion(question);

    }



}
