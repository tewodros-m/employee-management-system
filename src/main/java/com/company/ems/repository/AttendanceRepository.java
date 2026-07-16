package com.company.ems.repository;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import com.company.ems.entity.Attendance;
import com.company.ems.enums.AttendanceStatus;

import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class AttendanceRepository implements PanacheRepositoryBase<Attendance, UUID> {

    public Optional<Attendance> findByEmployeeAndDate(UUID employeeId, LocalDate date) {
        return find(
                """
                        employee.id = ?1
                        AND date = ?2
                        """,
                employeeId, date).firstResultOptional();
    }

    public PanacheQuery<Attendance> findByEmployee(UUID employeeId) {
        return find("employee.id = ?1", employeeId);
    }

    public PanacheQuery<Attendance> findByDate(LocalDate date) {
        return find("date", date);
    }

    public long countCheckedInToday(LocalDate date) {
        return count("date", date);
    }

    public long countCheckedOutToday(LocalDate date) {
        return count("date = ?1 AND checkOut IS NOT NULL", date);
    }

    public long countStillWorking(LocalDate date) {
        return count("date = ?1 AND checkOut IS NULL", date);
    }

    public long countLate(LocalDate date) {
        return count("date = ?1 AND status = ?2", date, AttendanceStatus.LATE);
    }
}
