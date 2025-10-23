package com.codegnan.model;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import com.codegnan.exception.InvalidDateFormatException;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.PastOrPresent;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Patient extends Person {

    @PastOrPresent(message = "Registration date cannot be in the future")
    @JsonFormat(pattern = "dd-MM-yyyy", timezone = "Asia/Kolkata")
    private Date regDate;

    @Min(value = 0, message = "Age cannot be negative")
    private int age;

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Visit> visits;

    // Constructor without ID (for creation)
    public Patient(String name, String gender, String phoneNumber, String email, int age) {
        super(name, gender, phoneNumber, email);
        this.age = age;
        this.regDate = new Date(); // Automatically set to current date
    }

    // Constructor with date string (if needed)
    public Patient(String name, String gender, String phoneNumber, String email, String strRegDate, int age)
            throws InvalidDateFormatException {
        super(name, gender, phoneNumber, email);
        setRegDate(strRegDate);
        this.age = age;
    }

    // Automatically set regDate to current date if not set
    @PrePersist
    protected void onCreate() {
        if (this.regDate == null) {
            this.regDate = new Date();
        }
    }

    public void setRegDate(String strRegDate) throws InvalidDateFormatException {
        try {
            this.regDate = new SimpleDateFormat("dd-MM-yyyy").parse(strRegDate);
        } catch (Exception e) {
            throw new InvalidDateFormatException(e);
        }
    }

    public String getRegDateFormatted() {
        if (regDate == null) return null;
        return new SimpleDateFormat("dd-MM-yyyy").format(regDate);
    }

    @Override
    public String toString() {
        String strRegDate = (regDate == null) ? "N/A" : new SimpleDateFormat("dd-MM-yyyy").format(regDate);
        return "Patient [ " + super.toString() + ", regDate=" + strRegDate + ", age=" + age + " ]";
    }
}