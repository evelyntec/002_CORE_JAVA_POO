import clases.Persona;
import clases.CuentaBancaria;

public class Aplicacion {
    public static void main(String[] args) {
        Persona persona1 = new Persona("Evelyn Alvarez", 44);
        Persona persona2 = new Persona("Carlos Mendoza", 30);
        Persona persona3 = new Persona("Ana Maria Silva", 28);

        CuentaBancaria cuenta1 = new CuentaBancaria(500000, persona1);
        CuentaBancaria cuenta2 = new CuentaBancaria(150000, persona2);
        CuentaBancaria cuenta3 = new CuentaBancaria(750000, persona3);

        System.out.println("=== ESTADO INICIAL DE LAS CUENTAS ===");
        cuenta1.despliegaInformacion();
        cuenta2.despliegaInformacion();
        cuenta3.despliegaInformacion();
        System.out.println("\n=== REALIZANDO OPERACIONES BANCARIAS ===");

        cuenta1.depositar(120000);
        cuenta1.retirar(50000);
        
        cuenta2.retirar(200000);
        cuenta2.depositar(80000);
        
        cuenta3.retirar(300000);

        System.out.println("\n=== SALDOS ACTUALIZADOS POR SEPARADO ===");
        System.out.println("Saldo de " + cuenta1.getTitular().getNombre() + ": $" + cuenta1.getSaldo());
        System.out.println("Saldo de " + cuenta2.getTitular().getNombre() + ": $" + cuenta2.getSaldo());
        System.out.println("Saldo de " + cuenta3.getTitular().getNombre() + ": $" + cuenta3.getSaldo());

        CuentaBancaria.imprimeInformacionDeTodasLasCuentas();
    }
}
