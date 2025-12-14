// Disenador.java (Subclase)

public class diseñador extends empleado {

    public diseñador(String nombre, double salarioBase) {
        super(nombre, "Diseñador", salarioBase);
    }

    @Override
    public void trabajar() {
        System.out.println(nombre + " está creando wireframes y maquetas UI/UX en Figma.");
    }
}