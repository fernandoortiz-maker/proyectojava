/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package miejemplopersona;

import static miejemplopersona.MiEjemploPersona.teclado;

/**
 *
 * @author Fernando
 */
public class Persona extends MiObjeto{
    private String nombre;
    private String direccion;
    private int edad;
    private String actividad;    
    // Cosntructor sin parámetros
    public Persona(){
        super();
    }
    // Cosntructor con parmetros
    public Persona(String anombre, String adireccion, int aedad, String aactividad){
        super();
        this.nombre=anombre;
        this.direccion=adireccion;
        this.edad=aedad;
        this.actividad=aactividad;
    }
    
    //@Override: Indica que se sobreescribe el metodo MostrarDatos de la SuperClase, debe tener la misma estructura que de la SuperClase
    @Override
    public String MostrarDatos (){
        String mensaje="La persona se llama  "+nombre+", vive en "+direccion+", tiene "+edad+" años, su actividad es "+actividad;
        return mensaje;
    }
    
    @Override
    public String getFuncion(){
        return "No tengo Funciones";
    }
    
    @Override
    public void LeerDatos() {
        System.out.print("Nombre:");        
        this.nombre=teclado.nextLine();
        System.out.print("Dirección:");
        this.direccion=teclado.nextLine();
        System.out.print("Edad:");
        this.edad=teclado.nextInt();
        teclado.nextLine();
        System.out.print("Actividad:");
        this.actividad=teclado.nextLine();
        //this.actividad=aedad;
    }
// Métodos Set y Get, para cumplir con el encapsulamiento
    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String anombre) {
        this.nombre = anombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String adireccion) {
        this.direccion = adireccion;
    }
    
    public String getActividad() {
        return actividad;
    }

    public void setActividad(String aactividad) {
        this.actividad = aactividad;
    }
    
    // Asigna la edad de la persona
    public void setEdad(int aedad){
        this.edad=aedad;
    }
    
    // Asigna la edad de la persona a partir del año de nacimiento
    public void setEdadAñoNac(int aaño){
        this.edad=2025-aaño;
    }
    
    public int getEdad(){
        return this.edad;
    }
    
   

}
