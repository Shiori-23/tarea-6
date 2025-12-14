public class gerente extends empleado {
    private int empleadosACargo;
    public gerente(String nombre, double salarioBase, int empleadosACargo) {
        super(nombre, "Gerente", salarioBase); 
        this.empleadosACargo = empleadosACargo;
    }
    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Empleados a cargo: " + empleadosACargo);
    }
    @Override
    public void trabajar() {
        System.out.println(nombre + " está en una reunión estratégica y delegando tareas.");
    }
}