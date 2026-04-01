package com.example.angeloreinoso.aegisprotocol.bioprotocol.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.angeloreinoso.aegisprotocol.bioprotocol.Model.Extracto;
import com.example.angeloreinoso.aegisprotocol.bioprotocol.Service.ServicioExtracto;


@RestController
@RequestMapping("/api/v1/muestras")
public class Controlador {
    @Autowired
    private ServicioExtracto servicio;

    @GetMapping
    public List<Extracto> getExtracto() {
        return servicio.listaExtractos();
    }

    @PostMapping
    public Extracto postExtracto(@RequestBody Extracto entity) {
        servicio.guardarExtractos(entity);
        return entity;
    }

    @GetMapping("/{id}")
    public Extracto getExtractoById(@PathVariable int id) {
        return servicio.mostrarExtracto(id);
    }

    @PutMapping("/{id}")
    public Extracto putExtracto(@RequestBody Extracto ext){
        return servicio.actualizarExtracto(ext);
    }

    @DeleteMapping("/{id}")
    public boolean deleteExtracto(@PathVariable int id){
        return servicio.eliminarExtracto(id);
    }

    @GetMapping("/estabilidad")
    public String getNivelDeEstabilidad(@RequestParam (name = "estabilidad", defaultValue = "4") int estabilidad){
        return servicio.alertaInestabilidad(estabilidad);
    }

    @GetMapping("/cepa-origen/{cepaOrigen}")
    public List<Extracto> getCepasDeMismoOrigen(@PathVariable String cepaOrigen){
        return servicio.listaCepasDelMismoOrigen(cepaOrigen);
    }

}
