public class EmpleadoPorHoras extends Empleado {
    public EmpleadoPorHoras(String nombre) {
        super(nombre);
    }

    @Override
    public String getNombre() {
        return super.getNombre();
    }

    @Override
    public void setNombre(String nombre) {
        super.setNombre(nombre);
    }

    @Override
    public double calcularSalaio(int aniosHoras) {
        double precioHora = 12.5;
        double salario =  aniosHoras * precioHora;
        return salario;
    }
}
