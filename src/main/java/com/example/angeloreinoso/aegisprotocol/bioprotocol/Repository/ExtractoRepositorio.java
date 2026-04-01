package com.example.angeloreinoso.aegisprotocol.bioprotocol.Repository;

//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.example.angeloreinoso.aegisprotocol.bioprotocol.Model.Extracto;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ExtractoRepositorio {
    //@Autowired
    private List<Extracto> extractos = new ArrayList<>();
    private int nextId= 1;

    public List<Extracto> listarExtractos() {
        return extractos;
    }

    public List<Extracto> agregarExtracto(Extracto ext){
        ext.setId(nextId++);
        extractos.add(ext);
        return extractos;
        
    }

    public Extracto obtenerExtractoPorId(int id) {
        for(Extracto ext : extractos) {
            if(ext.getId()== id){
                return ext;
            }
        }
        return null;
    }

    public Extracto actualizarExtracto(Extracto ext)
    {
        for(int i=0; i<listarExtractos().size(); i++){
            if(listarExtractos().get(i).getId() == (ext.getId())){
                listarExtractos().set(i,ext);
                return ext;
            }
        }
        return null;
    }

    public boolean eliminarExtractos(int id){
       
        return listarExtractos().removeIf(extracto -> extracto.getId()== id);
           
    }

    public List<Extracto> nivelDeEstabilidad(int estabilidad){
        List<Extracto> resultado = new ArrayList<>();
        for(Extracto ext : extractos){
            if(ext.getEstabilidad() < 4){
                resultado.add(ext);
            }
        }
        return resultado;
    }

    public List<Extracto> obtenerExtractoPorCepaOrigen (String cepaOrigen) {
        List<Extracto> MismoOrigen = new ArrayList<>();
        for(Extracto ext : listarExtractos()) {
            if(ext.getCepaOrigen().equalsIgnoreCase(cepaOrigen)){
                MismoOrigen.add(ext);
            }
        }
        return MismoOrigen;
    }

    

    //public List<Extracto> cepaOrigenEspecifica(Extracto ext){
      //  List<Extracto> cepasMismoOrigen = new ArrayList<>();
        //for(Extracto e : extractos){
          //  if(e.getCepaOrigen().equals(ext.getCepaOrigen())){
            //    cepasMismoOrigen.add(e);
            //}
        //}
        //return cepasMismoOrigen;

    //} 

   
    
        
    
}


