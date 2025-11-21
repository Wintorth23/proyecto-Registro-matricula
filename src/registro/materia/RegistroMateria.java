/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registro.materia;
 import java.util.Scanner;

/**
 *
 * @author jepeh
 */
public class RegistroMateria {

    /**
     * @param args the command line arguments
     * 
     */
    public static void main (String[] args) {
       

        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        
        Materia materiaActual = null;
        Profesor profesorActual = null;
        Estudiante estudianteActual = null;

        do {
            System.out.println("\n#######################################");
            System.out.println("      SISTEMA DE GESTIÓN ACADÉMICA");
            System.out.println("#######################################");
            System.out.println("1. Registrar Materia");
            System.out.println("2. Registrar Profesor");
            System.out.println("3. Asignar Materia al Profesor");
            System.out.println("4. Registrar Estudiante");
            System.out.println("5. Matricular Estudiante");
            System.out.println("6. Retirar Estudiante de la Materia");
            System.out.println("7. Mostrar Datos del Profesor");
            System.out.println("8. Mostrar Datos del Estudiante");
            System.out.println("9. Salir");
            System.out.println("#######################################");
            System.out.print("Seleccione una opción: ");
            
            
            if (sc.hasNextInt()) {
                opcion = sc.nextInt();
            } else {
                opcion = 0;
                sc.next(); 
            }

            switch (opcion) {
                case 1: 
                    materiaActual = new Materia();
                    materiaActual.registrarMateria();
                    System.out.println(">> ¡Materia registrada exitosamente!");
                    break;

                case 2: 
                    profesorActual = new Profesor();
                    profesorActual.registrarProfesor();
                    System.out.println(">> ¡Profesor registrado exitosamente!");
                    break;

                case 3: 
                    if (profesorActual != null && materiaActual != null) {
                        profesorActual.setMateria(materiaActual);
                        System.out.println(">> Materia asignada al profesor correctamente.");
                    } else {
                        System.out.println(">> ERROR: Debe registrar primero al Profesor y la Materia.");
                    }
                    break;

                case 4: 
                    Estudiante estu = new Estudiante();
                    estu.registrarEstudiante();
                    System.out.println(">> ¡Estudiante registrado exitosamente!");
                    break;

                case 5: // Matricular Estudiante
                    if (estudianteActual != null && materiaActual != null) {
                        estudianteActual.matricularMateria(materiaActual);
                    } else {
                        System.out.println(">> ERROR: Debe registrar primero al Estudiante y la Materia.");
                    }
                    break;

                case 6: // Retirar Estudiante
                    if (estudianteActual != null) {
                        estudianteActual.retirarMateria();
                    } else {
                        System.out.println(">> ERROR: No hay estudiante registrado.");
                    }
                    break;

                case 7: // Mostrar Profesor
                    if (profesorActual != null) {
                        profesorActual.mostrarProfesor();
                    } else {
                        System.out.println(">> No hay profesor registrado para mostrar.");
                    }
                    break;

                case 8: // Mostrar Estudiante
                    if (estudianteActual != null) {
                        estudianteActual.mostrarResultados();
                    } else {
                        System.out.println(">> No hay estudiante registrado para mostrar.");
                    }
                    break;

                case 9:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción no reconocida. Intente de nuevo.");
            }

        } while (opcion != 9);
    }
}

    

