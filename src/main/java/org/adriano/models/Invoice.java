package org.adriano.models;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Invoice implements Serializable {
    private int id;
    private int bookingId;
    private double subtotal;
    private double vat;
    private double total;
    private LocalDateTime issueDate;

    public static final double VAT_RATE = 0.20;

    public Invoice() {
    }

    public Invoice(int id, int bookingId, double subtotal) {
        this.id = id;
        this.bookingId = bookingId;
        this.subtotal = subtotal;
        this.vat = subtotal * VAT_RATE;
        this.total = subtotal + this.vat;
        this.issueDate = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
        this.vat = subtotal * VAT_RATE;
        this.total = subtotal + this.vat;
    }

    public double getVat() {
        return vat;
    }

    public void setVat(double vat) {
        this.vat = vat;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public LocalDateTime getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDateTime issueDate) {
        this.issueDate = issueDate;
    }

    @Override
    public String toString() {
        return "Invoice{" +
                "id=" + id +
                ", bookingId=" + bookingId +
                ", subtotal=" + subtotal +
                ", vat=" + vat +
                ", total=" + total +
                ", issueDate=" + issueDate +
                '}';
    }
}
