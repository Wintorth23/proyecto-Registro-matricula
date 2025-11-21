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
public class Estudiante {
    


    // Atributos
    private int id;
    private String nombre;
    private double nota;
    private String estado; 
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

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Materia getMateria() {
        return materia;
    }

    public void setMateria(Materia materia) {
        this.materia = materia;
    }

  
   
    public void registrarEstudiante() {
        Scanner sc = new Scanner(System.in);
        System.out.println("--- REGISTRO DE ESTUDIANTE ---");
        
        System.out.print("Ingrese ID del estudiante: ");
        id = sc.nextInt();
        sc.nextLine();
        
        System.out.print("Ingrese nombre del estudiante: ");
        nombre = sc.nextLine();
        
        System.out.print("Ingrese la nota final (0.0 - 20.0): ");
         nota = sc.nextDouble();
        
       
        if (this.nota >= 14.0) {
            this.estado = "Aprobado";
        } else {
            this.estado = "Reprobado";
        }
    }

    
    public void matricularMateria(Materia m) {
       materia = m;
        System.out.println(">> Acción: El estudiante " + nombre + " se ha MATRICULADO en " + m.getNombre() + ".");
    }

    
    public void retirarMateria() {
        if (materia != null) {
            System.out.println(">> Acción: El estudiante " + nombre + " se ha RETIRADO de " + materia.getNombre() + ".");
            materia = null; 
        } else {
            System.out.println(">> Error: El estudiante no tiene materia inscrita para retirar.");
        }
    }

   
    public void mostrarResultados() {
        System.out.println("\n================================");
        System.out.println("   BOLETA DEL ESTUDIANTE");
        System.out.println("================================");
        System.out.println("ID: " + id);
        System.out.println("Estudiante: " + nombre);
        System.out.println("Nota: " + nota);
        System.out.println("Estado: " + estado);
        
        System.out.print("Situación Académica: ");
        if (materia != null) {
            
            System.out.println("Cursando actualmente.");
            materia.mostrar(); 
        } else {
            System.out.println("SIN MATRÍCULA (Retirado o no inscrito).");
        }
        System.out.println("================================");
    }
}

