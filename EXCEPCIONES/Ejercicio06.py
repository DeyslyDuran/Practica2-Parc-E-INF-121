class FondosInsuficientesException(Exception):
    def __init__(self, mensaje):
        self.mensaje = mensaje
        super().__init__(self.mensaje)


class CuentaBancaria:
    def __init__(self, numero_cuenta, titular, saldo):
        self.numero_cuenta = numero_cuenta
        self.titular = titular
        self.saldo = saldo
    def depositar(self, monto):
        if monto <= 0:
            raise ValueError(f"El monto a depositar debe ser positivo. Monto ingresado: {monto}")
        
        self.saldo += monto
        print(f"Depósito exitoso de ${monto}")
        print(f"Nuevo saldo: ${self.saldo}")
    def retirar(self, monto):
        if monto > self.saldo:
            raise FondosInsuficientesException(
                f"Fondos insuficientes. Saldo disponible: ${self.saldo}, Monto solicitado: ${monto}" )
        self.saldo -= monto
        print(f"Retiro exitoso de ${monto}")
        print(f"Nuevo saldo: ${self.saldo}")

    def mostrar_info(self):
        print("\n--- INFORMACIÓN DE LA CUENTA ---")
        print(f"Número de Cuenta: {self.numero_cuenta}")
        print(f"Titular: {self.titular}")
        print(f"Saldo: ${self.saldo}")
        print("--------------------------------\n")


def main():
    print("=== SISTEMA DE CUENTA BANCARIA ===\n")
   
    cuenta = CuentaBancaria("12345", "Juan Pérez", 1000.0)
    
   
    cuenta.mostrar_info()
    
    
    print("1. DEPÓSITO VÁLIDO:")
    try:
        cuenta.depositar(500.0)
    except ValueError as e:
        print(f"Error: {e}")
    print()
    
    print("2. DEPÓSITO CON MONTO NEGATIVO:")
    try:
        cuenta.depositar(-200.0)
    except ValueError as e:
        print(f"Error capturado: {e}")
    print()
    
    
    cuenta.mostrar_info()
    
    
    print("3. RETIRO VÁLIDO:")
    try:
        cuenta.retirar(300.0)
    except FondosInsuficientesException as e:
        print(f"Error: {e}")
    print()
  
    print("4. RETIRO QUE SUPERA EL SALDO:")
    try:
        cuenta.retirar(2000.0)
    except FondosInsuficientesException as e:
        print(f"Error capturado: {e}")
    print()
    
    print("ESTADO FINAL DE LA CUENTA:")
    cuenta.mostrar_info()
  
    print("=== PRUEBAS ADICIONALES ===\n")
    
    print("5. DEPÓSITO DE CERO:")
    try:
        cuenta.depositar(0)
    except ValueError as e:
        print(f"Error capturado: {e}")
    print()
    
    print("6. RETIRO EXACTO DEL SALDO DISPONIBLE:")
    try:
        saldo_actual = cuenta.saldo
        print(f"Intentando retirar todo el saldo (${saldo_actual})...")
        cuenta.retirar(saldo_actual)
    except FondosInsuficientesException as e:
        print(f"Error: {e}")
    print()
    
    print("ESTADO FINAL DESPUÉS DE TODAS LAS OPERACIONES:")
    cuenta.mostrar_info()


if __name__ == "__main__":
    main()