package io.github.cinema.controller;

import io.github.cinema.model.*;
import io.github.cinema.service.CinemaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CinemaController {
    private final CinemaService cinemaService;

    public CinemaController(CinemaService cinemaService) {
        this.cinemaService = cinemaService;
    }

    @GetMapping("/seats")
    public Cinema getCinemaInformation() {
        return cinemaService.getCinemaView();
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStatistics(@RequestParam(name = "password", required = false) String password){
        return cinemaService.getStatistics(password);
    }

    @PostMapping("/purchase")
    public ResponseEntity<?> purchaseTicket(@RequestBody SeatRequest seatRequest) {
        return cinemaService.purchaseTicket(seatRequest);
    }

    @PostMapping("/return")
    public ResponseEntity<?> returnTicket(@RequestBody ReturnRequest returnRequest){
        return cinemaService.returnTicket(returnRequest);
    }
}
