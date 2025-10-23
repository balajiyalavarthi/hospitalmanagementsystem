package com.codegnan.model;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.codegnan.exception.InvalidDateFormatException;
import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Visit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "p_id", nullable = false)
    @NotNull(message = "Patient is required")
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "d_id", nullable = false)
    @NotNull(message = "Doctor is required")
    private Doctor doctor;

    @PastOrPresent(message = "Visit date cannot be in the future")
    @JsonFormat(pattern = "dd-MM-yyyy", timezone = "Asia/Kolkata")
    private Date date;

    @NotBlank(message = "Disease cannot be empty")
    private String disease;

    @Min(value = 0, message = "Weight cannot be negative")
    private double weight;

    @Min(value = 0, message = "Temperature cannot be negative")
    private double temperature;

    @Min(value = 0, message = "BP cannot be negative")
    private double bp;

    @NotBlank(message = "Mode of payment is mandatory")
    private String modeOfPayment;

    // Automatically set date to current date if not provided
    @PrePersist
    protected void onCreate() {
        if (this.date == null) {
            this.date = new Date();
        }
    }

    // Constructor without ID and date (for creation - date will be auto-set)
    public Visit(String disease, double weight, double temperature, double bp, String modeOfPayment) {
        this.disease = disease;
        this.weight = weight;
        this.temperature = temperature;
        this.bp = bp;
        this.modeOfPayment = modeOfPayment;
        this.date = new Date(); // Auto-set to current date
    }

    // Constructor with ID (for updates)
    public Visit(Integer id, String strDate, String disease, double weight, double temperature, double bp,
                 String modeOfPayment) throws InvalidDateFormatException {
        this.id = id;
        this.date = parseDate(strDate);
        this.disease = disease;
        this.weight = weight;
        this.temperature = temperature;
        this.bp = bp;
        this.modeOfPayment = modeOfPayment;
    }

    // Constructor without ID with date string
    public Visit(String strDate, String disease, double weight, double temperature, double bp,
                 String modeOfPayment) throws InvalidDateFormatException {
        this.date = parseDate(strDate);
        this.disease = disease;
        this.weight = weight;
        this.temperature = temperature;
        this.bp = bp;
        this.modeOfPayment = modeOfPayment;
    }

    private Date parseDate(String strDate) throws InvalidDateFormatException {
        try {
            return new SimpleDateFormat("dd-MM-yyyy").parse(strDate);
        } catch (Exception e) {
            throw new InvalidDateFormatException(e);
        }
    }

    public void setDate(String strDate) throws InvalidDateFormatException {
        this.date = parseDate(strDate);
    }

    public String getDateFormatted() {
        if (date == null) return null;
        return new SimpleDateFormat("dd-MM-yyyy").format(date);
    }

    @Override
    public String toString() {
        String strDate = (date == null) ? "N/A" : new SimpleDateFormat("dd-MM-yyyy").format(date);
        return "Visit [id=" + id + ", date=" + strDate + ", disease=" + disease + ", weight=" + weight
                + ", temperature=" + temperature + ", bp=" + bp + ", modeOfPayment=" + modeOfPayment + "]";
    }
}