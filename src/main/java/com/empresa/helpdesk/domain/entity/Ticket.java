package com.empresa.helpdesk.domain.entity;

import com.empresa.helpdesk.domain.enums.TicketPriority;
import com.empresa.helpdesk.domain.enums.TicketStatus;
import com.empresa.helpdesk.exception.BusinessValidationException;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tickets")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 1000)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private TicketStatus status = TicketStatus.OPEN;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private TicketPriority priority = TicketPriority.MEDIUM;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public void updateStatus(TicketStatus newStatus) {
        if (newStatus == null || this.status == newStatus) return;

        if (this.status == TicketStatus.CLOSED) {
            throw new BusinessValidationException("Um chamado FECHADO não pode ser reaberto ou modificado.");
        }

        this.status = newStatus;
    }

    public void updateDetails(String title, String description, TicketPriority priority) {
        if (this.status == TicketStatus.CLOSED) {
            throw new BusinessValidationException("Não é possível alterar os detalhes de um chamado FECHADO.");
        }
        if (title != null && !title.trim().isEmpty()) {
            this.title = title;
        }
        if (description != null && !description.trim().isEmpty()) {
            this.description = description;
        }
        if (priority != null) {
            this.priority = priority;
        }
    }
}
