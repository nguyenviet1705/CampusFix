package com.campusfix.domain.model;

public record Ticket(long id, String roomCode, TicketStatus status) {
}
