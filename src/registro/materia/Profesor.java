/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registro.materia;
import java.util.Scanner;
/**
 *
 * @author jepeh
 */


public class Profesor {
    
    private int id;
    private String nombre;
    private String apellido;
    private String departamento;
    private Materia materia;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
    

    
    public void registrarProfesor() {
        Scanner sc = new Scanner(System.in);
        System.out.println("--- REGISTRO DE PROFESOR ---");
        
        System.out.print("Ingrese ID del profesor: ");
        id = sc.nextInt();
        sc.nextLine(); // Limpiar buffer
        
        System.out.print("Ingrese nombre: ");
        nombre = sc.nextLine();
        
        System.out.print("Ingrese apellido: ");
        apellido = sc.nextLine();
        
        System.out.print("Ingrese departamento: ");
        departamento = sc.nextLine();
    }

   
    public void setMateria(Materia materia) {
        materia = materia;
    }

    
    public void mostrarProfesor() {
        System.out.println("\n================================");
        System.out.println("   FICHA DEL PROFESOR");
        System.out.println("================================");
        System.out.println("ID: " + this.id);
        System.out.println("Nombre: " + this.nombre + " " + this.apellido);
        System.out.println("Departamento: " + this.departamento);
        
        
        if (this.materia != null) {
            this.materia.mostrar(); 
        } else {
            System.out.println("No tiene materia asignada.");
        }
    }
}