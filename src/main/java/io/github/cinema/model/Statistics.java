package io.github.cinema.model;

public class Statistics {
    private int income;
    private int available;
    private int purchased;

    public Statistics(int income, int available, int purchased){
        this.income = income;
        this.available = available;
        this.purchased = purchased;
    }

    public int getIncome() {
        return income;
    }

    public int getAvailable() {
        return available;
    }

    public int getPurchased() {
        return purchased;
    }

    public void setIncome(int income) {
        this.income = income;
    }

    public void setAvailable(int available) {
        this.available = available;
    }

    public void setPurchased(int purchased) {
        this.purchased = purchased;
    }
}
