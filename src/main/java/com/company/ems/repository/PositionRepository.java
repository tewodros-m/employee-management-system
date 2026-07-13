package com.company.ems.repository;

import java.util.Optional;
import java.util.UUID;

import com.company.ems.entity.Position;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PositionRepository implements PanacheRepositoryBase<Position, UUID> {
    public Optional<Position> findByTitle(String title) {
        return find("title", title)
                .firstResultOptional();
    }
}
