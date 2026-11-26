package co.sena.mercasena.mediator;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class Despacho {

    private final Mediador mediador;
    private int repartidoresLibres;
    private final List<String> enCamino = new ArrayList<>();
    private final Deque<String> pendientes = new ArrayDeque<>();

    public Despacho(Mediador mediador, int repartidores) {
        this.mediador = mediador;
        this.repartidoresLibres = repartidores;
    }

    void asignarRepartidor(String pedidoId) {
        if (repartidoresLibres > 0) {
            repartidoresLibres--;
            enCamino.add(pedidoId);
        } else {
            pendientes.addLast(pedidoId);
        }
    }

    public void entregar(String pedidoId) {
        if (!enCamino.remove(pedidoId)) {
            throw new IllegalStateException("El pedido no está en camino: " + pedidoId);
        }

        repartidoresLibres++;
        asignarSiguientePedido();

        mediador.notificar(this, "PEDIDO_ENTREGADO", pedidoId);
    }

    private void asignarSiguientePedido() {
        if (!pendientes.isEmpty()) {
            String siguientePedido = pendientes.removeFirst();
            asignarRepartidor(siguientePedido);
        }
    }

    public List<String> getEnCamino() {
        return List.copyOf(enCamino);
    }

    public List<String> getPendientes() {
        return List.copyOf(pendientes);
    }
}
