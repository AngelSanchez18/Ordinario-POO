package locaciones;

public class Mazmorra{
    String nombre;
    Equipo equipo;
    Historial historial;
    Piso piso;

    public Mazmorra(String nombre, Equipo equipo, Piso piso){
        this.nombre = nombre;
        this.equipo = equipo;
        this.piso = piso;
        historial = new Historial();
    }
    
}
