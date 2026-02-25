package com.empresa.helpdesk.config;

import com.empresa.helpdesk.domain.entity.Ticket;
import com.empresa.helpdesk.domain.enums.TicketPriority;
import com.empresa.helpdesk.domain.enums.TicketStatus;
import com.empresa.helpdesk.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final TicketRepository ticketRepository;

    @Bean
    public CommandLineRunner initData() {
        return args -> {
            if (ticketRepository.count() == 0) {
                Ticket t1 = Ticket.builder()
                        .title("Login failure")
                        .description("User cannot login to the system.")
                        .priority(TicketPriority.HIGH)
                        .status(TicketStatus.OPEN)
                        .build();

                Ticket t2 = Ticket.builder()
                        .title("Printer setup")
                        .description("Need help setting up the new printer.")
                        .priority(TicketPriority.LOW)
                        .status(TicketStatus.OPEN)
                        .build();

                Ticket t3 = Ticket.builder()
                        .title("Slow internet")
                        .description("Internet connection is very slow in the meeting room.")
                        .priority(TicketPriority.MEDIUM)
                        .status(TicketStatus.IN_PROGRESS)
                        .build();

                ticketRepository.saveAll(Arrays.asList(t1, t2, t3));
                System.out.println("Mock data initialized.");
            }
        };
    }
}
