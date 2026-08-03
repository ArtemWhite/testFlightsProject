package org.example.entity;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
public class Ticket
{
    private Long id;
    private String passportNumber;
    private String passengerName;
    private Flight flight;
    private String seatNo;
    private BigDecimal cost;
}
