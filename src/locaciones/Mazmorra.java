package locaciones;

import java.util.Objects;

public class Mazmorra{
    private final String nombre;
    private Equipo equipo;
    private final Historial historial;
    private Piso piso;

    public Mazmorra(String nombre, Equipo equipo, Piso piso){
        if(nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.nombre = nombre;
        setEquipo(equipo);
        setPiso(piso);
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
    }

    public Historial getHistorial(){
        return historial;
    }

    public Piso getPiso(){
        return piso;
    }

    public final void setPiso(Piso piso){
        this.piso = Objects.requireNonNull(piso, "El piso no puede ser null");
    }
    
}
