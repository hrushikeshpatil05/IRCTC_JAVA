package org.entities;

import java.util.*;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonNaming(PropertyNamingStrategy.SnakeCaseStrategy.class)
public class User {
    private String name;
    private String pass;
    private String hashPass;
    private List<Ticket> ticketsBooked;
    private String userId;

    public User(String name, String pass, String hashPass, List<Ticket> TicketsBooked, String userId) {
        this.name = name;
        this.pass = pass;
        this.hashPass = hashPass;
        this.ticketsBooked = TicketsBooked;
        this.userId = userId;
    }

    public User() {

    }

    public String getName() {
        return this.name;
    }

    public String getPass() {
        return this.pass;
    }

    public String getHashPass() {
        return this.hashPass;
    }

    public String getUserId() {
        return this.userId;
    }

    public List<Ticket> getTicketsBooked() {
        return this.ticketsBooked;
    }

    public void printTicketsBooked() {
        for (int i = 0; i < ticketsBooked.size(); i++) {
            System.out.println(ticketsBooked.get(i).getTicketInfo());
        }
    }

    public void setName() {
        this.name = name;
    }

    public void setHashPass(String hashPass) {
        this.hashPass = hashPass;
    }

    public void setTicketsBooked(List<Ticket> ticketsBooked) {
        this.ticketsBooked = ticketsBooked;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
