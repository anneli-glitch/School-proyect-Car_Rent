
package com.mycompany.cra_rent.domain;

import java.util.ArrayList;
import java.util.List;

public class ArriendoCuota extends Arriendo {
    private int cantCuotas;
    private List<CuotaArriendo> cuotas = new ArrayList<>();

    public ArriendoCuota(int numA, String fec, int dias, int cantCuotas,
                         Cliente cliente, Vehiculo vehiculo) {
        super(numA, fec, dias, cliente, vehiculo);
        setCantCuotas(cantCuotas);
    }

    public int getCantCuotas() { return cantCuotas; }
    public void setCantCuotas(int cantCuotas) {
        if (cantCuotas <= 0) throw new IllegalArgumentException("Cantidad de cuotas > 0");
        this.cantCuotas = cantCuotas;
    }

    // customer: generar cuotas
    public List<CuotaArriendo> generarCuotas(int precioDia) {
        cuotas.clear();
        int monto = obtenerMontoApagar(precioDia);
        int valorBase = monto / cantCuotas;
        int resto = monto % cantCuotas; // distribuir residuo

        for (int i = 1; i <= cantCuotas; i++) {
            int valor = valorBase + (i <= resto ? 1 : 0);
            cuotas.add(new CuotaArriendo(i, valor));
        }
        return new ArrayList<>(cuotas);
    }

    // customer: ingresar arriendo con cuotas
    public boolean ingresarArriendoConCuota(int precioDia) {
        if (!evaluarArriendo()) return false;
        // marcar vehículo como arrendado
        getVehiculo().setCondicion('A');
        // generar cuotas
        generarCuotas(precioDia);
        return true;
    }

    public List<CuotaArriendo> getCuotas() { return new ArrayList<>(cuotas); }
}
