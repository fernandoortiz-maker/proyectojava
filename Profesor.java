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
public class Profesor extends Persona{
private String titulo;
    // Constructor sin parámetros
    public Profesor() {
        super();
    }
    //Constructor con parmetros
    public Profesor(String anombre, String adireccion, int aedad, String atitulo, String aactividad) {
        super(anombre, adireccion, aedad, aactividad);
        titulo=atitulo;
    }
    
    @Override
    public void LeerDatos() {
        super.LeerDatos();
        System.out.print("Título:");
        this.titulo=teclado.nextLine();
    } 
    
    @Override
    public  String getFuncion(){
        return "Mi función es impartir clases";
    }
    
    @Override
    public String MostrarDatos (){
        String mensaje="El profesor se llama  "+getNombre()+", vive en "+getDireccion()+", tiene "+getEdad()+" años y tiene el Título de " + getTitulo();
        return mensaje;
    }
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String atitulo) {
        this.titulo = atitulo;
    }   
    //@Override: Indica que se sobreescribe el metodo getActividad de la SuperClase, debe tener la misma estructura que de la SuperClase
    @Override
    public String getActividad(){
     return "Enseñar";     
    }
}
