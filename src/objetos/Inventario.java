package objetos;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import personajes.Jugador;
import java.util.Scanner;

public class Inventario {
    private final Scanner scanner = new Scanner(System.in);
    // La capacidad se mide en unidades de peso.
    private final int capacidadMaxima;
    private final List<Objeto> inventario;

    public Inventario(int capacidadMaxima){
        if(capacidadMaxima < 0){
            throw new IllegalArgumentException("La capacidad no puede ser negativa");
        }
        this.capacidadMaxima = capacidadMaxima;
        this.inventario = new ArrayList<Objeto>();
    }

    public int getCapacidadMaxima(){
        return capacidadMaxima;
    }

    public int getCapacidadActual(){
        return inventario.stream().mapToInt(Objeto::getPeso).sum();
    }

    public List<Objeto> getInventario(){
        return Collections.unmodifiableList(inventario);
    }

    public boolean agregarObjeto(Objeto objeto){
        Objects.requireNonNull(objeto, "El objeto no puede ser null");
        if(objeto.getPeso() > capacidadMaxima - getCapacidadActual()){
            throw new IllegalStateException("No hay suficiente espacio en el inventario para agregar este objeto");
        }
        return inventario.add(objeto);
    }

    public boolean eliminarObjeto(Objeto objeto){
        return inventario.remove(objeto);
    }

    public void seleccionarObjeto(Jugador jugador){
        System.out.println("Selecciona un objeto del inventario:");
        for(int i = 0; i < inventario.size(); i++){
            System.out.println((i+1) + ". " + inventario.get(i).getNombre());
        }
        System.out.println("Ingresa el numero del objeto que deseas usar: ");    
        int opcion = scanner.nextInt();
        if(opcion > 0 && opcion <= inventario.size()){
            Objeto objetoSeleccionado = inventario.get(opcion - 1);
            objetoSeleccionado.usar(jugador);
        }else{
            System.out.println("Opcion invalida");
        }
    }

    public void limpiarInventario(){
        
        inventario.clear();
    }
}
