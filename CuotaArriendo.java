
package com.mycompany.cra_rent.domain;

public class CuotaArriendo {
    private int numCuota;
    private int valorCuota;
    private boolean pagada;

    public CuotaArriendo(int numCuota, int valorCuota) {
        this.numCuota = numCuota;
        this.valorCuota = valorCuota;
        this.pagada = false;
    }

    public int getNumCuota() { return numCuota; }
    public int getValorCuota() { return valorCuota; }
    public boolean isPagada() { return pagada; }

    public boolean pagarCuota() {
        if (pagada) return false; // ya pagada
        this.pagada = true;
        return true;
    }

    @Override public String toString() {
        return "Cuota " + numCuota + " - $" + valorCuota + (pagada ? " [PAGADA]" : " [PENDIENTE]");
    }
}
