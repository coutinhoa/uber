package com.example.uber.elastic;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.RequiredArgsConstructor;
import org.apache.hc.client5.http.auth.AuthScope;
import org.apache.hc.client5.http.auth.UsernamePasswordCredentials;
import org.apache.hc.client5.http.impl.auth.BasicCredentialsProvider;
import org.apache.hc.client5.http.impl.nio.PoolingAsyncClientConnectionManagerBuilder;
import org.apache.hc.core5.http.HttpHost;
import org.opensearch.client.json.jackson.JacksonJsonpMapper;
import org.opensearch.client.opensearch.OpenSearchClient;
import org.opensearch.client.transport.OpenSearchTransport;
import org.opensearch.client.transport.httpclient5.ApacheHttpClient5TransportBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
@RequiredArgsConstructor
public class OpenSearchConfig {

    private final OpenSearchProperties properties;

    @Bean
    public OpenSearchClient openSearchClient() {
        HttpHost host = new HttpHost(
                properties.getScheme(),
                properties.getHost(),
                properties.getPort()
        );

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());

        OpenSearchTransport transport = ApacheHttpClient5TransportBuilder
                .builder(host)
                .setMapper(new JacksonJsonpMapper(objectMapper))
                .build();

        return new OpenSearchClient(transport);
    }
}


/*
@Configuration
@RequiredArgsConstructor
public class OpenSearchConfig {

    private final OpenSearchProperties properties;

    @Bean
    public OpenSearchClient openSearchClient() {
        HttpHost host = new HttpHost(
                properties.getScheme(),
                properties.getHost(),
                properties.getPort()
        );

        BasicCredentialsProvider credentialsProvider = new BasicCredentialsProvider();
        credentialsProvider.setCredentials(
                new AuthScope(host),
                new UsernamePasswordCredentials(
                        properties.getUsername(),
                        properties.getPassword().toCharArray()
                )
        );

        ApacheHttpClient5TransportBuilder builder =
                ApacheHttpClient5TransportBuilder.builder(host);

        builder.setHttpClientConfigCallback(httpClientBuilder ->
                httpClientBuilder
                        .setDefaultCredentialsProvider(credentialsProvider)
                        .setConnectionManager(
                                PoolingAsyncClientConnectionManagerBuilder.create().build()
                        )
        );

        OpenSearchTransport transport =
                builder.build();

        return new OpenSearchClient(transport);
    }
}
*/