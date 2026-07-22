package controlador;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import com.mycompany.practica.modelo.Pais; // Importación correcta según tu estructura de paquetes

public class PaisControlador {
    
    // CREAR 
    public void insertarPais(Pais p) {
        try {
            ConexionBDD conectar = new ConexionBDD();
            Connection conectado = (Connection) conectar.conectar();
            
            // No incluimos 'idPaises' ni 'estado' porque la BDD los asigna automáticamente
            String sentenciaSQL = "INSERT INTO paises(nombre, capital) VALUES (?, ?);";
            PreparedStatement ejecutar = conectado.prepareStatement(sentenciaSQL);
            
            ejecutar.setString(1, p.getNombre());
            ejecutar.setString(2, p.getCapital());
            
            int res = ejecutar.executeUpdate();
            if (res > 0) {
                JOptionPane.showMessageDialog(null, "¡País creado con éxito!");
            } else {
                JOptionPane.showMessageDialog(null, "No se pudo crear el país.");
            }
            
            ejecutar.close();
            conectado.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al insertar: " + e.getMessage());
        }
    }

    // LEER / MOSTRAR (SOLO ACTIVOS) 
    public void mostrarPaises() {
        try {
            ConexionBDD conectar = new ConexionBDD();
            Connection conectado = (Connection) conectar.conectar();
            
            // Filtramos para mostrar únicamente los que estén activos
            String sentenciaSQL = "SELECT idPaises, nombre, capital FROM paises WHERE estado = 'Activo';";
            PreparedStatement ejecutar = conectado.prepareStatement(sentenciaSQL);
            ResultSet resultado = ejecutar.executeQuery();
            
            StringBuilder listaPaises = new StringBuilder("=== PAÍSES ACTIVOS ===\n\n");
            boolean hayDatos = false;
            
            while (resultado.next()) {
                hayDatos = true;
                int id = resultado.getInt("idPaises");
                String nombre = resultado.getString("nombre");
                String capital = resultado.getString("capital");
                
                listaPaises.append("ID [").append(id).append("] -> ")
                           .append("País: ").append(nombre)
                           .append(" | Capital: ").append(capital).append("\n");
            }
            
            if (hayDatos) {
                JOptionPane.showMessageDialog(null, listaPaises.toString());
            } else {
                JOptionPane.showMessageDialog(null, "No hay países activos registrados.");
            }
            
            resultado.close();
            ejecutar.close();
            conectado.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al mostrar países.");
        }
    }

