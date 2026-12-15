package kz.olzhas.eureka;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class EurekaServerApplicationTest {
    @Autowired
    private TestRestTemplate rest;

    @Test
    void registryAndHealthAreAvailable() {
        assertThat(rest.getForEntity("/actuator/health", String.class).getBody()).contains("UP");
        assertThat(rest.getForEntity("/eureka/apps", String.class).getStatusCode().is2xxSuccessful()).isTrue();
    }
}
