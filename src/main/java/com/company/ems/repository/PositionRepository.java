package com.company.ems.repository;

import java.util.Optional;
import java.util.UUID;

import com.company.ems.entity.Position;
import com.company.ems.exception.ResourceNotFoundException;

import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PositionRepository implements PanacheRepositoryBase<Position, UUID> {
    public Optional<Position> findByTitle(String title) {
        return find("title", title)
                .firstResultOptional();
    }

    public PanacheQuery<Position> search(String search) {
        if (search == null || search.isBlank()) {
            return findAll();
        }

        return find("LOWER(title) LIKE ?1", "%" + search.trim() + "%");
    }

    public Position getPosition(UUID id) {
        return findByIdOptional(id).orElseThrow(() -> new ResourceNotFoundException("Position not found"));
    }
}
