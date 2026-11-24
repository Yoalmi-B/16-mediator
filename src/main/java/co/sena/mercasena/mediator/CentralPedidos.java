package co.sena.mercasena.mediator;

/** Mediador concreto: coordina a todos los componentes. */
public class CentralPedidos implements Mediador {

    private final AtencionCliente atencion;
    private final Cocina cocina;
    private final Despacho despacho;

    public CentralPedidos(int repartidores) {
        this.atencion = new AtencionCliente(this);
        this.cocina = new Cocina(this);
        this.despacho = new Despacho(this, repartidores);
    }

    @Override
    public void notificar(Object emisor, String evento, String pedidoId) {
        switch (evento) {
            case "PEDIDO_CREADO" -> cocina.preparar(pedidoId);
            case "PEDIDO_LISTO" -> despacho.asignarRepartidor(pedidoId);
            case "PEDIDO_ENTREGADO" -> atencion.enviarEncuesta(pedidoId);
            default -> throw new IllegalArgumentException("Evento desconocido: " + evento);
        }
    }

    public AtencionCliente getAtencion() {
        return atencion;
    }

    public Cocina getCocina() {
        return cocina;
    }

    public Despacho getDespacho() {
        return despacho;
    }
}
