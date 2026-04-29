package controllers;

import models.Pedido;
import services.FacturaService;

public class PedidoController {

    private FacturaService facturaService;

    public PedidoController(FacturaService facturaService) {
        this.facturaService = facturaService;
    }

    public void registrarPedido(Pedido pedido) {
        System.out.println("Registrando pedido...");

        if (!pedido.estaValidado()) {
            System.out.println("Error: el pedido no fue validado correctamente.");
            return;
        }

        System.out.println("Pedido validado correctamente.");

        boolean facturaGenerada = facturaService.emitirFactura(
                pedido.getCliente(),
                pedido.getMonto()
        );

        if (facturaGenerada) {
            System.out.println("Estado de factura: GENERADA");
            System.out.println("Cliente: " + pedido.getCliente().getNombre());
            System.out.println("Monto facturado: S/ " + pedido.getMonto());
        } else {
            System.out.println("Estado de factura: ERROR");
            System.out.println("No se pudo completar la facturación del pedido.");
        }
    }
}
