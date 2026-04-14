package com.insurepro_backend.iam;



import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.insurepro_backend.iam.dto.UserDTO;
import com.insurepro_backend.iam.entity.User;
import com.insurepro_backend.iam.repository.UserRepository;
import com.insurepro_backend.iam.service.UserService;

class UserServiceTest {

    @Mock
    UserRepository repo;

    @Mock
    PasswordEncoder encoder;

    @InjectMocks
    UserService service;

    @Test
    void testRegisterUser() {
        MockitoAnnotations.openMocks(this);

        UserDTO dto = new UserDTO();
        dto.setName("Test");
        dto.setEmail("test@mail.com");
        dto.setPassword("123");
        dto.setRole("ADMIN");

        when(encoder.encode("123")).thenReturn("ENC");
        when(repo.save(any(User.class))).thenAnswer(i -> i.getArguments()[0]);

        User saved = service.register(dto);
        assertEquals("Test", saved.getName());
    }
}