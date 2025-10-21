package io.github.cinema.model;

import static java.util.UUID.randomUUID;

public class Ticket {
    private final String token;
    private Seat ticket;


    public Ticket(Seat bookedSeat){
        token = tokenGenerate();
        ticket = bookedSeat;
    }

    public Seat getTicket() {
        return ticket;
    }

    public String getToken() {
        return token;
    }

    public String tokenGenerate(){
        return String.valueOf(randomUUID());
    }
}
