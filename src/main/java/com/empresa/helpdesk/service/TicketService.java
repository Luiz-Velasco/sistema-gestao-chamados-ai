package com.empresa.helpdesk.service;

import com.empresa.helpdesk.domain.dto.TicketDTO;
import com.empresa.helpdesk.domain.entity.Ticket;
import com.empresa.helpdesk.domain.enums.TicketPriority;
import com.empresa.helpdesk.domain.enums.TicketStatus;
import com.empresa.helpdesk.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;

    public TicketDTO createTicket(TicketDTO dto) {
        Ticket ticket = Ticket.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .priority(dto.getPriority() != null ? dto.getPriority() : TicketPriority.MEDIUM)
                .status(TicketStatus.OPEN)
                .build();

        ticket = ticketRepository.save(ticket);
        return mapToDTO(ticket);
    }

    public List<TicketDTO> getAllTickets() {
        return ticketRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public TicketDTO getTicketById(UUID id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found with ID: " + id));
        return mapToDTO(ticket);
    }

    public TicketDTO updateTicket(UUID id, TicketDTO dto) {
        Ticket existingTicket = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found with ID: " + id));

        existingTicket.updateDetails(dto.getTitle(), dto.getDescription(), dto.getPriority());
        
        if (dto.getStatus() != null) {
            existingTicket.updateStatus(dto.getStatus());
        }

        existingTicket = ticketRepository.save(existingTicket);
        return mapToDTO(existingTicket);
    }

    private TicketDTO mapToDTO(Ticket ticket) {
        return TicketDTO.builder()
                .id(ticket.getId())
                .title(ticket.getTitle())
                .description(ticket.getDescription())
                .status(ticket.getStatus())
                .priority(ticket.getPriority())
                .createdAt(ticket.getCreatedAt())
                .updatedAt(ticket.getUpdatedAt())
                .build();
    }
}
