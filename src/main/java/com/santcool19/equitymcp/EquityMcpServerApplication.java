package com.santcool19.equitymcp;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;

@SpringBootApplication
public class EquityMcpServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(EquityMcpServerApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(EquityRepository equityRepository, MessageRepository messageRepository) {
        return args -> {
            // sample equities
            equityRepository.save(new Equity("AAPL", "Apple Inc.", new BigDecimal("175.20")));
            equityRepository.save(new Equity("MSFT", "Microsoft Corp.", new BigDecimal("420.30")));
            equityRepository.save(new Equity("GOOGL", "Alphabet Inc.", new BigDecimal("130.50")));

            // sample message queue empty initially - left for runtime
            messageRepository.save(new Message("system", "all", "Equity MCP started"));
        };
    }
}

