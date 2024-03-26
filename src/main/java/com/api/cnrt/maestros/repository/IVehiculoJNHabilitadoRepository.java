package com.api.cnrt.maestros.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.api.cnrt.maestros.model.Fiscalizador;
import com.api.cnrt.maestros.model.VehiculoJNHabilitado;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface IVehiculoJNHabilitadoRepository extends JpaRepository<VehiculoJNHabilitado, Long> {

    @Query("SELECT tc FROM VehiculoJNHabilitado tc WHERE tc.fmod > :lastDateDb")
    Page<VehiculoJNHabilitado> findFromLastSincro(@Param("lastDateDb") LocalDateTime lastDateDb, Pageable pageable);
}
