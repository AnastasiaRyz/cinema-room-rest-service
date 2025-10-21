package io.github.cinema.service;

import io.github.cinema.exception.ErrorResponse;
import io.github.cinema.exception.SeatAlreadyPurchasedException;
import io.github.cinema.exception.SeatOutOfBoundsException;
import io.github.cinema.model.Cinema;
import io.github.cinema.model.ReturnRequest;
import io.github.cinema.model.Seat;
import io.github.cinema.model.SeatRequest;
import io.github.cinema.model.Statistics;
import io.github.cinema.model.Ticket;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CinemaService {
    private Cinema cinema;
    private Statistics statistics;
    private Map<String, Seat> ticketInfo = new HashMap<>();

    public CinemaService() {
        int rows = 9;
        int columns = 9;
        cinema = new Cinema(rows, columns, initSeats(rows, columns));
        statistics = new Statistics(0, rows * columns, 0);
    }

    public Cinema getCinema() {
        return cinema;
    }

    public Ticket updateAvailableSeats(int row, int column) {
        for (Seat bookedSeat : cinema.getSeats()) {
            if (bookedSeat.getRow() == row && bookedSeat.getColumn() == column && !bookedSeat.isBooked()) {
                bookedSeat.setBooked(true);

                statistics.setPurchased(statistics.getPurchased() + 1);
                statistics.setIncome(statistics.getIncome() + bookedSeat.getPrice());
                statistics.setAvailable(statistics.getAvailable() - 1);

                Ticket ticket = new Ticket(bookedSeat);
                ticketInfo.put(ticket.getToken(), bookedSeat);
                return ticket;
            }
        }
        return null;
    }

    public List<Seat> getAvailableSeats() {
        List<Seat> availableSeats = new ArrayList<>();
        for (Seat seat : cinema.getSeats()) {
            if (!seat.isBooked()) {
                availableSeats.add(seat);
            }
        }
        return availableSeats;
    }

    public Cinema getCinemaView() {
        return new Cinema(9, 9, getAvailableSeats());
    }

    public ResponseEntity<?> purchaseTicket(SeatRequest seatRequest) {

        int row = seatRequest.getRow();
        int col = seatRequest.getColumn();
        int rowCinema = getCinema().getColumns();
        int colCinema = getCinema().getColumns();

        if (col > rowCinema || col <= 0 || row > colCinema || row <= 0) {

            // Вариант с ErrorResponse подходит для маленьких проектов, а с SeatOutOfBoundsException более универсальный,
            // используется если ошибки повторяются, чаще на крупных проектах.
            throw new SeatOutOfBoundsException("The number of a row or a column is out of bounds!");
            //return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponse("The number of a row or a column is out of bounds!"));
        }
        Ticket ticket = updateAvailableSeats(row, col);
        if (ticket != null && ticket.getTicket().isBooked()) {
            return ResponseEntity.status(HttpStatus.OK).body(ticket);

        } else {
            throw new SeatAlreadyPurchasedException("The ticket has been already purchased!");
            //return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponse("The ticket has been already purchased!"));
        }
    }

    public ResponseEntity<?> returnTicket(ReturnRequest returnRequest) {
        String token = returnRequest.getToken();
        if (ticketInfo.containsKey(token)) {
            Seat seat = ticketInfo.remove(token);
            seat.setBooked(false);

            statistics.setPurchased(statistics.getPurchased() - 1);
            statistics.setIncome(statistics.getIncome() - seat.getPrice());
            statistics.setAvailable(statistics.getAvailable() + 1);

            return ResponseEntity.status(HttpStatus.OK).body(Map.of("ticket", seat));
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponse("Wrong token!"));
        }
    }

    public ResponseEntity<?> getStatistics(String password) {
        if (password != null) {
            return ResponseEntity.status(HttpStatus.OK).body(statistics);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ErrorResponse("The password is wrong!"));
        }
    }

    private List<Seat> initSeats(int rows, int columns) {
        List<Seat> seats = new ArrayList<>();
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= columns; j++) {
                if (i <= 4) {
                    seats.add(new Seat(i, j, 10, false));
                } else {
                    seats.add(new Seat(i, j, 8, false));
                }
            }
        }
        return seats;
    }
}
