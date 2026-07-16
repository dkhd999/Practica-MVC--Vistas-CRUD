package vista;

import com.mycompany.practica.modelo.Pais;
import controlador.PaisControlador;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        
        PaisControlador pc = new PaisControlador();
        
        String[] opciones = { "1. Ingresar", "2. Mostrar Activos", "3. Actualizar", "4. Inhabilitar (Eliminar)", "5. Salir" };
        boolean continuar = true;
        
        while (continuar) {
            int seleccion = JOptionPane.showOptionDialog(
                    null,
                    "Seleccione una operación para la tabla Paises (Eliminación Lógica):",
                    "CRUD Mejorado - Gestión de Países",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            switch (seleccion) {
                case 0: // C - CREAR
                    String nombre = JOptionPane.showInputDialog("Ingrese el nombre del País:");
                    String capital = JOptionPane.showInputDialog("Ingrese la Capital:");
                    
                    if (nombre != null && capital != null && !nombre.isEmpty() && !capital.isEmpty()) {
                        Pais p = new Pais();
                        p.setNombre(nombre);
                        p.setCapital(capital);
                        pc.insertarPais(p);
                    } else {
                        JOptionPane.showMessageDialog(null, 
                                "No se puede crear el país: Debe completar obligatoriamente el Nombre y la Capital.", 
                                "Datos incompletos o vacíos", 
                                JOptionPane.WARNING_MESSAGE);
                    }
                    break;

                case 1: // R - LEER
                    pc.mostrarPaises();
                    break;

                case 2: // U - ACTUALIZAR
                    int idAct = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el ID del país a modificar:"));
                    String nombreActual = JOptionPane.showInputDialog("Ingrese el NOMBRE ACTUAL del país (para verificar):");
                    String nuevoNombre = JOptionPane.showInputDialog("Ingrese el NUEVO nombre del país:");
                    String nuevaCapital = JOptionPane.showInputDialog("Ingrese la NUEVA capital:");
                    
                    if (nombreActual != null && nuevoNombre != null && nuevaCapital != null 
                            && !nombreActual.isEmpty() && !nuevoNombre.isEmpty() && !nuevaCapital.isEmpty()) {
                        pc.actualizarPais(idAct, nombreActual, nuevoNombre, nuevaCapital);
                    } else {
                        JOptionPane.showMessageDialog(null, "Error: No puede dejar los campos de texto vacíos al actualizar.", "Datos inválidos", JOptionPane.WARNING_MESSAGE);
                    }
                    break;

                case 3: // D - INHABILITAR 
                    String nombreEli = JOptionPane.showInputDialog("Ingrese el NOMBRE del país que desea INHABILITAR:");
                    if (nombreEli == null || nombreEli.isEmpty()) {
                        break;
                    }
                    
                    String capitalEli = JOptionPane.showInputDialog("Ingrese la CAPITAL de '" + nombreEli + "' para confirmar coincidencia:");
                    if (capitalEli == null || capitalEli.isEmpty()) {
                        break;
                    }
                    
                    int confirmar = JOptionPane.showConfirmDialog(null, 
                            "¿Está seguro de que desea inhabilitar (ocultar) el país '" + nombreEli + "' con capital '" + capitalEli + "'?", 
                            "Confirmar Inhabilitación", JOptionPane.YES_NO_OPTION);
                    
                    if (confirmar == JOptionPane.YES_OPTION) {
                        
                        pc.eliminarPais(nombreEli, capitalEli);
                    }
                    break;

                case 4: // SALIR
                case JOptionPane.CLOSED_OPTION: 
                    continuar = false;
                    JOptionPane.showMessageDialog(null, "¡Sistema cerrado con éxito!");
                    break;
            }
        }
    }
}
//public class Main {
//    public static void main(String[] args) {
////        
////        //OBJETO PAIS
////        Pais p=new Pais();
//////        p.setNombre(JOptionPane.showInputDialog
//////        ("Ingrese el nombre del País"));
//////        p.setCapital(JOptionPane.showInputDialog
//////        ("Ingrese el nombre de la Capital"));
//////        
////       PaisControlador pc=new PaisControlador();
//////        pc.insertarPais(p);
//        ArrayList<String[]>paises= pc.obtenerPaises();
////        Object[] nombrePaises=new Object[paises.size()];
////        
//            for (int i = 0; i <paises.size(); i++) {
//                nombrePaises[i]=paises.get(i)[1];
////                System.out.println("-------"+paises.get(1)[2]);
////                          
////        }
////       JOptionPane.showInputDialog(
////                null, 
////                "Selecciona tu país de residencia:", 
////                "Lista Desplegable", 
////                JOptionPane.QUESTION_MESSAGE, 
////                null, 
////                nombrePaises, 
////                nombrePaises[10]); // El último valor es la opción seleccionada por defecto
//
////        
////        //OBJETO O INSTANCIA DE DIRECCION
////        Direccion d=new Direccion();
////        d.setCalle("Bolívar");
////        d.setCiudad("Ibarra");
////        d.setCodigoPostal(100100);
////        d.setPais(p);
////        System.out.println(d.toString());
//        
//        
//        // ESTUDIANTE
//        
////        Estudiante e=new Estudiante();
////        e.setNombre(JOptionPane.showInputDialog("Ingrese sus Nombres"));
////        e.setApellidos(JOptionPane.showInputDialog("Ingrese sus Apellidos"));
////        e.setCedula(Integer.parseInt(JOptionPane.showInputDialog
////        ("Ingrese su # de Cédula")));
////        Direccion dir=new Direccion();
////        dir.setCalle(JOptionPane.showInputDialog("Ingrese su dirección"));
////        dir.setCiudad(JOptionPane.showInputDialog("Ingrese la Ciudad en la Reside"));
////        dir.setCodigoPostal(Integer.parseInt(JOptionPane.showInputDialog("Ingrese el código postal")));
////        dir.setPais(p);
////        e.setDireccion(dir);
////        JOptionPane.showMessageDialog(null, e.toString());
////        System.out.println(e.toString());
//        
//        
//        //TESTING DE LA CONEXIÓN
////        ConexionBDD prueba=new ConexionBDD();
////        prueba.conectar();
////        //OBJETO TRADICIONAL
////        
////        Persona pablo=new Persona();
////        pablo.identificacion();
//        
//        //UPCASTING : CREAR UN OBJETO (PADRE)
//        //USANDO LOS CONSTRUCTOR SU (HIJO) O SUBCLASE
//        Persona maria=new Estudiante();
//        maria.setNombre("María");
//        maria.setApellidos("Correa");
//        maria.setCedula(1002003001);
//        
//        
//        //DOWNCASTING
//        //Transformar o cambiar el tipo de Objeto
//        //del Padre al Hijo conservando sus comportamientos
//        Estudiante eMaria=(Estudiante)maria;
//        eMaria.setIdEstudiante(100);
//        System.out.println(eMaria.getIdEstudiante()+"\n"+eMaria.getNombre()+" "+eMaria.getApellidos()+eMaria.getCedula());
//        
//    }
//    
//}