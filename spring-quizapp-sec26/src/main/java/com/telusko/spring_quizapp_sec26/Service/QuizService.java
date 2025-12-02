package com.telusko.spring_quizapp_sec26.Service;

import com.telusko.spring_quizapp_sec26.dao.QuestionDao;
import com.telusko.spring_quizapp_sec26.dao.Quizdao;
import com.telusko.spring_quizapp_sec26.model.Question;
import com.telusko.spring_quizapp_sec26.model.QuestionWrapper;
import com.telusko.spring_quizapp_sec26.model.Quiz;
import com.telusko.spring_quizapp_sec26.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {
    @Autowired
    Quizdao quizdao;
    @Autowired
    QuestionDao questionDao;




//    public ResponseEntity<String> createQuiz(String category, Integer numq, String title) {
//        List<Question> questions = questionDao.findRandomQuestionsByCategory(category,numq);
//        Quiz quiz =new Quiz();
//        quiz.setQuestions(questions);
//        quiz.setTitle(title);
//        quizdao.save(quiz);
//        return new ResponseEntity<String>("hiiii", HttpStatus.OK);
//
//
//    }
    public ResponseEntity<String> createQuiz(String category,Integer numq,String title){
        List<Question> questions= questionDao.findRandomQuestionsByCategory(category,numq);
        Quiz quiz=new Quiz();
        quiz.setQuestions(questions);
        quiz.setTitle(title);
        quizdao.save(quiz);
        return  new ResponseEntity<String>("hii",HttpStatus.OK);
    }

//    public ResponseEntity<List<QuestionWrapper>> getquizquestion(Integer id) {
//        Optional<Quiz> quiz=  quizdao.findById(id);
//        List<Question> get=quiz.get().getQuestions();
//        List<QuestionWrapper> questionsforuser=new ArrayList<>();
//        for(Question q:get){
//            QuestionWrapper qw=new QuestionWrapper(q.getId(),q.getQuestionTitle(),q.getOption1(),q.getOption2(),q.getOption3(),q.getOption4());
//            questionsforuser.add(qw);
//        }
//        return new ResponseEntity<>(questionsforuser,HttpStatus.OK);
//    }
    public ResponseEntity<List<QuestionWrapper>> getquizquestion(Integer id){
        Optional<Quiz> quiz =quizdao.findById(id);
        List<Question> get=quiz.get().getQuestions();
        List<QuestionWrapper> questionsforuser=new ArrayList<>();
        for(Question q:get){
            QuestionWrapper qw=new QuestionWrapper(q.getId(),q.getQuestionTitle(),q.getOption1(),q.getOption2(),q.getOption3(),q.getOption4());
            questionsforuser.add(qw);
        }
        return  new ResponseEntity<>(questionsforuser,HttpStatus.CREATED);


    }

    public ResponseEntity<Integer> getresult(Integer id, List<Response> response) {
        Quiz quiz=quizdao.findById(id).get();
        List<Question> questions =quiz.getQuestions();
        int mark=0;
        int i=0;
        for(Response r:response){
            if(r.getResponse().equals(questions.get(i).getRightAnswer())){
                mark++;
            }
            i++;
        }
        return new ResponseEntity<Integer>(mark,HttpStatus.OK);

    }
}
