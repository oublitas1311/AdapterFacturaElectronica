package legacy;

public class LegacyBillingSystem {

    public void generateElectronicVoucher(String customerFullName, String amountAsText) {
        if (customerFullName == null || customerFullName.isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente no puede estar vacío.");
        }

        if (amountAsText == null || amountAsText.isEmpty()) {
            throw new IllegalArgumentException("El monto no puede estar vacío.");
        }

        System.out.println("[LEGACY] Conectando con sistema externo de facturación...");
        System.out.println("[LEGACY] Generando comprobante electrónico...");
        System.out.println("[LEGACY] Cliente: " + customerFullName);
        System.out.println("[LEGACY] Monto: S/ " + amountAsText);
    }
}
