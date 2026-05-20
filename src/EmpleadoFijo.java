public class EmpleadoFijo extends Empleado{
    public EmpleadoFijo(String nombre) {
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
        if (aniosHoras < 10) {
            return 1535 + 100;
        } else {
            return 1535 + 300;
        }
    }
}
