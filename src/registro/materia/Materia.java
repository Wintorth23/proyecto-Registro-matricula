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

public class Materia {
    
    private String NRC;
    private String nombre;
    private int horas;
    private String carrera;

    public String getNRC() {
        return NRC;
    }

    public void setNRC(String NRC) {
        this.NRC = NRC;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

  
    public void registrarMateria() {
        Scanner sc = new Scanner(System.in);
        System.out.println("--- REGISTRO DE MATERIA ---");
        
        System.out.print("Ingrese el NRC: ");
        NRC = sc.nextLine();
        
        System.out.print("Ingrese nombre de la materia: ");
        nombre = sc.nextLine();
        
        System.out.print("Ingrese número de horas: ");
        horas = sc.nextInt();
        sc.nextLine(); 
        
        System.out.print("Ingrese la carrera: ");
        carrera = sc.nextLine();
    }

   
    public void mostrar() {
        System.out.println("\n--- DATOS DE LA MATERIA ---");
        System.out.println("NRC: " + NRC);
        System.out.println("Materia: " + nombre);
        System.out.println("Horas: " + horas);
        System.out.println("Carrera: " + carrera);
    }
    public String getnombre() {
    return nombre;
}
}