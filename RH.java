/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package miejemplopersona;

import java.util.ArrayList;

/**
 *
 * @author Fernando
 */
public class RH {
    private ArrayList<MiObjeto> listObj;
    private ArrayList<Persona> listPersonas;
    private ArrayList<Estudiante> listEstudiantes;
    private ArrayList<EstudianteI> listEstudiantesI;
    private ArrayList<Profesor> listProfesores;
    private ArrayList<ProfesorCoordinador> listProfesoresC;
    //Posibles aributos
    //encargado de RH
    public RH() {
        super();
        listObj=new ArrayList();
        listPersonas=new ArrayList();
        listEstudiantes=new ArrayList();
        listEstudiantesI=new ArrayList();
        listProfesores=new ArrayList();
        listProfesoresC=new ArrayList();
    }
    
    public int getCantidadPersonal(){
        return listObj.size();
    }
    
    public void contratarPersonal( Persona aPersona){
        listPersonas.add(aPersona);
        listObj.add(aPersona);    
    }
    
    public void contratarProfesor( Profesor aProfesor){
        listProfesores.add(aProfesor);
        listObj.add(aProfesor);    
    }

    public void contratarProfesorCoor( ProfesorCoordinador aProfesorCoor){
        listProfesoresC.add(aProfesorCoor);
        listObj.add(aProfesorCoor);    
    }
    
    public void matricularEstudianteI( EstudianteI aEstudianteI){
        listEstudiantesI.add(aEstudianteI);
        listObj.add(aEstudianteI);
    }
    
    public void matricularEstudiante( Estudiante aEstudiante){
        listEstudiantes.add(aEstudiante);
        listObj.add(aEstudiante);
    }
    
    public void mostrarPersonal(){
        // uso de For mejorado
        //for (Persona pers:listPersonas){
        //    pers.MostrarDatos();
        //}
        System.out.println("\nLista de Datos de las personas");
        for (int i = 0; i < listPersonas.size(); i++) {
            System.out.println(listPersonas.get(i).MostrarDatos());
        }
    }
        
    public void mostrarEstudiantes(){
        System.out.println("\nLista de Datos de los Estudiantes");
        for (int i = 0; i < listEstudiantes.size(); i++) {
            System.out.println(listEstudiantes.get(i).MostrarDatos());
        }
    }
    public void mostrarEstudiantesI(){
        System.out.println("\nLista de Datos de los Estudiantes Internacionales");
        for (int i = 0; i < listEstudiantesI.size(); i++) {
            System.out.println(listEstudiantesI.get(i).MostrarDatos());
        }
    }
    
    public void mostrarProfesores(){
        System.out.println("\nLista de Datos de los Profesores");
        for (int i = 0; i < listProfesores.size(); i++) {
            System.out.println(listProfesores.get(i).MostrarDatos());
        } 
    }
    
    public void mostrarCordinadores(){
        System.out.println("\nLista de Datos de los Coordinadores");
        for (int i = 0; i < listProfesoresC.size(); i++) {
            System.out.println(listProfesoresC.get(i).MostrarDatos());
        }
    }
    
    public void mostrarTodos(){
        System.out.println("\nLista de Todas las Personas");
        for (int i = 0; i < listObj.size(); i++) {
            System.out.println(listObj.get(i).MostrarDatos());
        }
    }
    public ArrayList<Persona> getListPersonas() {
    return listPersonas;
}

}
