package com.locamateriel.localmateriel.repository;

import com.locamateriel.localmateriel.model.Equipment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EquipmentRepository extends JpaRepository<Equipment, Long> {
    List<Equipment> findByCategorie(String categorie);
    List<Equipment> findByDisponible(Boolean disponible);
}