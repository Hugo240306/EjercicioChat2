import java.text.ParseException;
import java.util.ArrayList;

public class GestorEmpresa {

    private static final double PRESUPUESTO_MAXIMO=12000;

    public static ArrayList<Empleado> trabajadores=new ArrayList<>();

    public static void meterConductor(Conductor conductor) throws PresupuestoSuperadoException {
        double pagos = 0.0;

        for(Empleado empleado:trabajadores ){
            pagos+=empleado.getSalarioBase();
        }
        pagos+=conductor.getSalarioBase();
        if(pagos>PRESUPUESTO_MAXIMO) {
            throw new PresupuestoSuperadoException("Presupuesto superado");
        }else {
            trabajadores.add(conductor);
            System.out.println("Trabajador "+conductor.getNombre() + "añadido");
        }
    }

    public static void eliminarEmpleado(String nombre) throws EmpleadoNoEncontradoException {
        for(Empleado empleado:trabajadores ){
            if(empleado.getNombre().equals(nombre)){
                trabajadores.remove(empleado);
                System.out.println("Eliminando empleado "+nombre);
                return;

            } //esle{ throw new EmpleadoNoEncontradoException("Empleado no encontrado"); ASI NO, ya que solo
            //comprueba al primer objeto
        }throw new EmpleadoNoEncontradoException("Empleado no encontrado");


    }

    public static void meterMecanico(Mecanico mecanico) throws PresupuestoSuperadoException {
        double pagos = 0.0;
        for(Empleado empleado:trabajadores ){
            pagos+=empleado.getSalarioBase();
        }
        pagos+=mecanico.getSalarioBase();
        if(pagos>PRESUPUESTO_MAXIMO) {
            throw new PresupuestoSuperadoException("Presupuesto superado");
        }else  {
            trabajadores.add(mecanico);
            System.out.println("Mecánico añadido");
        }
    }

    public static void verEmpleadosNominas(){
        double pagosTotales = 0.0;
        System.out.println("Los empleados son los siguientes: " + trabajadores);
        for(Empleado empleado:trabajadores ){
            pagosTotales+=empleado.getSalarioBase()+ empleado.incentivoSalarial();
        }
        System.out.println(pagosTotales);
    }



}
