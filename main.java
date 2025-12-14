public class main {
    public static void Main(String[] args) {
        
        System.out.println("--- Tarea 6: Herencia y Polimorfismo ---");
        gerente gerente = new gerente("Fubuki", 75000.0, 15);
        programador programador = new programador("Mococo", 60000.0);
        diseñador diseñador = new diseñador("Raora", 55000.0);
        empleado soporte = new empleado("Nerissa", "Soporte", 40000.0);
        empleado[] equipo = new empleado[4];
        equipo[0] = gerente;
        equipo[1] = programador;
        equipo[2] = diseñador;
        equipo[3] = soporte;

        System.out.println("\n--- 1. Mostrando Datos de Todo el Equipo (Polimorfismo) ---");
        for (empleado e : equipo) {
            e.mostrarDatos();
        }
        
        System.out.println("\n--- 2. Llamando a la Acción 'Trabajar' (Polimorfismo) ---");
        for (empleado e : equipo) {
            e.trabajar(); 
        }
    }
}