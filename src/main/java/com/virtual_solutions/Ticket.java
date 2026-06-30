package com.virtual_solutions;

import java.time.LocalDate;

public class Ticket {
    private final int id;
    private String customerName;
    private String contactInfo;
    private String category;
    private String description;
    private final LocalDate creationDate;
    private Status status;
    private Priority priority;
    private String comments;

    public Ticket(int id, String customerName, String contactInfo,
                  String category, String description) {
        this.id = id;
        this.customerName = customerName;
        this.contactInfo = contactInfo;
        this.category = category;
        this.description = description;
        this.creationDate = LocalDate.now();
        this.status = Status.OPEN;
        this.priority = Priority.MEDIUM;
        this.comments = "";
    }

    public int getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    /** One-line row used in list views (matches the column header Main prints). */
    public String summary() {
        return String.format(
                "%-5d | %-16s | %-13s | %-13s | %-8s",
                id, customerName, category, status, priority
        );
    }

    @Override
    public String toString() {
        return String.format(
                "Ticket #%d%n" +
                        "  Customer:    %s%n" +
                        "  Contact:     %s%n" +
                        "  Category:    %s%n" +
                        "  Status:      %s%n" +
                        "  Priority:    %s%n" +
                        "  Created:     %s%n" +
                        "  Description: %s%n" +
                        "  Comments:    %s",
                id, customerName, contactInfo, category, status, priority,
                creationDate, description,
                (comments == null || comments.isEmpty()) ? "(none)" : comments
        );
    }
}