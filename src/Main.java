import adapters.LegacyBillingAdapter;
import controllers.PedidoController;
import legacy.LegacyBillingSystem;
import models.Cliente;
import models.Pedido;
import services.FacturaService;

public class Main {
    public static void main(String[] args) {

        LegacyBillingSystem legacyBillingSystem = new LegacyBillingSystem();

        FacturaService facturaService = new LegacyBillingAdapter(legacyBillingSystem);

        PedidoController pedidoController = new PedidoController(facturaService);

        Cliente cliente = new Cliente("María López", "76543210");

        Pedido pedido = new Pedido(cliente, 150.50, true);

        pedidoController.registrarPedido(pedido);
    }
}