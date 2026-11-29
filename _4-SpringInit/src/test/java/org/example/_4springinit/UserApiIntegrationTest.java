package org.example._4springinit;

import org.example._4springinit.dto.request.UserRequestDto;
import org.example._4springinit.dto.response.UserResponseDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.client.RestTestClient;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
@Import(TestcontainersConfiguration.class)
class UserApiIntegrationTest {

    @Autowired
    private RestTestClient restClient;

    @Test
    void fullCrudFlow_ShouldWork() {
        UserRequestDto createRequest = new UserRequestDto("Алиса", "lisya@gmail.com", 28);

        UserResponseDto createdUser = restClient.post()
                .uri("/api/users")
                .body(createRequest)
                .exchange()
                .expectStatus().isCreated()
                .expectBody(UserResponseDto.class)
                .returnResult()
                .getResponseBody();

        assertThat(createdUser).isNotNull();
        assertThat(createdUser.id()).isNotNull();
        assertThat(createdUser.name()).isEqualTo("Алиса");

        Long userId = createdUser.id();

        restClient.get()
                .uri("/api/users/" + userId)
                .exchange()
                .expectStatus().isOk()
                .expectBody(UserResponseDto.class)
                .value(user -> {
                    assertThat(user.name()).isEqualTo("Алиса");
                    assertThat(user.email()).isEqualTo("lisya@gmail.com");
                });

        UserRequestDto updateRequest = new UserRequestDto("Алиса", "lisya_xnew@gmail.com", 28);

        restClient.put()
                .uri("/api/users/" + userId)
                .body(updateRequest)
                .exchange()
                .expectStatus().isOk();

        restClient.get()
                .uri("/api/users/" + userId)
                .exchange()
                .expectStatus().isOk()
                .expectBody(UserResponseDto.class)
                .value(user -> {
                    assertThat(user.name()).isEqualTo("Алиса");
                    assertThat(user.age()).isEqualTo(28);
                });

        restClient.delete()
                .uri("/api/users/" + userId)
                .exchange()
                .expectStatus().isNoContent();

        restClient.get()
                .uri("/api/users/" + userId)
                .exchange()
                .expectStatus().isNotFound();
    }
}