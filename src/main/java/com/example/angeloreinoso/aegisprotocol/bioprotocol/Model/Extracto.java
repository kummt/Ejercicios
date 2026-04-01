package com.example.angeloreinoso.aegisprotocol.bioprotocol.Model;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Extracto {
    private int id;
    private String nombreClave;
    private String cepaOrigen;
    private int Estabilidad;
    private boolean estado;
    private int costoMantencion;
    private LocalDate fechaCreacion;
}
