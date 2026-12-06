package com.spring.ai.advisors;

import com.alibaba.cloud.ai.autoconfigure.memory.Mem0ChatMemoryProperties;
import com.alibaba.cloud.ai.memory.mem0.core.Mem0MemoryStore;
import com.alibaba.cloud.ai.memory.mem0.core.Mem0ServiceClient;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.core.io.ResourceLoader;

/**
 * Mem0 懒加载配置类，替代自动配置以避免启动时连接 mem0 服务。
 * 只有在首次使用 mem0MemoryStore 时才会真正建立连接。
 */
@Lazy
@Configuration
@EnableConfigurationProperties(Mem0ChatMemoryProperties.class)
public class Mem0LazyConfiguration {

    @Bean
    public Mem0ServiceClient mem0ServiceClient(Mem0ChatMemoryProperties properties, ResourceLoader resourceLoader) {
        Mem0ServiceClient client = new Mem0ServiceClient(properties.getClient(), properties.getServer(), resourceLoader);
        client.configure(properties.getServer());
        return client;
    }

    @Bean
    public VectorStore mem0MemoryStore(Mem0ServiceClient mem0ServiceClient) {
        return Mem0MemoryStore.builder(mem0ServiceClient).build();
    }
}
