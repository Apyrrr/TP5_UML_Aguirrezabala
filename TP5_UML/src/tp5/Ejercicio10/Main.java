package tp5.Ejercicio10;

public class Main {

    public static void main(String[] args) {
        Titular titular = new Titular("Akier Aguirrezabala", "46951534");
        ClaveSeguridad cs = new ClaveSeguridad("aki123", "2025-10-10");
        CuentaBancaria cuenta = new CuentaBancaria("1110002220003333", 150000.0, "aki123", "2025-10-10");
        titular.setCuenta(cuenta);
        System.out.println("Titular: " + cuenta.getTitular().getNombre());
        System.out.println("Saldo: " + cuenta.getSaldo());
        System.out.println("Clave: " + cuenta.getClave().getCodigo());

    }
}
