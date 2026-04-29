package adapters;

import legacy.LegacyBillingSystem;
import models.Cliente;
import services.FacturaService;

public class LegacyBillingAdapter implements FacturaService {

    private LegacyBillingSystem legacyBillingSystem;

    public LegacyBillingAdapter(LegacyBillingSystem legacyBillingSystem) {
        this.legacyBillingSystem = legacyBillingSystem;
    }

    @Override
    public boolean emitirFactura(Cliente cliente, double monto) {
        try {
            String nombreCliente = cliente.getNombre();
            String montoTexto = String.format("%.2f", monto);

            legacyBillingSystem.generateElectronicVoucher(nombreCliente, montoTexto);

            System.out.println("Factura electrónica generada correctamente.");
            return true;

        } catch (Exception e) {
            System.out.println("Error al generar la factura: " + e.getMessage());
            return false;
        }
    }
}
