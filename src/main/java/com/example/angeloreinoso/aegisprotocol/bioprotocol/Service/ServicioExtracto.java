package com.example.angeloreinoso.aegisprotocol.bioprotocol.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.angeloreinoso.aegisprotocol.bioprotocol.Model.Extracto;
import com.example.angeloreinoso.aegisprotocol.bioprotocol.Repository.ExtractoRepositorio;

import jakarta.annotation.PostConstruct;


@Service
public class ServicioExtracto {
    @Autowired
    private ExtractoRepositorio repositorio;

    private int nextId = 1; 

    public List<Extracto> listaExtractos() {
        return repositorio.listarExtractos();
    } 

    @PostConstruct
    public void datosInciales(){
        this.guardarExtractos(new Extracto(nextId++, "proyecto P-002", "Bacteriana", 3, true, 5000, java.time.LocalDate.now()));
        this.guardarExtractos(new Extracto(nextId++, "proyecto P-003", "Viral", 5, true, 7000, java.time.LocalDate.now()));
        this.guardarExtractos(new Extracto(nextId++, "proyecto P-004", "Viral", 2, false, 3000, java.time.LocalDate.now()));
    }

    public List<Extracto> guardarExtractos(Extracto ext){
        validarMismaCepa(ext.getCepaOrigen());
        ext.setId(nextId++);
        return repositorio.agregarExtracto(ext);
    } 

    public Extracto mostrarExtracto(int id){
        return repositorio.obtenerExtractoPorId(id);
    }

    public Extracto actualizarExtracto(Extracto ext){
        return repositorio.actualizarExtracto(ext);
    }

    public boolean eliminarExtracto(int id){
        return repositorio.eliminarExtractos(id);
    }                                                           

    public List<Extracto> nivelDeEstabilidad(int estabilidad){
        return repositorio.nivelDeEstabilidad(estabilidad);
    }

    public String alertaInestabilidad (int estabilidad){
        List<Extracto> resultado = repositorio.nivelDeEstabilidad(estabilidad);
    String reporte = "reporte de estabilidad:\n";
        for (Extracto ext : resultado){
            reporte += "- " + ext.getNombreClave() + " (nivel: " + ext.getEstabilidad() + ")\n";
            
        }
        return reporte;
    }

    public List<Extracto> listaCepasDelMismoOrigen(String cepaOrigen){
        validarMismaCepa(cepaOrigen);
        return repositorio.obtenerExtractoPorCepaOrigen(cepaOrigen);
    }

    
    public void validarMismaCepa(String CepaOrigen) {
        if (!(CepaOrigen.equalsIgnoreCase("Viral") || 
              CepaOrigen.equalsIgnoreCase("Bacteriana") || 
              CepaOrigen.equalsIgnoreCase("Sintetica"))) {
                throw new RuntimeException("tipo de cepa no valida");
        }
    }
    

}

    
