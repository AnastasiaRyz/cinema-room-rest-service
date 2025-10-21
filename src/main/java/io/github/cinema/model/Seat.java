package io.github.cinema.model;

import com.fasterxml.jackson.annotation.*;

public class Seat {
    private int row;
    private int column;
    private int price;
    @JsonIgnore
    private boolean booked;

    public Seat(int row, int column, int price, boolean booked){
        this.row = row;
        this.column = column;
        this.price = price;
        this.booked = booked;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public int getPrice() {
        return price;
    }

    public boolean isBooked() {
        return booked;
    }

    public void setBooked(boolean booked) {
        this.booked = booked;
    }
}
