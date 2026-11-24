package co.sena.mercasena.mediator;

public interface Mediador {

    void notificar(Object emisor, String evento, String pedidoId);
}
