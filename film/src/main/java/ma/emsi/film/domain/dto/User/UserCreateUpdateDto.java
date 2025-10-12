package ma.emsi.film.domain.dto.User;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.io.Serializable;

public class UserCreateUpdateDto implements Serializable {

    @Email(message = "Format d'email invalide")
    @NotBlank(message = "L'email est obligatoire")
    private String email;

    @Size(min = 6, max = 20)
    @NotBlank
    private String password;

    @Size(max = 50)
    @NotBlank
    private String username;

    public UserCreateUpdateDto() {}

    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getUsername() { return username; }

    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
    public void setUsername(String username) { this.username=username;}
}
