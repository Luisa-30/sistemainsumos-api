package com.nutrive.sistemainsumos.repository;

import com.nutrive.sistemainsumos.model.solicitudModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface solicitudRepository extends JpaRepository<solicitudModel, Long> {
    
}
