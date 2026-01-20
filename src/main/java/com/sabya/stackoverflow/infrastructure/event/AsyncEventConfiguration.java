package com.sabya.stackoverflow.infrastructure.event;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;

@Configuration
@EnableAsync
public class AsyncEventConfiguration {

    @Value("${app.events.async.core-pool-size:5}")
    private int corePoolSize;

    @Value("${app.events.async.max-pool-size:10}")
    private int maxPoolSize;

    @Value("${app.events.async.queue-capacity:100}")
    private int queueCapacity;

    @Value("${app.events.async.thread-name-prefix:event-handler-}")
    private String threadNamePrefix;

    @Bean(name = "eventTaskExecutor")
    public Executor eventTaskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(corePoolSize);
        executor.setMaxPoolSize(maxPoolSize);
        executor.setQueueCapacity(queueCapacity);
        executor.setThreadNamePrefix(threadNamePrefix);
        executor.initialize();
        return executor;
    }
}