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
public class ProfesorCoordinador extends Profesor{
    String carrera;

    public ProfesorCoordinador() {
        super();
    }

    public ProfesorCoordinador(String anombre, String adireccion, int aedad, String atitulo, String aactividad, String acarrera) {
        super(anombre, adireccion, aedad, atitulo, aactividad);
        this.carrera = acarrera;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }
    
    @Override
    public void LeerDatos() {
        super.LeerDatos();
        System.out.print("Carrera:");
        this.carrera=teclado.nextLine();
    } 
    
    @Override
    public  String getFuncion(){
        return "Mi función es impartir clases y coordinar la carrera  de "+carrera;
    }
    
    @Override
    public String MostrarDatos (){
        String mensaje="Soy profesor coordinador de la carrera " + carrera +" y me llamo  "+ getNombre()+", vivo en "+getDireccion()+", tengo "+getEdad()+" años, tengo el Título de " + getTitulo()+" y mi actividad es "+getActividad();
        return mensaje;
    }
    
}
