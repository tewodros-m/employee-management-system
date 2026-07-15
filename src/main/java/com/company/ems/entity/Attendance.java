package com.company.ems.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.company.ems.enums.AttendanceStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "attendances", uniqueConstraints = {
        @UniqueConstraint(columnNames = {
                "employee_id", "date"
        })
})
public class Attendance extends BaseEntity {

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private LocalDateTime checkIn;

    @Column(nullable = true)
    private LocalDateTime checkOut;

    @Column(nullable = false)
    private BigDecimal workingHours;

    @Enumerated(EnumType.STRING)
    @Column
    private AttendanceStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    protected Attendance() {
        // Default constructor for JPA
    }

    public Attendance(
            Employee employee,
            LocalDate date,
            LocalDateTime checkIn) {
        this.employee = employee;
        this.date = date;
        this.checkIn = checkIn;
        this.checkOut = null;
        this.workingHours = BigDecimal.ZERO;
        this.status = AttendanceStatus.PRESENT;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalDateTime getCheckIn() {
        return checkIn;
    }

    public LocalDateTime getCheckOut() {
        return checkOut;
    }

    public BigDecimal getWorkingHours() {
        return workingHours;
    }

    public AttendanceStatus getStatus() {
        return status;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void checkOut(LocalDateTime checkOut, BigDecimal workingHours, AttendanceStatus status) {
        this.checkOut = checkOut;
        this.workingHours = workingHours;
        this.status = status;
    }

    public boolean hasCheckedOut() {
        return checkOut != null;
    }

}