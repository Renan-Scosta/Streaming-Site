package com.renan.resenhaTV.repository;

import com.renan.resenhaTV.domain.User;
import jakarta.validation.ConstraintViolationException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.dao.DataIntegrityViolationException;
import static org.junit.jupiter.api.Assertions.assertThrows;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void shouldSaveAndRetrivieveUser() {

        User user = new User(
                "Renan",
                "renan_dev",
                "renan@email.com",
                "Senha123",
                true
        );

        User savedUser = userRepository.save(user);

        assertThat(savedUser.getId()).isNotNull();
        assertThat(savedUser.getName()).isEqualTo("Renan");
        assertThat(savedUser.getNickname()).isEqualTo("renan_dev");
        assertThat(savedUser.getIsSubscriber()).isTrue();

    }

    @Test
    void shouldThrowExceptionWhenEmailIsDuplicate() {
        User user1 = new User("Renan",
                "renan_dev", "renan@email.com",
                "Senha123",
                true);
        userRepository.saveAndFlush(user1);

        User user2 = new User("Clone",
                "clone_dev",
                "renan@email.com",
                "Senha321",
                false);
        assertThrows(DataIntegrityViolationException.class, () -> {
            userRepository.saveAndFlush(user2);

        });
    }

    @Test
    void shouldThrowExceptionWhenNameIsNull() {
        User user = new User(null,
                "renan_dev",
                "renan@email.com",
                "Senha123",
                true);

        // 2. Verifica se o banco rejeita a inserção
        assertThrows(DataIntegrityViolationException.class, () -> {userRepository.saveAndFlush(user);});
    }

    @Test
    void shouldThrowExceptionWhenPasswordIsInvalid() {
        User weakPassword = new User("Renan",
                "renan1", "r1@email.com",
                "senhaaaaa", true);

        User longPassword = new User("Renan", "renan2",
                "r2@email.com", "SenhaMuitoLongaComMaisDeVinteCaracteres",
                true);

        assertThrows(ConstraintViolationException.class, () -> userRepository.saveAndFlush(weakPassword));
        assertThrows(ConstraintViolationException.class, () -> userRepository.saveAndFlush(longPassword));
    }

    @Test
    void shouldThrowExceptionWhenNicknameIsTooLong() {
        String longNickname = "a".repeat(31);
        User user = new User("Renan", longNickname,
                "r3@email.com", "Senha123",
                true);

        assertThrows(ConstraintViolationException.class, () -> userRepository.saveAndFlush(user));
    }

    @Test
    void shouldThrowExceptionWhenEmailIsInvalid() {
        User user = new User("Renan", "renan3", "email-invalido", "Senha123", true);

        assertThrows(ConstraintViolationException.class, () -> userRepository.saveAndFlush(user));
    }

}
