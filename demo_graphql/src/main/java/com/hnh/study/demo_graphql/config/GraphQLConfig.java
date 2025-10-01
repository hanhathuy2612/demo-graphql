package com.hnh.study.demo_graphql.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.graphql.execution.RuntimeWiringConfigurer;

import static graphql.scalars.ExtendedScalars.DateTime;

@Configuration
public class GraphQLConfig {
    @Bean
    RuntimeWiringConfigurer scalars() {
        return wiring -> wiring.scalar(DateTime);
    }
}
