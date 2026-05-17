package com.example.uber.elastic;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "opensearch")
public class OpenSearchProperties {
    private String host;
    private int port;
    private String scheme;
    private String username;
    private String password;
}
