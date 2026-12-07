import java.util.stream.Stream;
import locaciones.Equipo;
import locaciones.Piso;
import objetos.Arma;
import objetos.Inventario;
import objetos.Pocion;
import objetos.Tipo;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;
import personajes.Arquero;
import personajes.Dragon;
import personajes.Guerrero;
import personajes.Mago;
import personajes.Orco;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.DynamicTest.dynamicTest;

class CronicasTest {
    @TestFactory
    Stream<DynamicTest> reglasDelJuego() {
        return Stream.of(
            dynamicTest("Ataque de cada subtipo y agotamiento de recursos", this::ataques),
            dynamicTest("Límites de vida y consumo de la poción", this::vidaYPocion),
            dynamicTest("Capacidad del inventario y caída de objetos", this::inventarioYSuelo),
            dynamicTest("Límite, cambio y disolución de equipo", this::equipos)
        );
    }

    private void ataques() {
        assertEquals(9, new Guerrero("Guerrero", 30, 2, 5).ataque());
        Orco orco = new Orco("Orco", 30, 2, 3);
        orco.setFuerzaOrco(4);
        assertEquals(9, orco.ataque());
        assertEquals(60, new Dragon("Dragón", 30, 2, 3, true).ataque());

        Mago mago = new Mago("Mago", 30, 2, 3, 10);
        assertEquals(8, mago.ataque());
        assertEquals(0, mago.getNivelMana());
        assertEquals(0, mago.ataque());

        Arquero arquero = new Arquero("Arquero", 30, 2, 3, 1);
        assertEquals(7, arquero.ataque());
        assertEquals(0, arquero.getCantidadFlechas());
        assertEquals(0, arquero.ataque());
    }

    private void vidaYPocion() {
        Guerrero jugador = new Guerrero("Ana", 30, 2, 5);
        Pocion pocion = new Pocion("Salud", 1, 20);
        jugador.getInventario().agregarObjeto(pocion);
        jugador.recibirAtaque(5);
        assertEquals(25, jugador.getVidaActual());
        pocion.usar(jugador);
        assertEquals(30, jugador.getVidaActual());
        assertFalse(jugador.getInventario().getInventario().contains(pocion));

        jugador.recibirAtaque(100);
        assertEquals(0, jugador.getVidaActual());
    }

    private void inventarioYSuelo() {
        Guerrero jugador = new Guerrero("Sol", 30, 3, 5);
        Piso piso = new Piso();
        jugador.setPisoActual(piso);
        Inventario inventario = jugador.getInventario();
        Arma espada = new Arma("Espada", 2, 4, Tipo.ESPADA);
        Pocion pocion = new Pocion("Salud", 1, 10);
        inventario.agregarObjeto(espada);
        inventario.agregarObjeto(pocion);
        Pocion extra = new Pocion("Extra", 1, 5);
        assertThrows(IllegalStateException.class, () -> inventario.agregarObjeto(extra));
        assertFalse(inventario.getInventario().contains(extra));

        jugador.morir();
        assertTrue(inventario.getInventario().isEmpty());
        assertEquals(2, piso.getObjetosTirados().size());
        assertTrue(piso.getObjetosTirados().contains(espada));
        assertTrue(piso.getObjetosTirados().contains(pocion));
    }

    private void equipos() {
        Equipo origen = new Equipo("Origen");
        Equipo destino = new Equipo("Destino");
        Guerrero ana = new Guerrero("Ana", 30, 2, 5);
        Guerrero leo = new Guerrero("Leo", 30, 2, 5);
        Guerrero sol = new Guerrero("Sol", 30, 2, 5);
        Guerrero reserva = new Guerrero("Reserva", 30, 2, 5);
        origen.agregarMiembro(ana);
        origen.agregarMiembro(leo);
        origen.agregarMiembro(sol);
        assertThrows(IllegalStateException.class, () -> origen.agregarMiembro(reserva));
        assertNull(reserva.getEquipo());

        destino.agregarMiembro(ana);
        assertSame(destino, ana.getEquipo());
        assertFalse(origen.estaLleno());
        origen.disolver();
        assertNull(leo.getEquipo());
        assertNull(sol.getEquipo());
        assertTrue(leo.estaVivo());
        assertTrue(sol.estaVivo());
        assertSame(destino, ana.getEquipo());
    }
}
