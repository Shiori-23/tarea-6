public class empleado {
    
    protected String nombre;
    protected String puesto; 
    protected double salarioBase;

    public empleado(String nombre, String puesto, double salarioBase) {
        this.nombre = nombre;
        this.puesto = puesto;
        this.salarioBase = salarioBase;
    }

    public void mostrarDatos() {
        System.out.println("--- DATOS DEL EMPLEADO ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Puesto: " + puesto);
        System.out.println("Salario Base: $" + salarioBase);
    }
    
    public void trabajar() {
        System.out.println(nombre + " está realizando tareas generales de " + puesto + ".");
    }
}