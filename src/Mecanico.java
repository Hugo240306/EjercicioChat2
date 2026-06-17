public class Mecanico extends Empleado{
    private String especialidad;

    public Mecanico(String nombre, double salarioBase, String especialidad) {
        super(nombre, salarioBase);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public String toString() {
        return "Mecanico{" +
                "especialidad='" + especialidad + '\'' +
                ", nombre='" + nombre + '\'' +
                ", salarioBase=" + salarioBase +
                '}';
    }

    @Override
    public double incentivoSalarial() {
        return 250;
    }
}
