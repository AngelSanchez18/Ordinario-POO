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

    public Evento atacar(Personaje objetivo){
        return realizarAtaque(objetivo, 0);
    }

    protected final Evento realizarAtaque(Personaje objetivo, int danoAdicional){
        if(objetivo == null){
            throw new IllegalArgumentException("El objetivo no puede ser nulo");
        }
        if(!estaVivo()){
            System.out.println("Los muertos no pueden atacar");
            return null;
        }
        if(objetivo == this){
            System.out.println("No puedes atacarte a ti mismo");
            return null;
        }
        if(!objetivo.estaVivo()){
            System.out.println("Dejalo, ya esta muerto");
            return null;
        }
        int dano = ataque() + danoAdicional;
        Historial historialAtacante = historial;
        Historial historialObjetivo = objetivo.historial;
        int vidaAnterior = objetivo.vidaActual;
        objetivo.recibirAtaque(dano);
        if(dano < 0){
            return null;
        }
        Evento evento = new Evento(nombre, objetivo.nombre, dano, vidaAnterior, objetivo.vidaActual);
        historialAtacante.registrarAtaque(evento);
        // La muerte puede eliminar la mazmorra y desconectar a los participantes.
        if(historialObjetivo != historialAtacante){
            historialObjetivo.registrarAtaque(evento);
        }
        return evento;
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