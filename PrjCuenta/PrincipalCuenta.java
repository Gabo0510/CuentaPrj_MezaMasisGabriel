package PrjCuenta;

// Gabriel Meza Masís  
// 2022116316
// AA4 

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrincipalCuenta {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Cuenta> cuentas = new ArrayList<>();
        int actual = -1; // índice de la cuenta seleccionada

        System.out.println("======================================");
        System.out.println("     CLI de Prueba - Clase Cuenta     ");
        System.out.println("======================================");

        boolean salir = false;
        while (!salir) {
            System.out.println("\nMenú principal");
            System.out.println("1) Crear Cuenta");
            System.out.println("2) Conocer la cantidad de Cuentas Creadas");
            System.out.println("3) Listar Cuentas");
            System.out.println("4) Seleccionar Cuenta actual");
            System.out.println("5) Depositar");
            System.out.println("6) Retirar");
            System.out.println("7) Consultar Saldo");
            System.out.println("8) Consultar Estado (toString)");
            System.out.println("9) Cambiar nombre de una cuenta (por código)");
            System.out.println("0) Salir");
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();

            switch (op) {
                case "1": { // Crear Cuenta (cliente debe ingresar monto)
                    System.out.print("Nombre de la cuenta (enter para dejar vacío): ");
                    String nombreCuenta = sc.nextLine().trim();

                    double monto = Double.NaN;
                    while (Double.isNaN(monto)) {
                        System.out.print("Monto inicial (debe ingresar un número >= 0): ");
                        String linea = sc.nextLine().trim();
                        try {
                            monto = Double.parseDouble(linea);
                            if (monto < 0) {
                                System.out.println("El monto no puede ser negativo. Intente de nuevo.");
                                monto = Double.NaN;
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Número inválido. Intente de nuevo.");
                        }
                    }

                    Cuenta c;
                    if (nombreCuenta.isEmpty()) {
                        c = new Cuenta(monto); // delega a this("", monto)
                    } else {
                        c = new Cuenta(nombreCuenta, monto);
                    }
                    cuentas.add(c);
                    actual = cuentas.size() - 1;
                    System.out.println("Cuenta creada y seleccionada (índice " + actual + ", código " + c.getCodCuenta() + ").");
                    break;
                }
                case "2": { // Cantidad de cuentas creadas
                    System.out.println("Total de cuentas creadas: " + Cuenta.getCantCuentasCreadas());
                    break;
                }
                case "3": { // Listar cuentas
                    if (cuentas.isEmpty()) {
                        System.out.println("No hay cuentas creadas.");
                    } else {
                        System.out.println("Índice | Código   | Nombre de la cuenta     | Saldo");
                        System.out.println("-----------------------------------------------------");
                        for (int i = 0; i < cuentas.size(); i++) {
                            Cuenta c = cuentas.get(i);
                            String nombreCuenta = c.getNombreCuentaHabiente().isEmpty() ? "[No establecido]" : c.getNombreCuentaHabiente();
                            System.out.printf("  %2d   | %7s | %-22s | $%8.2f%n",
                                    i,
                                    c.getCodCuenta(),
                                    nombreCuenta,
                                    c.getSaldo());
                        }
                    }
                    break;
                }
                case "4": { // Seleccionar cuenta actual
                    if (cuentas.isEmpty()) {
                        System.out.println("Cree una cuenta primero.");
                        break;
                    }
                    System.out.print("Índice de la cuenta a seleccionar: ");
                    String idxS = sc.nextLine().trim();
                    try {
                        int idx = Integer.parseInt(idxS);
                        if (idx >= 0 && idx < cuentas.size()) {
                            actual = idx;
                            System.out.println("Cuenta índice " + actual + " seleccionada (código " + cuentas.get(actual).getCodCuenta() + ").");
                        } else {
                            System.out.println("Índice fuera de rango.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Índice inválido.");
                    }
                    break;
                }
                case "5": { // Depositar
                    if (actual < 0 || cuentas.isEmpty()) {
                        System.out.println("Debe crear y seleccionar una cuenta primero.");
                        break;
                    }
                    System.out.print("Monto a depositar: ");
                    String s = sc.nextLine().trim();
                    double m;
                    try {
                        m = Double.parseDouble(s);
                        if (m <= 0) {
                            System.out.println("El monto debe ser mayor a 0. Operación cancelada.");
                            break;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Número inválido. Operación cancelada.");
                        break;
                    }
                    Cuenta cuentaActual = cuentas.get(actual);
                    double nuevoSaldo = cuentaActual.depositar(m);
                    System.out.printf("Depósito realizado. Saldo nuevo: $%.2f%n", nuevoSaldo);
                    break;
                }
                case "6": { // Retirar
                    if (actual < 0 || cuentas.isEmpty()) {
                        System.out.println("Debe crear y seleccionar una cuenta primero.");
                        break;
                    }
                    System.out.print("Monto a retirar: ");
                    String s = sc.nextLine().trim();
                    double m;
                    try {
                        m = Double.parseDouble(s);
                        if (m <= 0) {
                            System.out.println("El monto debe ser mayor a 0. Operación cancelada.");
                            break;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Número inválido. Operación cancelada.");
                        break;
                    }
                    Cuenta cuentaActual = cuentas.get(actual);
                    if (!cuentaActual.validarRetiro(m)) {
                        System.out.println("Retiro inválido (monto mayor al saldo o no positivo).");
                    } else {
                        double saldoDespues = cuentaActual.retirar(m);
                        System.out.printf("Retiro exitoso. Saldo actual: $%.2f%n", saldoDespues);
                    }
                    break;
                }
                case "7": { // Consultar saldo
                    if (actual < 0 || cuentas.isEmpty()) {
                        System.out.println("Debe crear y seleccionar una cuenta primero.");
                        break;
                    }
                    Cuenta cuentaActual = cuentas.get(actual);
                    System.out.printf("Saldo disponible: $%.2f%n", cuentaActual.getSaldo());
                    break;
                }
                case "8": { // Consultar estado (toString)
                    if (actual < 0 || cuentas.isEmpty()) {
                        System.out.println("Debe crear y seleccionar una cuenta primero.");
                        break;
                    }
                    System.out.println(cuentas.get(actual).toString());
                    break;
                }
                case "9": { // Cambiar nombre por código
                    if (cuentas.isEmpty()) {
                        System.out.println("No hay cuentas creadas.");
                        break;
                    }
                    System.out.print("Ingrese el código de la cuenta (ej. cta-1): ");
                    String codigo = sc.nextLine().trim();
                    if (codigo.isEmpty()) {
                        System.out.println("Código vacío. Operación cancelada.");
                        break;
                    }

                    // Buscar la cuenta por código (case-insensitive por conveniencia)
                    Cuenta encontrada = null;
                    int idxEncontrado = -1;
                    for (int i = 0; i < cuentas.size(); i++) {
                        if (cuentas.get(i).getCodCuenta().equalsIgnoreCase(codigo)) {
                            encontrada = cuentas.get(i);
                            idxEncontrado = i;
                            break;
                        }
                    }

                    if (encontrada == null) {
                        System.out.println("No se encontró ninguna cuenta con el código proporcionado.");
                        break;
                    }

                    System.out.println("Cuenta encontrada: índice " + idxEncontrado + ", código " + encontrada.getCodCuenta());
                    String nombreCuenta = encontrada.getNombreCuentaHabiente();
                    System.out.println("Nombre de la cuenta actual: " + (nombreCuenta.isEmpty() ? "[No establecido]" : nombreCuenta));
                    System.out.print("Nuevo nombre de la cuenta (no vacío): ");
                    String nuevoNombre = sc.nextLine().trim();

                    if (nuevoNombre.isEmpty()) {
                        System.out.println("Nombre inválido (vacío). No se realizó el cambio.");
                    } else {
                        encontrada.setNombreCuentaHabiente(nuevoNombre);
                        System.out.println("Nombre actualizado correctamente.");
                        // opcional: seleccionar la cuenta modificada como actual
                        actual = idxEncontrado;
                    }
                    break;
                }
                case "0": {
                    salir = true;
                    System.out.println("¡Hasta luego!");
                    break;
                }
                default:
                    System.out.println("Opción inválida.");
            }
        }
        sc.close();
    }
}
