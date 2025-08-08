
package com.hana7.hanaro.jpa.repository;

import com.hana7.hanaro.jpa.entity.User;
import com.hana7.hanaro.jpa.entity.UserRole;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.SecurityProperties;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.annotation.Commit;

import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class UserRepositoryTest extends RepositoryTest {

    @Autowired
    private UserRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    @Commit
    void addUserTest() {
        int limit = 5;
        List<User> users = Stream.iterate(1, n -> n + 1).limit(limit)
                .map(n -> {
                    User u = User.builder()
                            .email(n + "@email.com")
                            .nickname("nick" + n)
                            .password(passwordEncoder.encode("pwd" + n))
                            .build()
                            .addRole(UserRole.ROLE_USER);
                    if (n < 3) {
                        u.addRole(UserRole.ROLE_ADMIN);
                    }
                    return u;
                }).toList();

        repository.saveAll(users);

        assertEquals(limit, repository.count()); // 기존 DB 상태에 따라 다르면 별도 검증 방식 권장
    }

    @Test
    void readUserTest() {
        String email = "1@gmail.com";
        User user = repository.getWithRoles(email);
        assertEquals(email, user.getEmail());
        assertEquals(List.of(UserRole.ROLE_ADMIN, UserRole.ROLE_USER), user.getRoles());
    }

    @Test
    void updateUserTest() {
        Optional<User> optionalUser = repository.findById(5L);

        User user = optionalUser.get();
        user.setNickname("updated_user");
        repository.save(user);

        Optional<User> updatedUser = repository.findById(5L);
        assertEquals("updated_user", updatedUser.get().getNickname());
    }

    @Test
    void deleteUserTest() {
        Optional<User> optionalUser = repository.findById(4L);
        Assertions.assertTrue(optionalUser.isPresent());

        repository.delete(optionalUser.get());

        Optional<User> deleted = repository.findById(4L);
        Assertions.assertFalse(deleted.isPresent(), "삭제 후에는 조회되면 안 됩니다.");
    }

    @Test
    void passwordEncodingTest() {
        String pwd = "hanaro1234";
        System.out.println("passwordEncoder.encode(pwd) = " + passwordEncoder.encode(pwd));
    }
}
