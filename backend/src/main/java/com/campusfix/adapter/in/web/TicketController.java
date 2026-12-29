package com.campusfix.adapter.in.web;

import com.campusfix.application.port.in.ListTickets;
import com.campusfix.domain.model.Ticket;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/tickets")
public class TicketController {
    private final ListTickets listTickets;

    public TicketController(ListTickets listTickets) {
        this.listTickets = listTickets;
    }

    @GetMapping
    public List<TicketResponse> list() {
        return listTickets.list().stream().map(TicketResponse::from).toList();
    }

    public record TicketResponse(long id, String roomCode, String status) {
        static TicketResponse from(Ticket ticket) {
            return new TicketResponse(ticket.id(), ticket.roomCode(), ticket.status().name());
        }
    }
}
