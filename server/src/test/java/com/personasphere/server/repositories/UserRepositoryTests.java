package com.personasphere.server.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import com.personasphere.server.models.Community;
import com.personasphere.server.models.Post;
import com.personasphere.server.models.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.annotation.DirtiesContext;

import java.time.LocalDateTime;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class UserRepositoryTests {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CommunityRepository communityRepository;

    @Autowired
    private PostRepository postRepository;

    private User createAndSaveTestUser() {
        User user = new User();
        user.setUsername("testuser" + LocalDateTime.now()); // Ensure unique username for each test
        user.setEmail("test" + LocalDateTime.now() + "@example.com"); // Ensure unique email
        user.setPasswordHash("hashedpassword");
        user.setCreatedAt(LocalDateTime.now());
        return userRepository.save(user);
    }

    @Test
    public void testSaveAndFindUser() {
        // Arrange & Act
        User savedUser = createAndSaveTestUser();

        // Assert
        assertThat(savedUser).isNotNull();
        assertThat(savedUser.getId()).isGreaterThan(0);
    }

    @Test
    public void testSaveAndFindCommunity() {
        // Arrange
        User savedCreator = createAndSaveTestUser();

        Community newCommunity = new Community();
        newCommunity.setName("Test Community");
        newCommunity.setDescription("A community for testing.");
        newCommunity.setCreator(savedCreator);
        newCommunity.setCreatedAt(LocalDateTime.now());

        // Act
        Community savedCommunity = communityRepository.save(newCommunity);

        // Assert
        assertThat(savedCommunity).isNotNull();
        assertThat(savedCommunity.getId()).isGreaterThan(0);
        assertThat(savedCommunity.getCreator().getId()).isEqualTo(savedCreator.getId());
    }

    @Test
    public void testSaveAndFindPost() {
        // Arrange
        User savedAuthor = createAndSaveTestUser();

        Community savedCommunity = new Community();
        savedCommunity.setName("Another Test Community");
        savedCommunity.setDescription("Another one.");
        savedCommunity.setCreator(savedAuthor);
        savedCommunity.setCreatedAt(LocalDateTime.now());
        communityRepository.save(savedCommunity);

        Post newPost = new Post();
        newPost.setTitle("My First Post");
        newPost.setContent("This is the content.");
        newPost.setAuthor(savedAuthor);
        newPost.setCommunity(savedCommunity);
        newPost.setAnonymous(false);
        newPost.setCreatedAt(LocalDateTime.now());

        // Act
        Post savedPost = postRepository.save(newPost);

        // Assert
        assertThat(savedPost).isNotNull();
        assertThat(savedPost.getId()).isGreaterThan(0);
        assertThat(savedPost.getAuthor().getUsername()).isEqualTo(savedAuthor.getUsername());
        assertThat(savedPost.getCommunity().getName()).isEqualTo(savedCommunity.getName());
    }
}