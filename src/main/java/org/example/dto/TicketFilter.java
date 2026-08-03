package org.example.dto;

import lombok.Builder;

@Builder
public record TicketFilter (String passenger_name, String seatNo, int limit, int offset) { }
