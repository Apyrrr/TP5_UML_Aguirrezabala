package tp5.Ejercicio9;

public class Main {

    public static void main(String[] args) {
        Paciente paciente = new Paciente("Akier Aguirrezabala", "OSDE");
        Profesional profesional = new Profesional("Dr. Felipe Acosta", "Cardiología");
        CitaMedica cita = new CitaMedica("2025-10-10", "10:00");
        cita.setProfesional(profesional);
        cita.setPaciente(paciente);
        System.out.println("Paciente: " + cita.getPaciente().getNombre());
        System.out.println("Profesional: " + cita.getProfesional().getNombre());

    }
}
