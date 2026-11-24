package co.sena.mercasena.mediator;

import java.util.ArrayList;
import java.util.List;

public class AtencionCliente {

    private final Mediador mediador;
    private final List<String> encuestasEnviadas = new ArrayList<>();

    public AtencionCliente(Mediador mediador) {
        this.mediador = mediador;
    }

    public void recibirPedido(String pedidoId) {
        mediador.notificar(this, "PEDIDO_CREADO", pedidoId);
    }

    void enviarEncuesta(String pedidoId) {
        encuestasEnviadas.add(pedidoId);
    }

    public List<String> getEncuestasEnviadas() {
        return List.copyOf(encuestasEnviadas);
    }
}
