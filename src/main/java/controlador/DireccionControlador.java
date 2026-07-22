package controlador;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;

public class DireccionControlador {

    //  C - CREAR / INSERTAR DIRECCIÓN 
    public void insertarDireccion(String calle, String ciudad, int codigoPostal, String nombrePais) {
        // Validación simple de campos vacíos sin trim()
        if (calle == null || calle.isEmpty() || 
            ciudad == null || ciudad.isEmpty() || 
            nombrePais == null || nombrePais.isEmpty()) {
            
            JOptionPane.showMessageDialog(null, 
                    "Debe completar todos los campos obligatorios.", 
                    "Error de Validación", 
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            ConexionBDD conectar = new ConexionBDD();
            Connection conectado = (Connection) conectar.conectar();

            // ESCUDO DE SEGURIDAD: Evita el NullPointerException si la BDD falla
            if (conectado == null) {
                JOptionPane.showMessageDialog(null, 
                        "No se pudo conectar a la base de datos MySQL.", 
                        "Error de Conexión", 
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Subconsulta SQL: Busca el idPaises activo correspondiente al nombre seleccionado
            String sentenciaSQL = "INSERT INTO direcciones (calle, ciudad, codigoPostal, idPaises, estado) " +
                                  "VALUES (?, ?, ?, (SELECT idPaises FROM paises WHERE nombre = ? AND estado = 'Activo' LIMIT 1), 'Activo');";

            PreparedStatement ejecutar = conectado.prepareStatement(sentenciaSQL);
            ejecutar.setString(1, calle);
            ejecutar.setString(2, ciudad);
            ejecutar.setInt(3, codigoPostal);
            ejecutar.setString(4, nombrePais);

            int res = ejecutar.executeUpdate();
            if (res > 0) {
                JOptionPane.showMessageDialog(null, "¡Dirección registrada con éxito!");
            } else {
                JOptionPane.showMessageDialog(null, 
                        "No se pudo registrar la dirección. Verifique que el país seleccionado esté activo.", 
                        "Error al Insertar", 
                        JOptionPane.WARNING_MESSAGE);
            }

            ejecutar.close();
            conectado.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error SQL al insertar dirección: " + e.getMessage());
        }
    }

    //  R - LEER / MOSTRAR DIRECCIONES ACTIVAS 
    public void mostrarDirecciones() {
        try {
            ConexionBDD conectar = new ConexionBDD();
            Connection conectado = (Connection) conectar.conectar();

            if (conectado == null) {
                JOptionPane.showMessageDialog(null, 
                        "No se pudo conectar a la base de datos MySQL.", 
                        "Error de Conexión", 
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Consulta con INNER JOIN para obtener el nombre del País en lugar del ID
            String sentenciaSQL = "SELECT d.idDireccion, d.calle, d.ciudad, d.codigoPostal, p.nombre AS pais_nombre, d.estado " +
                                  "FROM direcciones d " +
                                  "INNER JOIN paises p ON d.idPaises = p.idPaises " +
                                  "WHERE d.estado = 'Activo';";

            PreparedStatement ejecutar = conectado.prepareStatement(sentenciaSQL);
            ResultSet res = ejecutar.executeQuery();

            StringBuilder reporte = new StringBuilder();
            reporte.append("=== LISTA DE DIRECCIONES ACTIVAS ===\n\n");
            
            boolean hayRegistros = false;
            while (res.next()) {
                hayRegistros = true;
                reporte.append("ID: ").append(res.getInt("idDireccion")).append("\n")
                       .append("Calle: ").append(res.getString("calle")).append("\n")
                       .append("Ciudad: ").append(res.getString("ciudad")).append("\n")
                       .append("Código Postal: ").append(res.getInt("codigoPostal")).append("\n")
                       .append("País: ").append(res.getString("pais_nombre")).append("\n")
                       .append("Estado: ").append(res.getString("estado")).append("\n")
                       .append("-----------------------------------\n");
            }

            if (!hayRegistros) {
                JOptionPane.showMessageDialog(null, "No hay direcciones activas registradas.", "Información", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, reporte.toString(), "Reporte de Direcciones", JOptionPane.INFORMATION_MESSAGE);
            }

            res.close();
            ejecutar.close();
            conectado.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error SQL al mostrar direcciones: " + e.getMessage());
        }
    }

    // ACTUALIZAR (SIN ID - AUTO HABILITACIÓN) 
    public void actualizarDireccion(String calleActual, String ciudadActual, String nuevaCalle, String nuevaCiudad, int nuevoCodPostal, String nuevoPais) {
        if (calleActual == null || calleActual.isEmpty() || 
            ciudadActual == null || ciudadActual.isEmpty() || 
            nuevaCalle == null || nuevaCalle.isEmpty() || 
            nuevaCiudad == null || nuevaCiudad.isEmpty() || 
            nuevoPais == null || nuevoPais.isEmpty()) {
            
            JOptionPane.showMessageDialog(null, "Todos los campos de texto son obligatorios.");
            return;
        }

        try {
            ConexionBDD conectar = new ConexionBDD();
            Connection conectado = (Connection) conectar.conectar();

            if (conectado == null) {
                JOptionPane.showMessageDialog(null, "No se pudo conectar a la base de datos.");
                return;
            }

            // Actualiza datos y restablece 'estado = Activo' automáticamente
            String sentenciaSQL = "UPDATE direcciones SET calle = ?, ciudad = ?, codigoPostal = ?, " +
                                  "idPaises = (SELECT idPaises FROM paises WHERE nombre = ? LIMIT 1), " +
                                  "estado = 'Activo' " +
                                  "WHERE calle = ? AND ciudad = ?;";

            PreparedStatement ejecutar = conectado.prepareStatement(sentenciaSQL);
            ejecutar.setString(1, nuevaCalle);
            ejecutar.setString(2, nuevaCiudad);
            ejecutar.setInt(3, nuevoCodPostal);
            ejecutar.setString(4, nuevoPais);
            ejecutar.setString(5, calleActual);
            ejecutar.setString(6, ciudadActual);

            int res = ejecutar.executeUpdate();
            if (res > 0) {
                JOptionPane.showMessageDialog(null, "¡Dirección actualizada y habilitada con éxito!");
            } else {
                JOptionPane.showMessageDialog(null, 
                        "No se encontró ninguna dirección en '" + calleActual + ", " + ciudadActual + "'.", 
                        "Datos Incorrectos / Sin Coincidencia", 
                        JOptionPane.WARNING_MESSAGE);
            }

            ejecutar.close();
            conectado.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error SQL al actualizar: " + e.getMessage());
        }
    }

    // ==================== D - INHABILITAR (SOFT DELETE BY CALLE Y CIUDAD) ====================
    public void eliminarDireccion(String calle, String ciudad) {
        if (calle == null || calle.isEmpty() || ciudad == null || ciudad.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Debe proporcionar la calle y la ciudad para inhabilitar.");
            return;
        }

        try {
            ConexionBDD conectar = new ConexionBDD();
            Connection conectado = (Connection) conectar.conectar();

            if (conectado == null) {
                JOptionPane.showMessageDialog(null, "No se pudo conectar a la base de datos.");
                return;
            }

            String sentenciaSQL = "UPDATE direcciones SET estado = 'Inactivo' WHERE calle = ? AND ciudad = ? AND estado = 'Activo';";
            PreparedStatement ejecutar = conectado.prepareStatement(sentenciaSQL);
            ejecutar.setString(1, calle);
            ejecutar.setString(2, ciudad);

            int res = ejecutar.executeUpdate();
            if (res > 0) {
                JOptionPane.showMessageDialog(null, "¡La dirección en '" + calle + ", " + ciudad + "' ha sido inhabilitada!");
            } else {
                JOptionPane.showMessageDialog(null, 
                        "Los datos ingresados son INCORRECTOS o la dirección no se encuentra activa.", 
                        "Datos Incorrectos", 
                        JOptionPane.WARNING_MESSAGE);
            }

            ejecutar.close();
            conectado.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error SQL al inhabilitar dirección: " + e.getMessage());
        }
    }

    // CARGAR JCOMBOBOX DE PAÍSES ACTIVOS 
    public void cargarComboPaises(JComboBox<String> combo) {
        combo.removeAllItems();
        combo.addItem("-- Seleccione un País --");

        try {
            ConexionBDD conectar = new ConexionBDD();
            Connection conectado = (Connection) conectar.conectar();

            if (conectado == null) return;

            String sentenciaSQL = "SELECT nombre FROM paises WHERE estado = 'Activo' ORDER BY nombre ASC;";
            PreparedStatement ejecutar = conectado.prepareStatement(sentenciaSQL);
            ResultSet res = ejecutar.executeQuery();

            while (res.next()) {
                combo.addItem(res.getString("nombre"));
            }

            res.close();
            ejecutar.close();
            conectado.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar la lista de países: " + e.getMessage());
        }
    }
}