package PPersistencia;

import java.io.Serializable;
import java.util.Scanner;

public class Persona implements Serializable{
    private String nombre;
    private int edad;

    public Persona() {
    }

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    public void Leer()
    {
        System.out.println("nombre - edad"); 
        Scanner lee=new Scanner(System.in);
        this.nombre = lee.next();
        this.edad = lee.nextInt();
    }
    public void Mostrar()
    {
        System.out.println("nombre - edad"); 
        System.out.println(nombre+" - " +edad); 
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
    
}
