package clases;

import java.util.ArrayList;
import java.util.Random;

public class CuentaBancaria {
    private double saldo;
    private Persona titular;
    private int numeroCuenta;

    public static ArrayList<CuentaBancaria> listaDeCuentasBancarias = new ArrayList<>();

    public CuentaBancaria(double saldo, Persona titular) {
        this.saldo = saldo;
        this.titular = titular;
        
        Random random = new Random();
        this.numeroCuenta = 100000 + random.nextInt(900000);
        
        listaDeCuentasBancarias.add(this);
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Persona getTitular() {
        return titular;
    }

    public void setTitular(Persona titular) {
        this.titular = titular;
    }

    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(int numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            System.out.println("Depósito exitoso de $" + monto + " en la cuenta N° " + this.numeroCuenta);
        }
    }

    public void retirar(double monto) {
        if (monto <= this.saldo) {
            this.saldo -= monto;
            System.out.println("Retiro exitoso de $" + monto + " de la cuenta N° " + this.numeroCuenta);
        } else {
            System.out.println("Error: Fondos insuficientes en la cuenta N° " + this.numeroCuenta + " para retirar $" + monto);
        }
    }

    public void despliegaInformacion() {
        System.out.println("----------------------------------------");
        System.out.println("Cuenta N°: " + this.numeroCuenta);
        System.out.println("Saldo Disponible: $" + this.saldo);
        System.out.print("Titular -> ");
        this.titular.despliegaInformacion();
    }

    public static void imprimeInformacionDeTodasLasCuentas() {
        System.out.println("\n===== INFORME GLOBAL DE TODAS LAS CUENTAS BANCARIAS =====");
        for (CuentaBancaria cuenta : listaDeCuentasBancarias) {
            cuenta.despliegaInformacion();
        }
        System.out.println("=========================================================");
    }
}