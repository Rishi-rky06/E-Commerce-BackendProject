package com.example.Minor_Project.config;

import com.example.Minor_Project.dto.ProductDTO;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import java.util.List;
@Configuration
public class RedisConfig {
    @Bean
    public RedisTemplate<String, List<ProductDTO>> redisTemplate(RedisConnectionFactory redisConnectionFactory){
        RedisTemplate<String, List<ProductDTO>> template = new RedisTemplate<>();
        template.setConnectionFactory(redisConnectionFactory);
        template.setKeySerializer(new StringRedisSerializer());
        return template;
    }
}
