package org.example;

import org.example.dao.FlightDao;
import org.example.dao.TicketDao;
import org.example.dto.TicketFilter;
import org.example.entity.Flight;
import org.example.entity.FlightStatus;
import org.example.entity.Ticket;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class JbdcRunner
{
    public static void main(String[] args) throws SQLException {
//        var ticketDao = TicketDao.getInstance();
//        Ticket ticket = ticketDao.findById(5L).get();
//        //System.out.println(ticket);
//        ticket.setPassengerName("Lupkin");
        //System.out.println(ticketDao.save(ticket));

        //System.out.println(ticketDao.delete(17L));

        //System.out.println(ticketDao.findAll());

        //System.out.println(ticketDao.findById(2L).get());

        //System.out.println(ticketDao.update(ticket));
        //System.out.println(ticket);
//        var filter = TicketFilter.builder().seatNo("C1").limit(10).offset(0).build();
//        System.out.println(ticketDao.findAll(filter));
//
//        var filter2 = TicketFilter.builder().passenger_name("Иван Петров").limit(10).offset(0).build();
//        System.out.println(ticketDao.findAll(filter2));
//
        //---------------------------------------------------------------------//

//        var flightDao = FlightDao.getInstance();
//        Flight flight = flightDao.findById(5L).get();
//        System.out.println(flight);
//        System.out.println(flightDao.findAll());
//
//        Flight flight1 = flightDao.findById(4L).get();
//        System.out.println(flight1);
//        flight1.setAircraftId(4);
//        System.out.println(flightDao.update(flight1));
//        System.out.println(flight1);
//
//        Flight flight2 = new Flight(
//                16L,
//                "MN3005",
//                LocalDateTime.of(2024, 12, 25, 10, 30),
//                "MNK",                         // departureAirportCode
//                LocalDateTime.of(2024, 12, 25, 13, 0),
//                "LDN",
//                3,
//                FlightStatus.SCHEDULED
//        );
//        System.out.println(flightDao.save(flight2));

        //----------------------------------------------------------//

        var ticketDao = TicketDao.getInstance();
        System.out.println(ticketDao.findById(11L));
    }

}
