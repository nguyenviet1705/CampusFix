package com.campusfix.application.port.out;

import com.campusfix.domain.model.Ticket;
import java.util.List;

public interface TicketRepository {
    List<Ticket> findAll();
}
