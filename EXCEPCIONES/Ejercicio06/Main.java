package Ejercicio06;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE CUENTA BANCARIA ===\n");

        CuentaBancaria cuenta = new CuentaBancaria("12345", "Juan Pérez", 1000.0);

        cuenta.mostrarInfo();

        System.out.println("1. DEPÓSITO VÁLIDO:");
        try {
            cuenta.depositar(500.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println();

        System.out.println("2. DEPÓSITO CON MONTO NEGATIVO:");
        try {
            cuenta.depositar(-200.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error capturado: " + e.getMessage());
        }
        System.out.println();

        cuenta.mostrarInfo();

        System.out.println("3. RETIRO VÁLIDO:");
        try {
            cuenta.retirar(300.0);
        } catch (FondosInsuficientesException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println();

        System.out.println("4. RETIRO QUE SUPERA EL SALDO:");
        try {
            cuenta.retirar(2000.0);
        } catch (FondosInsuficientesException e) {
            System.out.println("Error capturado: " + e.getMessage());
        }
        System.out.println();

        System.out.println("ESTADO FINAL DE LA CUENTA:");
        cuenta.mostrarInfo();

        System.out.println("=== PRUEBAS ADICIONALES ===\n");

        System.out.println("5. DEPÓSITO DE CERO:");
        try {
            cuenta.depositar(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error capturado: " + e.getMessage());
        }
        System.out.println();

        System.out.println("6. RETIRO EXACTO DEL SALDO DISPONIBLE:");
        try {
            double saldoActual = cuenta.getSaldo();
            System.out.println("Intentando retirar todo el saldo ($" + saldoActual + ")...");
            cuenta.retirar(saldoActual);
        } catch (FondosInsuficientesException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println();

        System.out.println("ESTADO FINAL DESPUÉS DE TODAS LAS OPERACIONES:");
        cuenta.mostrarInfo();
    }
}