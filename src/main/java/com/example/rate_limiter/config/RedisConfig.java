package com.example.rate_limiter.config;

import org.springframework.context.annotation.Configuration;

@Configuration
@Data
@ConfigurationProperties(prefix = "redis") // bind properties starting with "redis" to this class
public class RedisProperties {

    private String host = "localhost";
    private int port = 6379;
    private int timeout = 2000;







    @Bean
    public JedisPoolConfig getJedisPoolConfig() {
        JedisPoolConfig poolConfig = new JedisPoolConfig();
        poolConfig.setMaxTotal(50);
        poolConfig.setMaxIdle(10);
        poolConfig.setMinIdle(5);
        poolConfig.setTestOnBorrow(true);
        poolConfig.setTestOnReturn(true);
        return new JedisPool(poolConfig, host, port, timeout);
    }

    

}
