/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gitumg;

/**
 *
 * @author UMG
 */
public class Empleado {
    int id;
    String nombre;
    String apellido;
    String direccion;
    double calcular_salario;
    
    public Empleado(){
     this.id=0;
     this.nombre="";
     this.apellido="";
     this.direccion="";
     this.calcular_salario=0;
    }
    
    public Empleado (int id, String nombre, String apellido, String direccion, double calcular_salrio){
        this.id=id;
        this.nombre=nombre;
        this.apellido=apellido;
        this.direccion=direccion;
        this.calcular_salario=calcular_salario;
    }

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

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public double getCalcular_salario() {
        return calcular_salario;
    }

    public void setCalcular_salario(double calcular_salario) {
        this.calcular_salario = calcular_salario;
    }
    
    float total;
    public float Calcularsalario(){
        
        total = (float) (calcular_salario + 5000);
        
        return total;
    }
    
    
}
