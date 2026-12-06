package locaciones;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import personajes.Enemigo;

public class ArenaEnemigos {
    private ArrayList<Enemigo> enemigos;

    public ArenaEnemigos(){
        enemigos = new ArrayList<Enemigo>();
    }

    public List<Enemigo> getEnemigos(){
        return Collections.unmodifiableList(enemigos);
    }

    public void agregarEnemigo(Enemigo enemigo){
        if(enemigo == null){
            throw new IllegalArgumentException("El enemigo no puede ser null");
        }
        enemigos.add(enemigo);
    }
}
