public class CuentaBancaria {
 // declaracion de atributos
 private String numeroCuenta;
 private String titular;
 private double saldo;
 private String tipoCuenta;
// constructor
public CuentaBancaria(String numeroCuenta, String titular, double saldoInicial){
this.numeroCuenta = numeroCuenta;
this.titular = titular;
this.saldo = saldoInicial;
this.tipoCuenta = "Ahorro";
}

// Getters( obtener el valor)
public String getNumeroCuenta(){
    return numeroCuenta;
}
public String getTitular(){
    return titular;
}
public double getSaldo(){
    return saldo;
}

// Setters (modificar el valor)
public void setSaldo(double saldo){
    if(saldo >= 0){ // validar el saldo no puede ser negativo
     this.saldo = saldo;
    }
}

// declarar los metodos de la clase 
// depositar dinero
public void depositar(double cantidad){
    if(cantidad > 0){
        saldo += cantidad;
        System.out.println("Deposito exitoso. Nuevo saldo: $" + saldo);
    }
}

public boolean retirar(double cantidad){
    if(cantidad > 0 && cantidad <= saldo){
        saldo -= cantidad;
        System.out.println("Retiro exitoso. Nuevo saldo:$" + saldo);
        return true;
    }
    else{
        System.out.println("Error: No tienes fondos suficientes o cantidad invalida");
        return false;
    }
}
public void consultarSaldo(){
    System.out.println("Saldo actual: $" + saldo);
}

public void mostrarInfo(){
    System.out.println("Numero de cuenta: " + numeroCuenta);
    System.out.println("Titular: " + titular);
    System.out.println("Saldo: $" + saldo);
    System.out.println("Tipo de cuenta: " + tipoCuenta);
}
}


