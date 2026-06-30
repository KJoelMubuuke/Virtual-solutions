package com.virtual_solutions;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;

public class TicketManager {
    // One data structure for the whole system: ticket ID -> Ticket.
    // LinkedHashMap keeps tickets in the order they were created when listed.
    private final LinkedHashMap<Integer, Ticket> tickets = new LinkedHashMap<>();

    private int nextId = 1;

    // ---------- CREATE ----------
    public Ticket createTicket(String customerName, String contactInfo, String category, String description) {
        Ticket ticket = new Ticket(nextId, customerName, contactInfo, category, description);
        tickets.put(nextId, ticket);
        nextId++;
        return ticket;
    }

    // ---------- READ ----------
    public Collection<Ticket> getAllTickets() {
        return tickets.values();
    }

    public Ticket getTicket(int id) {
        return tickets.get(id);
    }

    // ---------- UPDATE ----------
    // status/priority/comments may be null, meaning "leave this field unchanged".
    public boolean updateTicket(int id, String status, String priority, String comments) {
        Ticket ticket = tickets.get(id);
        if (ticket == null) {
            return false;
        }
        if (status != null) {
            ticket.setStatus(Status.valueOf(status.toUpperCase()));
        }
        if (priority != null) {
            ticket.setPriority(Priority.valueOf(priority.toUpperCase()));
        }
        if (comments != null) {
            ticket.setComments(comments);
        }
        return true;
    }

    // ---------- DELETE ----------
    public boolean deleteTicket(int id) {
        return tickets.remove(id) != null;
    }

    // ---------- SEARCH ----------
    // Simple linear scan: check every ticket and keep the ones that match.
    // field is one of: "name", "category", "status".
    public List<Ticket> search(String field, String value) {
        List<Ticket> results = new ArrayList<>();
        for (Ticket t : tickets.values()) {
            boolean matches = switch (field) {
                case "name" -> t.getCustomerName().equalsIgnoreCase(value);
                case "category" -> t.getCategory().equalsIgnoreCase(value);
                case "status" -> t.getStatus().name().equalsIgnoreCase(value);
                default -> false;
            };
            if (matches) {
                results.add(t);
            }
        }
        return results;
    }
}