package com.search.open.search.OpenSearchSystem.config;

import org.apache.http.HttpHost;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.apache.http.impl.nio.client.HttpAsyncClientBuilder;
import org.opensearch.client.RestClient;
import org.opensearch.client.RestHighLevelClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenSearchConfig
{
    @Bean
    public RestHighLevelClient opensearchConfig()
    {
        final BasicCredentialsProvider credentialsProvider = new BasicCredentialsProvider();

        credentialsProvider.setCredentials(AuthScope.ANY, new UsernamePasswordCredentials("admin","MySecurePass123"));

        RestHighLevelClient client = new RestHighLevelClient(RestClient.builder(new HttpHost("localhost",9200,"http"))
                .setHttpClientConfigCallback((HttpAsyncClientBuilder builder)->
                        builder.setDefaultCredentialsProvider(credentialsProvider)
                                .setSSLHostnameVerifier((hostname,session)->true)));

        return client;
    }
}
