package engine.entitiy;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity
public class CompletedQuiz {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonIgnore
    private Long completedId;

    private int id;

    private LocalDateTime completedAt;

    @JsonIgnore
    private String userEmail;

    public CompletedQuiz() {
    }

    public CompletedQuiz(int id, LocalDateTime completedAt, String userEmail) {
        this.id = id;
        this.completedAt = completedAt;
        this.userEmail = userEmail;
    }

    public Long getCompletedId() {
        return completedId;
    }

    public void setCompletedId(Long completedId) {
        this.completedId = completedId;
    }

    public int getId() {
        return id;
    }

    public void setId(int quizId) {
        this.id = quizId;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }
}