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
}
