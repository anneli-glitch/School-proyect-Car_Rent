
package com.mycompany.cra_rent.domain;

import java.util.Objects;

public class Cliente {
    private String cedula;
    private String nombre;
    private boolean vigente;

    public Cliente(String cedula, String nombre, boolean vigente) {
        setCedula(cedula);
        setNombre(nombre);
        this.vigente = vigente;
    }

    public String getCedula() { return cedula; }
    public String getNombre() { return nombre; }
    public boolean isVigente() { return vigente; }

    public void setCedula(String cedula) {
        if (!validarCedula(cedula)) throw new IllegalArgumentException("Cédula inválida");
        this.cedula = cedula.trim();
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) throw new IllegalArgumentException("Nombre requerido");
        this.nombre = nombre.trim();
    }

    public void setVigente(boolean vigente) { this.vigente = vigente; }

    public static boolean validarCedula(String cedula) {
        return cedula != null && cedula.trim().length() >= 6;
    }

    @Override public String toString() {
        return cedula + " - " + nombre + (vigente ? " (Vigente)" : " (No vigente)");
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Cliente)) return false;
        Cliente c = (Cliente) o;
        return Objects.equals(cedula, c.cedula);
    }

    @Override public int hashCode() { return Objects.hash(cedula); }
}
