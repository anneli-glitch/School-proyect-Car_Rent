
package com.mycompany.cra_rent.domain;

public class Arriendo {
    private int numArriendo;
    private String fecArr; // ISO yyyy-MM-dd
    private int diasArriendo;
    private Cliente cliente;
    private Vehiculo vehiculo;

    public Arriendo(int numA, String fec, int dias, Cliente cliente, Vehiculo vehiculo) {
        this.numArriendo = numA;
        setFecArr(fec);
        setDiasArriendo(dias);
        this.cliente = cliente;
        this.vehiculo = vehiculo;
    }

    public int getNumArriendo() { return numArriendo; }
    public String getFecArr() { return fecArr; }
    public int getDiasArriendo() { return diasArriendo; }
    public Cliente getCliente() { return cliente; }
    public Vehiculo getVehiculo() { return vehiculo; }

    public void setFecArr(String fecArr) {
        if (fecArr == null || fecArr.trim().isEmpty())
            throw new IllegalArgumentException("Fecha requerida");
        this.fecArr = fecArr.trim();
    }

    public void setDiasArriendo(int diasArriendo) {
        if (diasArriendo <= 0) throw new IllegalArgumentException("Días > 0");
        this.diasArriendo = diasArriendo;
    }

    // customer: monto a pagar
    public int obtenerMontoApagar(int precioDia) {
        if (precioDia <= 0) throw new IllegalArgumentException("Precio día > 0");
        return diasArriendo * precioDia;
    }

    // customer: evaluar arriendo
    public boolean evaluarArriendo() {
        return cliente != null && cliente.isVigente()
            && vehiculo != null && vehiculo.getCondicion() == 'D';
    }

    @Override public String toString() {
        return "Arriendo #" + numArriendo + " (" + fecArr + "), días=" + diasArriendo +
               ", cliente=" + (cliente != null ? cliente.getCedula() : "N/A") +
               ", vehiculo=" + (vehiculo != null ? vehiculo.getPatente() : "N/A");
    }
}
