package Ejercicio06;

class CuentaBancaria {
    private String numeroCuenta;
    private String titular;
    private double saldo;

    public CuentaBancaria(String numeroCuenta, String titular, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositar(double monto) throws IllegalArgumentException {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto a depositar debe ser positivo. Monto ingresado: " + monto);
        }
        saldo += monto;
        System.out.println("Depósito exitoso de $" + monto);
        System.out.println("Nuevo saldo: $" + saldo);
    }

    public void retirar(double monto) throws FondosInsuficientesException {
        if (monto > saldo) {
            throw new FondosInsuficientesException(
                    "Fondos insuficientes. Saldo disponible: $" + saldo + ", Monto solicitado: $" + monto
            );
        }
        saldo -= monto;
        System.out.println("Retiro exitoso de $" + monto);
        System.out.println("Nuevo saldo: $" + saldo);
    }

    public void mostrarInfo() {
        System.out.println("\n--- INFORMACIÓN DE LA CUENTA ---");
        System.out.println("Número de Cuenta: " + numeroCuenta);
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: $" + saldo);
        System.out.println("--------------------------------\n");
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }
}