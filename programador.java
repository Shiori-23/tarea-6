public class programador extends empleado {

    public programador(String nombre, double salarioBase) {
        super(nombre, "Programador", salarioBase);
    }
    
    @Override
    public void trabajar() {
        System.out.println(nombre + " está escribiendo código Java y depurando un error crítico.");
    }
    public void codificar() {
        System.out.println(nombre + " está concentrado codificando el nuevo módulo.");
    }
}