package co.sena.mercasena.mediator;

import java.util.ArrayList;
import java.util.List;

public class Cocina {

    private final Mediador mediador;
    private final List<String> enPreparacion = new ArrayList<>();

    public Cocina(Mediador mediador) {
        this.mediador = mediador;
    }

    void preparar(String pedidoId) {
        enPreparacion.add(pedidoId);
    }

    public void terminar(String pedidoId) {
        enPreparacion.remove(pedidoId);
        mediador.notificar(this, "PEDIDO_LISTO", pedidoId);
    }

    public List<String> getEnPreparacion() {
        return List.copyOf(enPreparacion);
    }
}
