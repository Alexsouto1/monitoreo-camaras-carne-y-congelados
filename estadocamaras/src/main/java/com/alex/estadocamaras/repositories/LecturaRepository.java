package com.alex.estadocamaras.repositories;

import com.alex.estadocamaras.models.Lectura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LecturaRepository extends JpaRepository<Lectura, Long> {
}