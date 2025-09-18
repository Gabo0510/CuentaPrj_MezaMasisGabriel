package PrjCuenta;

// Gabriel Meza Masís  
// 2022116316
// AA4 

import java.util.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

public class Cuenta {
    // Atributos
    private String codCuenta;
    private static int cantCuentasCreadas = 0;
    private double saldo;
    private String nombreCuentaHabiente;
    private String fechaCreacion;
    private int cantDepositosRealizados;
    private int cantRetirosExitososRealizados;

    // Constructor que exige monto (delegante)
    public Cuenta(double pSaldo) {
        this("", pSaldo);
    }

    // Constructor principal que inicializa todo
    public Cuenta(String nombreCuentaHabiente, double pSaldo) {
        this.nombreCuentaHabiente = (nombreCuentaHabiente != null && !nombreCuentaHabiente.trim().isEmpty())
                                   ? nombreCuentaHabiente.trim() : "";
        this.saldo = Math.max(0, pSaldo);
        this.codCuenta = "cta-" + (++cantCuentasCreadas);
        this.fechaCreacion = determinarFechaHoraActual();
        this.cantDepositosRealizados = 0;
        this.cantRetirosExitososRealizados = 0;
    }

    public void setNombreCuentaHabiente(String pNombreCuentaHabiente) {
        if (pNombreCuentaHabiente != null && !pNombreCuentaHabiente.trim().isEmpty()) {
            this.nombreCuentaHabiente = pNombreCuentaHabiente.trim();
        }
    }

    public String getCodCuenta() {
        return codCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getNombreCuentaHabiente() {
        return nombreCuentaHabiente;
    }

    public int getCantDepositosRealizados() {
        return cantDepositosRealizados;
    }

    public int getCantRetirosExitososRealizados() {
        return cantRetirosExitososRealizados;
    }

    // Método para obtener la cantidad total de cuentas creadas (typo corregido)
    public static int getCantCuentasCreadas() {
        return cantCuentasCreadas;
    }

    public double depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            this.cantDepositosRealizados++;
        }
        return this.saldo;
    }

    public double retirar(double monto) {
        if (validarRetiro(monto)) {
            this.saldo -= monto;
            this.cantRetirosExitososRealizados++;
        }
        return this.saldo;
    }

    public boolean validarRetiro(double monto) {
        return monto > 0 && monto <= this.saldo;
    }

    // Método proporcionado: devuelve la fecha/hora actual formateada (año con 4 dígitos)
    private String determinarFechaHoraActual() {
        Date fecha = new Date(System.currentTimeMillis());
        DateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss"); // yyyy = 4 dígitos
        return formatoFecha.format(fecha);
    }

    public String toString() {
        StringBuilder msg = new StringBuilder();
        msg.append("========== Información de la Cuenta ==========\n");
        msg.append("Código: ").append(codCuenta).append("\n");
        msg.append("Cuenta Habiente: ").append(nombreCuentaHabiente.isEmpty() ? "[No establecido]" : nombreCuentaHabiente).append("\n");
        msg.append("Saldo Actual: $").append(String.format("%.2f", saldo)).append("\n");
        msg.append("Fecha de Creación: ").append(fechaCreacion).append("\n");
        msg.append("Transacciones (depósitos/retiros): ").append(cantDepositosRealizados).append("/").append(cantRetirosExitososRealizados).append("\n");
        msg.append("Total de cuentas creadas: ").append(cantCuentasCreadas).append("\n");
        msg.append("===============================================\n");
        return msg.toString();
    }
}
