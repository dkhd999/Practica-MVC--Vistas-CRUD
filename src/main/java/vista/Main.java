/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import com.mycompany.practica.modelo.Direccion;
import com.mycompany.practica.modelo.Estudiante;
import com.mycompany.practica.modelo.Pais;
import com.mycompany.practica.modelo.Persona;
import controlador.ConexionBDD;
import controlador.PaisControlador;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author hp
 */
public class Main {
    public static void main(String[] args) {
//        
//        //OBJETO PAIS
//        Pais p=new Pais();
////        p.setNombre(JOptionPane.showInputDialog
////        ("Ingrese el nombre del País"));
////        p.setCapital(JOptionPane.showInputDialog
////        ("Ingrese el nombre de la Capital"));
////        
//       PaisControlador pc=new PaisControlador();
////        pc.insertarPais(p);
//        ArrayList<String[]>paises= pc.obtenerPaises();
//        Object[] nombrePaises=new Object[paises.size()];
//        
//            for (int i = 0; i <paises.size(); i++) {
//                nombrePaises[i]=paises.get(i)[1];
//                System.out.println("-------"+paises.get(1)[2]);
//                          
//        }
//       JOptionPane.showInputDialog(
//                null, 
//                "Selecciona tu país de residencia:", 
//                "Lista Desplegable", 
//                JOptionPane.QUESTION_MESSAGE, 
//                null, 
//                nombrePaises, 
//                nombrePaises[10]); // El último valor es la opción seleccionada por defecto

//        
//        //OBJETO O INSTANCIA DE DIRECCION
//        Direccion d=new Direccion();
//        d.setCalle("Bolívar");
//        d.setCiudad("Ibarra");
//        d.setCodigoPostal(100100);
//        d.setPais(p);
//        System.out.println(d.toString());
        
        
        // ESTUDIANTE
        
//        Estudiante e=new Estudiante();
//        e.setNombre(JOptionPane.showInputDialog("Ingrese sus Nombres"));
//        e.setApellidos(JOptionPane.showInputDialog("Ingrese sus Apellidos"));
//        e.setCedula(Integer.parseInt(JOptionPane.showInputDialog
//        ("Ingrese su # de Cédula")));
//        Direccion dir=new Direccion();
//        dir.setCalle(JOptionPane.showInputDialog("Ingrese su dirección"));
//        dir.setCiudad(JOptionPane.showInputDialog("Ingrese la Ciudad en la Reside"));
//        dir.setCodigoPostal(Integer.parseInt(JOptionPane.showInputDialog("Ingrese el código postal")));
//        dir.setPais(p);
//        e.setDireccion(dir);
//        JOptionPane.showMessageDialog(null, e.toString());
//        System.out.println(e.toString());
        
        
        //TESTING DE LA CONEXIÓN
//        ConexionBDD prueba=new ConexionBDD();
//        prueba.conectar();
//        //OBJETO TRADICIONAL
//        
//        Persona pablo=new Persona();
//        pablo.identificacion();
        
        //UPCASTING : CREAR UN OBJETO (PADRE)
        //USANDO LOS CONSTRUCTOR SU (HIJO) O SUBCLASE
        Persona maria=new Estudiante();
        maria.setNombre("María");
        maria.setApellidos("Correa");
        maria.setCedula(1002003001);
        
        
        //DOWNCASTING
        //Transformar o cambiar el tipo de Objeto
        //del Padre al Hijo conservando sus comportamientos
        Estudiante eMaria=(Estudiante)maria;
        eMaria.setIdEstudiante(100);
        System.out.println(eMaria.getIdEstudiante()+"\n"+eMaria.getNombre()+" "+eMaria.getApellidos()+eMaria.getCedula());
        
    }
    
}
