package engine.controller;

import engine.dto.Quiz;
import engine.entitiy.Answer;
import engine.entitiy.CompletedQuiz;
import engine.entitiy.QuizAnswer;
import engine.service.QuizService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    @PostMapping("/api/quizzes")
    public ResponseEntity<?> quizzes(@RequestBody Quiz quiz, Principal principal) {
        Quiz createdQuiz = quizService.createQuiz(quiz, principal.getName());

        if (createdQuiz == null) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(createdQuiz);
    }

    @GetMapping("/api/quizzes")
    public ResponseEntity<Page<Quiz>> quizzes(@RequestParam(defaultValue = "0") int page) {
        return ResponseEntity.ok(quizService.getQuizzes(page));
    }

    @GetMapping("/api/quizzes/{id}")
    public ResponseEntity<?> quiz(@PathVariable int id) {
        Quiz quiz = quizService.findQuizById(id);

        if (quiz == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(quiz);
    }

    @PostMapping("/api/quizzes/{id}/solve")
    public ResponseEntity<?> solve(@PathVariable int id,
                                   @RequestBody Answer answer,
                                   Principal principal) {
        QuizAnswer quizAnswer = quizService.findQuizAnswerById(
                id,
                answer,
                principal.getName()
        );

        if (quizAnswer == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(quizAnswer);
    }

    @DeleteMapping("/api/quizzes/{id}")
    public ResponseEntity<?> deleteQuiz(@PathVariable int id, Principal principal) {
        int result = quizService.deleteQuiz(id, principal.getName());

        if (result == 404) {
            return ResponseEntity.notFound().build();
        }

        if (result == 403) {
            return ResponseEntity.status(403).build();
        }

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/api/quizzes/completed")
    public ResponseEntity<Page<CompletedQuiz>> completedQuizzes(
            @RequestParam(defaultValue = "0") int page,
            Principal principal
    ) {
        return ResponseEntity.ok(
                quizService.getCompletedQuizzes(principal.getName(), page)
        );
    }
}