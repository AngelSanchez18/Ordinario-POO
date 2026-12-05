package personajes;

import locaciones.Evento;
import locaciones.Historial;

public abstract class Personaje{
    public String nombre;
    public int vidaMaxima;
    public int vidaActual;
    public int nivel;
    private Historial historial = new Historial();

    public Personaje(String nombre, int vidaMaxima, int nivel){
        this.nombre = nombre;
        this.vidaMaxima = vidaMaxima;
        this.vidaActual = vidaMaxima;
        this.nivel = nivel;
    }

    public abstract int ataque();

    public void atacar(Personaje objetivo){
        if(objetivo == null){
            throw new IllegalArgumentException("El objetivo no puede ser nulo");
        }
        if(!estaVivo()){
            System.out.println("Los muertos no pueden atacar");
            return;
        }
        if(objetivo == this){
            System.out.println("No puedes atacarte a ti mismo");
            return;
        }
        if(!objetivo.estaVivo()){
            System.out.println("Dejalo, ya esta muerto");
            return;
        }
        int dano = ataque();
        Historial historialAtacante = historial;
        Historial historialObjetivo = objetivo.historial;
        objetivo.recibirAtaque(dano);
        if(dano < 0){
            return;
        }
        Evento evento = new Evento(nombre, objetivo.nombre, dano);
        historialAtacante.registrarAtaque(evento);
        // La muerte puede eliminar la mazmorra y desconectar a los participantes.
        if(historialObjetivo != historialAtacante){
            historialObjetivo.registrarAtaque(evento);
        }
    }
    
    public void recibirAtaque(int ataque){
        if(!estaVivo()){
            System.out.println("Dejalo, ya esta muerto");
            return;
        }

        if(ataque < 0){
            System.out.println("No puedes atacar con un valor negativo");
            return;
        }

        vidaActual = vidaActual - ataque;
        if(vidaActual <= 0){
            vidaActual = 0;
            morir();
        }
    }

    public Historial getHistorial(){
        return historial;
    }

    public void setHistorial(Historial historial){
        this.historial = java.util.Objects.requireNonNull(historial, "El historial no puede ser null");
    }

    public abstract void morir();

    public boolean estaVivo(){
        return vidaActual > 0;
    }

    public int getNivel(){
        return nivel;
    }

    public String getNombre(){
        return nombre;
    }
}