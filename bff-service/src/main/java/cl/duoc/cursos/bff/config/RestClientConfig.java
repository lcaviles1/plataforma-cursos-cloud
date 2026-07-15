package cl.duoc.cursos.bff.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Bean
    RestClient cursosRestClient(
        @Value("${services.cursos.url}")
        String cursosServiceUrl
    ) {
        return RestClient.builder()
            .baseUrl(cursosServiceUrl)
            .build();
    }
}
