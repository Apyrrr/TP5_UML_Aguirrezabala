package tp5.Ejercicio6;

public class Main {

    public static void main(String[] args) {
        Cliente cliente = new Cliente("Akier Aguirrezabala", "46951534");
        Mesa mesa = new Mesa(5, 4);
        Reserva reserva = new Reserva("2025-11-11", "21:30", mesa);
        reserva.setCliente(cliente);
        System.out.println("Cliente: " + reserva.getCliente().getNombre());
        System.out.println("Mesa número: " + reserva.getMesa().getNumero());

    }

}
