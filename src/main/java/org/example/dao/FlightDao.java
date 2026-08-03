package org.example.dao;

import org.example.entity.Flight;
import org.example.entity.FlightStatus;
import org.example.exception.DaoException;
import org.example.utils.ConnectionManager;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FlightDao implements Dao<Long, Flight>
{
    private final static FlightDao INSTANCE = new FlightDao();
    private final static String DELETE_SLQ = """
            DELETE FROM flight
            WHERE id = ?
            """;

    private final static String SAVE_SQL = """
            INSERT INTO flight (flight_no, departure_date, departure_airport_code, arrival_date, arrival_airport_code, aircraft_id, status)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;

    private final static String FIND_BY_ID_SQL = """
            SELECT id, flight_no, departure_date, departure_airport_code, arrival_date, arrival_airport_code, aircraft_id, status FROM flight
            WHERE id = ?
            """;

    private final static String UPDATE_SLQ = """
            UPDATE flight
            SET flight_no = ?, 
            departure_date = ?, 
            departure_airport_code = ?, 
            arrival_date = ?, 
            arrival_airport_code = ?, 
            aircraft_id = ?, 
            status = ?
            WHERE id = ?
            """;

    private final static String FIND_ALL_SQL = """
            SELECT id, flight_no, departure_date, departure_airport_code, arrival_date, arrival_airport_code, aircraft_id, status FROM flight
            """;

    @Override
    public boolean update(Flight flight) {
        try (var connection = ConnectionManager.get();
             var statement = connection.prepareStatement(UPDATE_SLQ))
        {
            statement.setString(1, flight.getFlightNo());
            statement.setObject(2, flight.getDepartureDate());
            statement.setString(3,flight.getDepartureAirportCode());
            statement.setObject(4, flight.getArrivalDate());
            statement.setString(5, flight.getArrivalAirportCode());
            statement.setInt(6, flight.getAircraftId());
            statement.setString(7, flight.getStatus().name().toLowerCase());
            statement.setLong(8, flight.getId());

            return statement.executeUpdate() > 0;
        }
        catch (SQLException e)
        {
            throw new DaoException(e);
        }
    }

    @Override
    public List<Flight> findAll() {
        try (var connection = ConnectionManager.get();
             var statement = connection.prepareStatement(FIND_ALL_SQL))
        {
            var result = statement.executeQuery();
            List<Flight> flights = new ArrayList<>();
            while (result.next())
            {
                flights.add(getFlight(result));
            }

            return flights;
        }
        catch (SQLException e)
        {
            throw new DaoException(e);
        }
    }

    public Optional<Flight> findById(Long id, Connection connection) {
        try (var statement = connection.prepareStatement(FIND_BY_ID_SQL))
        {
            statement.setLong(1, id);
            var result = statement.executeQuery();

            if (result.next())
                return Optional.of(getFlight(result));

            return Optional.empty();
        }
        catch (SQLException e)
        {
            throw new DaoException(e);
        }
    }

    @Override
    public Optional<Flight> findById(Long id) {
        try (Connection connection = ConnectionManager.get();
                var statement = connection.prepareStatement(FIND_BY_ID_SQL))
        {
            statement.setLong(1, id);
            var result = statement.executeQuery();

            if (result.next())
                return Optional.of(getFlight(result));

            return Optional.empty();
        }
        catch (SQLException e)
        {
            throw new DaoException(e);
        }
    }

    private static Flight getFlight(ResultSet result) throws SQLException {
        String statusStr = result.getString("status");
        FlightStatus status = FlightStatus.valueOf(statusStr.toUpperCase());

        return new Flight(result.getLong("id"),
                result.getString("flight_no"),
                result.getObject("departure_date", LocalDateTime.class),
                result.getString("departure_airport_code"),
                result.getObject("arrival_date", LocalDateTime.class),
                result.getString("arrival_airport_code"),
                result.getInt("aircraft_id"),
                status);
    }

    @Override
    public Flight save(Flight flight) {
        try(var connection = ConnectionManager.get();
            var statement = connection.prepareStatement(SAVE_SQL, Statement.RETURN_GENERATED_KEYS))
        {
            statement.setString(1, flight.getFlightNo());
            statement.setObject(2, flight.getDepartureDate());
            statement.setString(3,flight.getDepartureAirportCode());
            statement.setObject(4, flight.getArrivalDate());
            statement.setString(5, flight.getArrivalAirportCode());
            statement.setInt(6, flight.getAircraftId());
            statement.setString(7, flight.getStatus().name().toLowerCase());

            statement.executeUpdate();
            var keys = statement.getGeneratedKeys();
            if (keys.next())
                flight.setId(keys.getLong("id"));

            return flight;
        }
        catch (SQLException e)
        {
            throw new DaoException(e);
        }
    }

    @Override
    public boolean delete(Long id) {
        try (var connection = ConnectionManager.get();
             var statement = connection.prepareStatement(DELETE_SLQ))
        {
            statement.setLong(1, id);

            return statement.executeUpdate() > 0;
        }
        catch (SQLException e)
        {
            throw new DaoException(e);
        }
    }

    public static FlightDao getInstance()
    {
        return INSTANCE;
    }

    private FlightDao() {
    }
}
