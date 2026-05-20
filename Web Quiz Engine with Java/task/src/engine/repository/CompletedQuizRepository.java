package engine.repository;

import engine.entitiy.CompletedQuiz;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompletedQuizRepository extends JpaRepository<CompletedQuiz, Long> {

    Page<CompletedQuiz> findByUserEmail(String userEmail, Pageable pageable);
}
