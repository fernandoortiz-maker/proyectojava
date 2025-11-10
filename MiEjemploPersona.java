/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package miejemplopersona;
import java.util.ArrayList;
import java.util.Scanner;


/**
 *
 * @author Fernando
 */
public class MiEjemploPersona {
    static Scanner teclado=new Scanner(System.in);
        /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //MiObjeto[] listaPersonas =new MiObjeto[20];
        RH RH1= new RH();
        /*ArrayList<MiObjeto> listObj=new ArrayList();
        ArrayList<Persona> listPersonas=new ArrayList();
        ArrayList<Estudiante> listEstudiantes=new ArrayList();
        ArrayList<EstudianteInternacional> listEstudiantesI=new ArrayList();
        ArrayList<Profesor> listProfesores=new ArrayList();
        ArrayList<ProfesorCoordinador> listProfesoresC=new ArrayList();*/
        int opc;
        
        do{
            System.out.println("\n***********MENU DE OPCIONES*****************");
            System.out.println("1-Adicionar una Persona");
            System.out.println("2-Adicionar un Estudiante");
            System.out.println("3-Adicionar un Estudiante Internacional");
            System.out.println("4-Adicionar un Profesor");
            System.out.println("5-Adicionar un Coordinador");
            System.out.println("6-Mostrar lista de Personal");
            System.out.println("7-Mostrar lista de Estudiantes");
            System.out.println("8-Mostrar lista de Estudiantes Internacionales");
            System.out.println("9-Mostrar lista de Profesores");
            System.out.println("10-Mostrar lista de Cordinadores");
            System.out.println("11-Mostrar lista de Todos");
            System.out.println("0-Terminar");
            System.out.print("\nSeleccione una opción: ");
            opc=teclado.nextInt();
            teclado.nextLine();
            switch(opc){
                case 0:
                    System.out.println("\nMuchas Gracias por usar el programa");
                    break;
                case 1:
                    System.out.println("\nDatos de la Persona");
                    Persona persona1 = new Persona();
                    persona1.LeerDatos();
                    RH1.contratarPersonal(persona1);
                    break;
                case 2:
                    System.out.println("\nDatos del Estudiante");
                    Estudiante estudiante1 = new Estudiante();
                    estudiante1.LeerDatos();
                    RH1.matricularEstudiante(estudiante1);
                    break;
                case 3:
                    System.out.println("\nDatos del Estudiante Internacional");        
                    EstudianteI estudianteI1= new EstudianteI();
                    estudianteI1.LeerDatos();
                    RH1.matricularEstudianteI(estudianteI1);
                    break;
                case 4:
                    System.out.println("\nDatos del Profesor");     
                    Profesor profesor1 = new Profesor();
                    profesor1.LeerDatos();
                    RH1.contratarProfesor(profesor1);
                    break;
                case 5:
                    System.out.println("\nDatos del Coordinador");     
                    ProfesorCoordinador profesorC1 = new ProfesorCoordinador();
                    profesorC1.LeerDatos();
                    RH1.contratarProfesorCoor(profesorC1);
                    break;
                case 6:
                    RH1.mostrarPersonal();
                    break;
                case 7:
                    RH1.mostrarEstudiantes();
                    break;
                case 8:
                    RH1.mostrarEstudiantesI();
                    break;
                case 9:
                    RH1.mostrarProfesores();
                    break;
                case 10:
                    RH1.mostrarCordinadores();
                    break;
                case 11:
                    RH1.mostrarTodos();
                    break;
                default:                        
                    System.out.println("Opción Incorrecta");                    
            }
        }while(opc!=0);
    }    
}