    // - ACTUALIZAR 
    public void actualizarPais(String nombreActual, String capitalActual, String nuevoNombre, String nuevaCapital) {
        
        if (nombreActual == null || nombreActual.isEmpty() || 
            capitalActual == null || capitalActual.isEmpty() || 
            nuevoNombre == null || nuevoNombre.isEmpty() || 
            nuevaCapital == null || nuevaCapital.isEmpty()) {
            
            JOptionPane.showMessageDialog(null, 
                    "Todos los campos son obligatorios para poder actualizar el país.", 
                    "Error de Validación", 
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            ConexionBDD conectar = new ConexionBDD();
            Connection conectado = (Connection) conectar.conectar();
            
            // Escudo de seguridad para evitar caídas del sistema
            if (conectado == null) {
                JOptionPane.showMessageDialog(null, 
                        "No se pudo conectar a la base de datos MySQL.", 
                        "Error de Conexión", 
                        JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Buscamos por Nombre y Capital actuales, actualizamos con los nuevos valores y lo activamos automáticamente
            String sentenciaSQL = "UPDATE paises SET nombre = ?, capital = ?, estado = 'Activo' WHERE nombre = ? AND capital = ?;";
            PreparedStatement ejecutar = conectado.prepareStatement(sentenciaSQL);
            
            ejecutar.setString(1, nuevoNombre);
            ejecutar.setString(2, nuevaCapital);
            ejecutar.setString(3, nombreActual);
            ejecutar.setString(4, capitalActual);
            
            int res = ejecutar.executeUpdate();
            if (res > 0) {
                JOptionPane.showMessageDialog(null, "¡País actualizado y habilitado con éxito!");
            } else {
                JOptionPane.showMessageDialog(null, 
                        "No se encontró coincidencia para el país '" + nombreActual + "' con la capital '" + capitalActual + "'.\nVerifique los datos ingresados.", 
                        "Sin Coincidencia", 
                        JOptionPane.WARNING_MESSAGE);
            }
            
            ejecutar.close();
            conectado.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar: " + e.getMessage());
        }
    }

    //  - ELIMINAR
    public void eliminarPais(String nombre, String capital) {
        // Validación simple sin trim().isEmpty()
        if (nombre == null || nombre.isEmpty() || capital == null || capital.isEmpty()) {
            JOptionPane.showMessageDialog(null, 
                    "El nombre del país y su capital no pueden estar vacíos.", 
                    "Error de Validación", 
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            ConexionBDD conectar = new ConexionBDD();
            Connection conectado = (Connection) conectar.conectar();
            
            // 1. ESCUDO DE SEGURIDAD: Si falló la conexión a MySQL, avisamos y evitamos el NullPointerException
            if (conectado == null) {
                JOptionPane.showMessageDialog(null, 
                        "No se pudo conectar a la base de datos MySQL.\nVerifique que su servidor MySQL esté encendido y las credenciales sean correctas.", 
                        "Error de Conexión Crítico", 
                        JOptionPane.ERROR_MESSAGE);
                return; // el método aquí para que no colapse
            }
            
            // Buscamos coincidencia exacta y nos aseguramos de que el país esté Activo
            String sentenciaSQL = "UPDATE paises SET estado = 'Inactivo' WHERE nombre = ? AND capital = ? AND estado = 'Activo';";
            PreparedStatement ejecutar = conectado.prepareStatement(sentenciaSQL);
            
            ejecutar.setString(1, nombre);
            ejecutar.setString(2, capital);
            
            int res = ejecutar.executeUpdate();
            
            // 2. EVALUAMOS EL RESULTADO
            if (res > 0) {
                JOptionPane.showMessageDialog(null, 
                        "¡Listo! El país '" + nombre + "' con capital '" + capital + "' ha sido inhabilitado correctamente.");
            } else {
                // AQUÍ ESTÁ TU MENSAJE PERSONALIZADO: Si res es 0, los datos están incorrectos o no existen
                JOptionPane.showMessageDialog(null, 
                        "Los datos ingresados son INCORRECTOS o no coinciden con ningún país activo en el sistema.\n\nPor favor, verifique que el nombre y la capital estén escritos exactamente igual que en la base de datos.", 
                        "Datos Incorrectos / Sin Coincidencia", 
                        JOptionPane.WARNING_MESSAGE);
            }
            
            ejecutar.close();
            conectado.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error SQL al inhabilitar el país: " + e.getMessage());
        }
    }
    public void habilitarPais(String nombre, String capital) {
        if (nombre == null || nombre.isEmpty() || capital == null || capital.isEmpty()) {
            JOptionPane.showMessageDialog(null, "El nombre y la capital no pueden estar vacíos.");
            return;
        }

        try {
            ConexionBDD conectar = new ConexionBDD();
            Connection conectado = (Connection) conectar.conectar();
            
            if (conectado == null) {
                JOptionPane.showMessageDialog(null, "Error de conexión a la base de datos.");
                return;
            }
            
            // Cambiamos el estado a 'Activo' donde coincida el nombre, la capital y esté 'Inactivo'
            String sentenciaSQL = "UPDATE paises SET estado = 'Activo' WHERE nombre = ? AND capital = ? AND estado = 'Inactivo';";
            PreparedStatement ejecutar = conectado.prepareStatement(sentenciaSQL);
            
            ejecutar.setString(1, nombre);
            ejecutar.setString(2, capital);
            
            int res = ejecutar.executeUpdate();
            if (res > 0) {
                JOptionPane.showMessageDialog(null, "¡El país '" + nombre + "' ha sido reactivado con éxito!");
            } else {
                JOptionPane.showMessageDialog(null, 
                        "No se encontró ningún país inactivo con esos datos o ya se encuentra activo.", 
                        "No se pudo habilitar", 
                        JOptionPane.WARNING_MESSAGE);
            }
            
            ejecutar.close();
            conectado.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al habilitar: " + e.getMessage());
        }
    }
}