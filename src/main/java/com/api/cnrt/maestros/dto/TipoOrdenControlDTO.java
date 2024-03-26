package com.api.cnrt.maestros.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TipoOrdenControlDTO {

    private Long id;
    private String descripcion;
    private String abrev;
    private Long tipoTransporteId;
}
