package engine.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;


@Entity
public class Account {
    @Id
    @NotBlank
    @Pattern(regexp = "^.+@.+\\..+$")
    private String email;

    @NotBlank
    @Size(min = 5)
    private String password;


    public Account(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public Account() {

    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
