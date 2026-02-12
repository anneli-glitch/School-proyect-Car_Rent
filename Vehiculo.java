
package com.mycompany.cra_rent.domain;

public class Vehiculo {
    // condicion: 'D' disponible, 'A' arrendado
    private String patente;
    private char condicion;

    public Vehiculo(String patente, char condicion) {
        setPatente(patente);
        setCondicion(condicion);
    }

    public String getPatente() { return patente; }
    public char getCondicion() { return condicion; }

    public void setPatente(String patente) {
        if (patente == null || patente.trim().isEmpty())
            throw new IllegalArgumentException("Patente requerida");
        this.patente = patente.trim().toUpperCase();
    }

    public void setCondicion(char condicion) {
        if (condicion != 'D' && condicion != 'A')
            throw new IllegalArgumentException("Condición inválida (D/A)");
        this.condicion = condicion;
    }

    @Override public String toString() {
        return patente + " - " + (condicion == 'D' ? "Disponible" : "Arrendado");
    }
}
