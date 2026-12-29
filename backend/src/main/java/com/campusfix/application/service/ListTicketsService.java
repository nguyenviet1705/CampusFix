package com.campusfix.application.service;

import com.campusfix.application.port.in.ListTickets;
import com.campusfix.application.port.out.TicketRepository;
import com.campusfix.domain.model.Ticket;
import java.util.List;

public final class ListTicketsService implements ListTickets {
    private final TicketRepository repository;

    public ListTicketsService(TicketRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Ticket> list() {
        return repository.findAll();
    }
}
