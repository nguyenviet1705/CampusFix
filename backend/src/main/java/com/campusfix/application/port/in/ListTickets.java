package com.campusfix.application.port.in;

import com.campusfix.domain.model.Ticket;
import java.util.List;

public interface ListTickets {
    List<Ticket> list();
}
