
package com.amigoscode.spring_project1.auth;

import com.amigoscode.spring_project1.cart.CartRepository;
import com.amigoscode.spring_project1.config.TestcontainersConfiguration;
import com.amigoscode.spring_project1.user.CustomUserDetails;
import com.amigoscode.spring_project1.user.Role;
import com.amigoscode.spring_project1.user.User;
import com.amigoscode.spring_project1.user.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.RequestPostProcessor;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.authentication;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Import(TestcontainersConfiguration.class)
class AuthenticationControllerIntegrationTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private User user;
    private CustomUserDetails userDetails;

    private static final String PASSWORD = "hashed-password";

    @BeforeEach
    void setUp() {

        cartRepository.deleteAll();
        userRepository.deleteAll();

        user = userRepository.save(
                User.builder()
                        .username("joao")
                        .email("joao@email.com")
                        .password(passwordEncoder.encode(PASSWORD))
                        .role(Role.USER)
                        .createdAt(LocalDateTime.now())
                        .build()
        );

        userDetails = new CustomUserDetails(user);
    }

    private RequestPostProcessor asCurrentUser() {
        return authentication(
                new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        userDetails.getAuthorities()
                )
        );
    }

    // REGISTER

    @Test
    void shouldRegisterAndReturnToken_whenEmailIsNew() throws Exception {

        String body = """
                {
                    "username": "maria",
                    "email": "maria@email.com",
                    "password": "hashed-password"
                }
                """;

        mockMvc.perform(post("/api/v1/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").isNotEmpty());

        assertThat(userRepository.existsByEmail("maria@email.com"))
                .isTrue();
    }

    @Test
    void shouldRejectRegister_whenEmailAlreadyExists() throws Exception {
        String requestBody = """
        {
            "username": "outro",
            "email": "joao@email.com",
            "password": "password123"
        }
        """;

        assertThatThrownBy(() ->
                mockMvc.perform(post("/api/v1/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
        )
                .hasCauseInstanceOf(RuntimeException.class)
                .hasRootCauseMessage("E-mail ja cadastrado!");
    }

    // AUTHENTICATE

    @Test
    void shouldAuthenticateAndReturnToken_whenCredentialsAreValid()
            throws Exception {

        String body = """
                {
                    "email": "joao@email.com",
                    "password": "hashed-password"
                }
                """;

        mockMvc.perform(post("/api/v1/auth/authenticate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").isNotEmpty());
    }

    @Test
    void shouldRejectAuthentication_whenPasswordIsIncorrect()
            throws Exception {

        String body = """
                {
                    "email": "joao@email.com",
                    "password": "wrong-password"
                }
                """;

        mockMvc.perform(post("/api/v1/auth/authenticate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().is4xxClientError());
    }

    @Test
    void shouldRejectAuthentication_whenUserDoesNotExist()
            throws Exception {

        String body = """
                {
                    "email": "unknown@email.com",
                    "password": "password123"
                }
                """;

        mockMvc.perform(post("/api/v1/auth/authenticate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().is4xxClientError());
    }

    // AUTHORIZATION

    @Test
    void shouldRejectRequest_whenUserIsNotAuthenticated()
            throws Exception {

        mockMvc.perform(get("/api/v1/user/test"))
                .andExpect(status().is4xxClientError());
    }

    @Test
    void shouldRejectAccess_whenUserDoesNotHaveAdminAuthority()
            throws Exception {

        mockMvc.perform(get("/api/v1/user/test")
                        .with(asCurrentUser()))
                .andExpect(status().isForbidden());
    }
}
