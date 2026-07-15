package com.example.changemanager.config;import org.springframework.boot.context.properties.EnableConfigurationProperties;import org.springframework.context.annotation.Configuration;
@Configuration @EnableConfigurationProperties(GitLabWebhookProperties.class) public class AppConfig{}
