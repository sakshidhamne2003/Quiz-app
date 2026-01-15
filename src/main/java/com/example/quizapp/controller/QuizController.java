package com.example.quizapp.controller;

import com.example.quizapp.model.QuizQuestion;
import com.example.quizapp.service.QuizService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/quiz")
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    // ✅ 1. GET QUESTIONS (NO ANSWERS EXPOSED)
    @GetMapping("/questions")
    public ResponseEntity<List<Map<String, Object>>> getQuestions() {

        List<QuizQuestion> questions = quizService.getAllQuestions();
        List<Map<String, Object>> response = new ArrayList<>();

        for (QuizQuestion q : questions) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", q.getId());
            map.put("question", q.getQuestion());

            // NULL SAFE options
            List<String> options = new ArrayList<>();
            options.add(q.getOptionA());
            options.add(q.getOptionB());
            options.add(q.getOptionC());
            options.add(q.getOptionD());

            map.put("options", options);
            response.add(map);
        }

        return ResponseEntity.ok(response);
    }

    // ✅ 2. SUBMIT QUIZ
    @PostMapping("/submit")
    public ResponseEntity<Map<String, Object>> submitQuiz(
            @RequestBody Map<String, Object> request) {

        Map<String, String> rawAnswers =
                (Map<String, String>) request.get("answers");

        Map<Integer, String> answers = new HashMap<>();
        for (Map.Entry<String, String> e : rawAnswers.entrySet()) {
            answers.put(Integer.parseInt(e.getKey()), e.getValue());
        }

        int score = quizService.calculateScore(answers);
        int total = quizService.getTotalQuestions();

        return ResponseEntity.ok(
                Map.of("score", score, "total", total)
        );
    }

    // ✅ 3. ADD QUESTION (ADMIN)
    @PostMapping("/question")
    public ResponseEntity<String> addQuestion(
            @RequestBody QuizQuestion question) {

        quizService.addQuestion(question);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Question added successfully");
    }
}

