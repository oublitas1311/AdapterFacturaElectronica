package services;
import models.Cliente;

public interface FacturaService {
    boolean emitirFactura(Cliente cliente, double monto);
}
