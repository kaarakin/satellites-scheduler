package org.example.configuration;

import lombok.RequiredArgsConstructor;
import org.example.properties.SpaceServiceCenterProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

@RequiredArgsConstructor
@Configuration
@EnableConfigurationProperties(SpaceServiceCenterProperties.class)
public class RestClientConfig {
    private final SpaceServiceCenterProperties properties;

    @Bean
    public RestClient spaceOperationsRestClient() {
        return RestClient.builder()
                .baseUrl(properties.url())
                .build();
    }
}
