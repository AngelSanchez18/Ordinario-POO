import java.util.List;
import locaciones.Equipo;
import locaciones.Mazmorra;
import locaciones.Ronda;
import objetos.Arma;
import objetos.Objeto;
import objetos.Pocion;
import objetos.Tipo;
import personajes.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("1. Preparación de los inventarios");
        Guerrero guerrero = new Guerrero("Guerrero Magdiel", 70, 2, 6);
        Mago mago = new Mago("Maga Patricia", 6, 1, 3, 20);
        Arquero arquero = new Arquero("Arquero Vergara", 70, 1, 4, 5);
        List<Jugador> jugadores = List.of(guerrero, mago, arquero);
        Arma espada = new Arma("Espada de lis", 1, 4, Tipo.ESPADA);
        Pocion cura = new Pocion("Levantamuertos", 1, 10);
        guerrero.getInventario().agregarObjeto(espada);
        espada.usar(guerrero);
        guerrero.getInventario().agregarObjeto(cura);
        mago.getInventario().agregarObjeto(new Pocion("Poción de reserva", 1, 8));
        for (Jugador jugador : jugadores) {
            System.out.println("Inventario de " + jugador.getNombre() + ": " + jugador.getInventario()
                    .getInventario().stream().map(Objeto::getNombre).toList());
        }
        try {
            guerrero.getInventario().agregarObjeto(new Pocion("Pocion del sagrado corazon", 3, 5));
        } catch (IllegalStateException e) {
            System.out.println("Objeto rechazado: " + e.getMessage());
        }

        System.out.println("\n2. Formacion del equipo y entrada a la mazmorra");
        Equipo equipo = new Equipo("Asesinos de alumnos");
        jugadores.forEach(equipo::agregarMiembro);
        equipo.listarMiembros();
        try {
            equipo.agregarMiembro(new Guerrero("Suplente", 20, 1, 3));
        } catch (IllegalStateException e) {
            System.out.println("Cuarto miembro rechazado: " + e.getMessage());
        }
        Mazmorra mazmorra = new Mazmorra("Laboratorio de lis", equipo);
        mazmorra.agregarEnemigo(new Orco("Orco del mal", 30, 2, 5));
        mazmorra.agregarEnemigo(new Dragon("Dragon chimuelo", 24, 1, 2, true));
        System.out.println(mazmorra.getNombre() + ": " + mazmorra.getEnemigos().stream()
                .map(Enemigo::getNombre).toList());

        System.out.println("\n3. Combate por rondas");
        int turno = 0;
        int numeroRonda = 0;
        for (Enemigo enemigo : mazmorra.getEnemigos()) {
            while (enemigo.estaVivo() && jugadores.stream().anyMatch(Jugador::estaVivo)) {
                Jugador jugador = jugadores.get(turno++ % jugadores.size());
                if (!jugador.estaVivo()) continue;
                System.out.printf("Ronda %d: %s contra %s%n", ++numeroRonda, jugador.getNombre(), enemigo.getNombre());
                Ronda ronda = new Ronda(jugador, enemigo);
                ronda.jugar();
                ronda.getHistorial().getAtaques().forEach(System.out::println);
                if (mazmorra.estaEliminada()) {
                    System.out.println("El equipo ha sido derrotado. No quedan supervivientes.");
                    return;
                }
                if (!jugador.estaVivo()) {
                    mazmorra.getPiso().listarObjetos();
                    System.out.println("Inventario de " + jugador.getNombre() + ": "
                            + (jugador.getInventario() == null ? "ya no existe" : "todavía existe"));
                } else if (jugador == guerrero && guerrero.getVidaActual() < guerrero.getVidaMaxima()
                        && guerrero.getInventario().getInventario().contains(cura)) {
                    int antes = guerrero.getVidaActual();
                    cura.usar(guerrero);
                    System.out.printf("%s consume %s: vida %d -> %d%n", guerrero.getNombre(),
                            cura.getNombre(), antes, guerrero.getVidaActual());
                }
            }
        }

        System.out.println("\n4. Mazmorra completada. Se disuelve el equipo " + equipo.getNombre());
        equipo.disolver();
        equipo.listarMiembros();
        Equipo nuevo = new Equipo("Supervivientes");
        jugadores.stream().filter(Jugador::estaVivo).forEach(nuevo::agregarMiembro);
        nuevo.listarMiembros();
        System.out.println("\nHistorial completo de combates:");
        mazmorra.getHistorial().getHistorial().forEach(System.out::println);
    }
}
