package com.example.quizapp.service;

import com.example.quizapp.model.QuizQuestion;
import com.example.quizapp.repository.QuizRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class QuizService {

    private final QuizRepository quizRepository;

    public QuizService(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    public List<QuizQuestion> getAllQuestions() {
        return quizRepository.findAll();
    }

    public int calculateScore(Map<Integer, String> answers) {
        int score = 0;

        for (Map.Entry<Integer, String> entry : answers.entrySet()) {
            QuizQuestion q = quizRepository.findById(entry.getKey())
                    .orElseThrow(() -> new IllegalArgumentException("Invalid question ID"));

            if (q.getCorrectOption() == entry.getValue().charAt(0)) {
                score++;
            }
        }
        return score;
    }

    public int getTotalQuestions() {
        return quizRepository.findAll().size();
    }

    public void addQuestion(QuizQuestion question) {
        quizRepository.save(question);
    }
}
