package co.sena.mercasena.mediator;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CentralPedidosTest {

    @Test
    void pedidoCreadoVaACocina() {
        CentralPedidos central = new CentralPedidos(2);
        central.getAtencion().recibirPedido("P1");
        assertEquals(List.of("P1"), central.getCocina().getEnPreparacion());
    }

    @Test
    void pedidoListoVaADespacho() {
        CentralPedidos central = new CentralPedidos(2);
        central.getAtencion().recibirPedido("P1");
        central.getCocina().terminar("P1");
        assertEquals(List.of("P1"), central.getDespacho().getEnCamino());
        assertTrue(central.getCocina().getEnPreparacion().isEmpty());
    }

    @Test
    void entregaDisparaEncuesta() {
        CentralPedidos central = new CentralPedidos(1);
        central.getAtencion().recibirPedido("P1");
        central.getCocina().terminar("P1");
        central.getDespacho().entregar("P1");
        assertEquals(List.of("P1"), central.getAtencion().getEncuestasEnviadas());
    }

    @Test
    void sinRepartidoresElPedidoQuedaPendiente() {
        CentralPedidos central = new CentralPedidos(1);
        central.getCocina().terminar("P1");
        central.getCocina().terminar("P2");
        assertEquals(List.of("P2"), central.getDespacho().getPendientes());
    }

    @Test
    void eventoDesconocidoLanzaExcepcion() {
        CentralPedidos central = new CentralPedidos(2);

        assertThrows(IllegalArgumentException.class,
                () -> central.notificar(central, "PEDIDO_LSTO", "P1"));
    }

    @Test
    void repartidorLibreRecibePedidoMasAntiguo() {
        Despacho despacho = new Despacho(
                (emisor, evento, pedidoId) -> {}, 1);

        despacho.asignarRepartidor("P1");
        despacho.asignarRepartidor("P2");
        despacho.asignarRepartidor("P3");

        despacho.entregar("P1");

        assertEquals(List.of("P2", "P3"), despacho.getPendientes());
        assertEquals(List.of("P2"), despacho.getEnCamino());
    }
}