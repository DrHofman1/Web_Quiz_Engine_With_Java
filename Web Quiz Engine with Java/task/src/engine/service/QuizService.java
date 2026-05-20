package engine.service;

import engine.dto.Quiz;
import engine.entitiy.Answer;
import engine.entitiy.CompletedQuiz;
import engine.entitiy.QuizAnswer;
import engine.repository.CompletedQuizRepository;
import engine.repository.QuizRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class QuizService {

    private final QuizRepository quizRepository;
    private final CompletedQuizRepository completedQuizRepository;

    public QuizService(QuizRepository quizRepository,
                       CompletedQuizRepository completedQuizRepository) {
        this.quizRepository = quizRepository;
        this.completedQuizRepository = completedQuizRepository;
    }

    public Quiz createQuiz(Quiz quiz, String authorEmail) {
        if (quiz.getTitle() == null || quiz.getTitle().isEmpty()) {
            return null;
        }

        if (quiz.getText() == null || quiz.getText().isEmpty()) {
            return null;
        }

        if (quiz.getOptions() == null || quiz.getOptions().size() < 2) {
            return null;
        }

        if (quiz.getAnswer() == null) {
            quiz.setAnswer(new ArrayList<>());
        }

        quiz.setCreatorEmail(authorEmail);

        return quizRepository.save(quiz);
    }

    public Page<Quiz> getQuizzes(int page) {
        return quizRepository.findAll(PageRequest.of(page, 10));
    }

    public Quiz findQuizById(int id) {
        return quizRepository.findById(id).orElse(null);
    }

    public QuizAnswer findQuizAnswerById(int id, Answer answer, String userEmail) {
        Quiz quiz = findQuizById(id);

        if (quiz == null) {
            return null;
        }

        List<Integer> localAnswer = answer.getAnswer();
        List<Integer> listAnswer = quiz.getAnswer();

        if (localAnswer == null) {
            localAnswer = new ArrayList<>();
        }

        if (listAnswer == null) {
            listAnswer = new ArrayList<>();
        }

        localAnswer = new ArrayList<>(localAnswer);
        listAnswer = new ArrayList<>(listAnswer);

        Collections.sort(localAnswer);
        Collections.sort(listAnswer);

        if (localAnswer.equals(listAnswer)) {
            CompletedQuiz completedQuiz = new CompletedQuiz(
                    quiz.getId(),
                    LocalDateTime.now(),
                    userEmail
            );

            completedQuizRepository.save(completedQuiz);

            return new QuizAnswer(
                    true,
                    "Congratulations, you're right!"
            );
        }

        return new QuizAnswer(
                false,
                "Wrong answer! Please, try again."
        );
    }

    public int deleteQuiz(int id, String userEmail) {
        Quiz quiz = findQuizById(id);

        if (quiz == null) {
            return 404;
        }

        if (!userEmail.equals(quiz.getCreatorEmail())) {
            return 403;
        }

        quizRepository.delete(quiz);

        return 204;
    }

    public Page<CompletedQuiz> getCompletedQuizzes(String userEmail, int page) {
        return completedQuizRepository.findByUserEmail(
                userEmail,
                PageRequest.of(page, 10, Sort.by(Sort.Direction.DESC, "completedAt"))
        );
    }
}