package locaciones;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import objetos.Objeto;

public class Piso {
    private final List<Objeto> objetosTirados;
    
    public Piso(){
        objetosTirados = new ArrayList<Objeto>();
    }

    public void agregarObjeto(Objeto objeto){
        if(objeto == null){
            throw new IllegalArgumentException("El objeto no puede ser nulo");
        }
        objetosTirados.add(objeto);
    }

    public List<Objeto> getObjetosTirados(){
        return Collections.unmodifiableList(objetosTirados);
    }

    public void limpiar(){
        objetosTirados.clear();
    }

    public void listarObjetos(){
        if(objetosTirados.isEmpty()){
            System.out.println("No hay objetos en el piso.");
        } else {
            System.out.println("Objetos en el piso:");
            for(Objeto objeto : objetosTirados){
                System.out.println("- " + objeto.getNombre());
            }
        }
    }
}
