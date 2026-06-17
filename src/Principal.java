import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean bandera = true;

        while (bandera) {
            System.out.println("menu");
            System.out.println("Opcion 1: contratar conductor");
            System.out.println("Opcion 2: contratar mecanico");
            System.out.println("Opcion 3: despedir empleados ");
            System.out.println("Opcion 4: ver empleados y nominas");
            System.out.println("Opcion 5: salir");
            int opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("Ingresa el nombre del conductor");
                    String nombreConductor = sc.next();
                    System.out.println("Ingresa el salario del conductor");
                    double salarioConductor = sc.nextDouble();
                    System.out.println("Ingresa el tipo de carnet");
                    String tipoCarnetConductor = sc.next();
                    Conductor conductor=new Conductor(nombreConductor,salarioConductor,tipoCarnetConductor);
                    try{
                        GestorEmpresa.meterConductor(conductor);
                    }catch (PresupuestoSuperadoException e){
                        System.err.println(e.getMessage());
                    }
                    break;
                case 2:
                    System.out.println("Ingresa el nombre del mecanico");
                    String nombreMecanico = sc.next();
                    System.out.println("Ingresa el salario del mecanico");
                    double salarioMecanico = sc.nextDouble();
                    System.out.println("Ingresa la especialidad del mecanico");
                    String especialidad = sc.next();

                    Mecanico mecanico=new Mecanico(nombreMecanico,salarioMecanico,especialidad);
                    try{
                        GestorEmpresa.meterMecanico(mecanico);
                    }catch (PresupuestoSuperadoException e){
                        System.err.println(e.getMessage());
                    }
                    break;
                case 3:
                    System.out.println("Ingresa el nombre del empleado");
                    String nombreEmpleado = sc.next();
                    try{
                        GestorEmpresa.eliminarEmpleado(nombreEmpleado);
                    } catch (EmpleadoNoEncontradoException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 4:
                    GestorEmpresa.verEmpleadosNominas();

                    break;
                case 5:
                    System.out.println("Saliendo");
                    bandera = false;
                    break;
                default:
                    System.out.println("Opcion incorrecta");
                    break;


            }
        }

    }
}
