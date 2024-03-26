package com.api.cnrt.maestros.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.api.cnrt.maestros.model.Localidad;
import com.api.cnrt.maestros.model.Pais;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ILocalidadRepository extends JpaRepository<Localidad, Long> {

    @Query("SELECT tc FROM Localidad tc WHERE tc.fmod > :lastDateDb")
    Page<Localidad> findFromLastSincro(@Param("lastDateDb") LocalDateTime lastDateDb, Pageable pageable);
}
