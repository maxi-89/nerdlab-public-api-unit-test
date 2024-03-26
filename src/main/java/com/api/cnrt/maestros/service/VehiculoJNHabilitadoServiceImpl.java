package com.api.cnrt.maestros.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.api.cnrt.exceptions.RepositoryException;
import com.api.cnrt.maestros.dto.FiscalizadorDTO;
import com.api.cnrt.maestros.dto.VehiculoJNHabilitadoDTO;
import com.api.cnrt.maestros.mapper.FiscalizadorToFiscalizadorDTOMapper;
import com.api.cnrt.maestros.mapper.VehiculoJNHabilitadoToVehiculoJNHabilitadoDTOMapper;
import com.api.cnrt.maestros.model.Fiscalizador;
import com.api.cnrt.maestros.model.VehiculoJNHabilitado;
import com.api.cnrt.maestros.repository.IFiscalizadorRepository;
import com.api.cnrt.maestros.repository.IVehiculoJNHabilitadoRepository;

import static com.api.cnrt.common.MapperUtil.mapList;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculoJNHabilitadoServiceImpl implements IVehiculoJNHabilitadoService<VehiculoJNHabilitadoDTO> {

    private final IVehiculoJNHabilitadoRepository vehiculoJNHabilitadoRepository;

    private final VehiculoJNHabilitadoToVehiculoJNHabilitadoDTOMapper vehiculoJNHabilitadoToVehiculoJNHabilitadoDTOMapper;


    @Override
    public Page<VehiculoJNHabilitadoDTO> findAllBy(Boolean initial, Pageable pageable) throws RepositoryException {
        try {
            Page<VehiculoJNHabilitado> list = vehiculoJNHabilitadoRepository.findAll(pageable);
            Page<VehiculoJNHabilitadoDTO> DTOList = list.map(vehiculoJNHabilitadoToVehiculoJNHabilitadoDTOMapper::map);

            return DTOList;
        } catch (Exception ex) {
            throw new RepositoryException("Error mientras se obtienen datos de la base de datos", ex);
        }
    }

    @Override
    public Page<VehiculoJNHabilitadoDTO> findAllBy(LocalDateTime lastSyncro, Pageable pageable) throws RepositoryException {
        try {
            Page<VehiculoJNHabilitado> list = vehiculoJNHabilitadoRepository.findFromLastSincro(lastSyncro, pageable);
            Page<VehiculoJNHabilitadoDTO> DTOList = list.map(vehiculoJNHabilitadoToVehiculoJNHabilitadoDTOMapper::map);
            return DTOList;

        } catch (Exception ex) {
            throw new RepositoryException("Error mientras se obtienen datos de la base de datos", ex);
        }
    }
}
