package com.campusfix.infrastructure.config;

import com.campusfix.adapter.out.persistence.SqliteTicketRepository;
import com.campusfix.application.port.in.ListTickets;
import com.campusfix.application.port.out.TicketRepository;
import com.campusfix.application.service.ListTicketsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration(proxyBeanMethods = false)
public class TicketConfiguration {
    @Bean
    TicketRepository ticketRepository(JdbcTemplate jdbc) {
        return new SqliteTicketRepository(jdbc);
    }

    @Bean
    ListTickets listTickets(TicketRepository repository) {
        return new ListTicketsService(repository);
    }
}
