package locaciones;
import java.util.Objects;
import objetos.Objeto;

public class Mazmorra{
    private final String nombre;
    private Equipo equipo;
    private final Historial historial;
    private Piso piso;

    public Mazmorra(String nombre, Equipo equipo){
        if(nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.nombre = nombre;
        setEquipo(equipo);
        setPiso(new Piso());
        historial = new Historial();
    }

    public String getNombre(){
        return nombre;
    }

    public Equipo getEquipo(){
        return equipo;
    }

    public final void setEquipo(Equipo equipo){
        this.equipo = Objects.requireNonNull(equipo, "El equipo no puede ser null");
        if(piso != null){
            this.equipo.setPisoActual(piso);
        }
    }

    public Historial getHistorial(){
        return historial;
    }

    public Piso getPiso(){
        return piso;
    }

    public final void setPiso(Piso piso){
        this.piso = Objects.requireNonNull(piso, "El piso no puede ser null");
        equipo.setPisoActual(this.piso);
    }

    public void agregarObjetoAlPiso(Objeto objeto){
        piso.agregarObjeto(objeto);
    }
}
