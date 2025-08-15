package org.springaimcpserversse;

import org.springaimcpserversse.service.AccountService;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServerApplication.class, args);
    }

    @Bean
    public ToolCallbackProvider stockTools(AccountService stockService) {
        return MethodToolCallbackProvider.builder().toolObjects(stockService).build();
    }

}
