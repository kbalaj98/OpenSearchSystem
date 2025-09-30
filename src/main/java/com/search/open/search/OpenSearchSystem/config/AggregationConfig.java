package com.search.open.search.OpenSearchSystem.config;

import com.adventnet.zoho.search.aggregation.TestDataGeneratorFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AggregationConfig
{
    @Bean
    public TestDataGeneratorFactory getTestDataGeneratorFactory()
    {
        return new TestDataGeneratorFactory();
    }
}
