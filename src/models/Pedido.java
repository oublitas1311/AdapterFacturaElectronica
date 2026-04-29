package models;

public class Pedido {
    private Cliente cliente;
    private double monto;
    private boolean validado;

    public Pedido(Cliente cliente, double monto, boolean validado) {
        this.cliente = cliente;
        this.monto = monto;
        this.validado = validado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public double getMonto() {
        return monto;
    }

    public boolean estaValidado() {
        return validado && cliente != null && monto > 0;
    }
}
