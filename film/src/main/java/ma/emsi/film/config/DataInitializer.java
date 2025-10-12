package ma.emsi.film.config;

import ma.emsi.film.domain.entity.Media;
import ma.emsi.film.domain.entity.User;
import ma.emsi.film.repository.MediaRepository;
import ma.emsi.film.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private MediaRepository mediaRepository;
    
    @Override
    public void run(String... args) throws Exception {
        // Créer des utilisateurs d'exemple
        if (userRepository.count() == 0) {
            User user1 = new User();
            user1.setUsername("john_doe");
            user1.setEmail("john@example.com");
            user1.setPassword("password123");
            userRepository.save(user1);
            
            User user2 = new User();
            user2.setUsername("jane_smith");
            user2.setEmail("jane@example.com");
            user2.setPassword("password456");
            userRepository.save(user2);
        }
        
        // Créer des médias d'exemple
        if (mediaRepository.count() == 0) {
            // Films
            Media movie1 = new Media();
            movie1.setTitle("Inception");
            movie1.setType("Movie");
            movie1.setGenre("Sci-Fi");
            movie1.setDescription("A mind-bending thriller about dreams and reality");
            mediaRepository.save(movie1);
            
            Media movie2 = new Media();
            movie2.setTitle("The Shawshank Redemption");
            movie2.setType("Movie");
            movie2.setGenre("Drama");
            movie2.setDescription("A story of hope and friendship in prison");
            mediaRepository.save(movie2);
            
            Media movie3 = new Media();
            movie3.setTitle("The Dark Knight");
            movie3.setType("Movie");
            movie3.setGenre("Action");
            movie3.setDescription("Batman faces his greatest challenge yet");
            mediaRepository.save(movie3);
            
            // Livres
            Media book1 = new Media();
            book1.setTitle("1984");
            book1.setType("Book");
            book1.setGenre("Dystopian Fiction");
            book1.setDescription("A classic dystopian novel by George Orwell");
            mediaRepository.save(book1);
            
            Media book2 = new Media();
            book2.setTitle("To Kill a Mockingbird");
            book2.setType("Book");
            book2.setGenre("Literary Fiction");
            book2.setDescription("A story of racial injustice and childhood innocence");
            mediaRepository.save(book2);
            
            Media book3 = new Media();
            book3.setTitle("The Great Gatsby");
            book3.setType("Book");
            book3.setGenre("Literary Fiction");
            book3.setDescription("A tale of the American Dream in the 1920s");
            mediaRepository.save(book3);
        }
    }
}


