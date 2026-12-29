package com.campusfix.adapter.out.persistence;

import com.campusfix.application.port.out.TicketRepository;
import com.campusfix.domain.model.Ticket;
import com.campusfix.domain.model.TicketStatus;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;

public final class SqliteTicketRepository implements TicketRepository {
    private final JdbcTemplate jdbc;

    public SqliteTicketRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<Ticket> findAll() {
        return jdbc.query("SELECT id, room_code, status FROM tickets ORDER BY id",
                (row, index) -> new Ticket(
                        row.getLong("id"),
                        row.getString("room_code"),
                        TicketStatus.valueOf(row.getString("status"))));
    }
}
