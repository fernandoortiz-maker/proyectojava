/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package miejemplopersona;

/**
 *
 * @author Fernando
 */
public abstract class MiObjeto {
    //protected static int validar;
    protected static int codigo; //IMPLEMENTAR TODO LO RELACIONADO CON EL CÓDIGO ÚNICO.
    // iMPLEMENTAR UNA LISTA EN LA CLASE PRINCIPAL CON TODOS LOS OBJETOS Y VALIDAR QUE EL CÓDIGO NO EXISTA
    
    public abstract String getFuncion();
    public abstract String MostrarDatos(); 
    public abstract void LeerDatos();
    public MiObjeto(){
        codigo+=1;
    }
}
