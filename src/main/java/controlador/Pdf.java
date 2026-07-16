package controlador;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author Usuario
 */
public class Pdf {

    public void reportePaises() {
        // 1. Creamos el documento con tamaño A4
        Document documento = new Document(PageSize.A4);

        try {
            // 2. Definimos el nombre del archivo PDF que se creará en la carpeta del proyecto
            PdfWriter.getInstance(documento, new FileOutputStream("Reporte_Lista_Paises.pdf"));
            
            documento.open();
            documento.setMargins(50, 50, 50, 50);

            // 3. Configuración de Fuentes (Estilos y Tamaños)
            Font fuenteTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 24, BaseColor.BLUE);
            Font fuenteSubtitulo = FontFactory.getFont(FontFactory.HELVETICA_OBLIQUE, 11, BaseColor.GRAY);
            Font fuenteContenido = FontFactory.getFont(FontFactory.HELVETICA, 13, BaseColor.DARK_GRAY);

            // 4. Agregar el Título Grande e Informativo
            Paragraph titulo = new Paragraph("Lista Pais", fuenteTitulo);
            titulo.setAlignment(Element.ALIGN_CENTER);
            titulo.setSpacingAfter(5);
            documento.add(titulo);

            // Subtítulo descriptivo para darle un toque profesional
            Paragraph subtitulo = new Paragraph("Reporte oficial de países y sus respectivas capitales\n\n", fuenteSubtitulo);
            subtitulo.setAlignment(Element.ALIGN_CENTER);
            subtitulo.setSpacingAfter(20);
            documento.add(subtitulo);

            // 5. Conexión a la base de datos (tabla 'paises')
            ConexionBDD conectar = new ConexionBDD();
            Connection conectado = (Connection) conectar.conectar();
            
            String sentenciaSQL = "SELECT nombre, capital FROM paises;";
            PreparedStatement ejecutar = conectado.prepareStatement(sentenciaSQL);
            ResultSet resultado = ejecutar.executeQuery();

            // 6. Recorrer la base de datos y agregar la descripción al PDF
            int contador = 1;
            while (resultado.next()) {
                String nombre = resultado.getString("nombre");
                String capital = resultado.getString("capital");

                // Creamos la descripción de cada país con un formato limpio
                String textoDescripcion = contador + ". País: " + nombre + "   —   Capital: " + capital;
                Paragraph linea = new Paragraph(textoDescripcion, fuenteContenido);
                linea.setSpacingAfter(12); // Espacio entre cada país
                
                documento.add(linea);
                contador++;
            }

            // 7. Cerrar conexiones de base de datos y el documento PDF
            resultado.close();
            ejecutar.close();
            conectado.close();
            documento.close();

            // Notificación de éxito
            JOptionPane.showMessageDialog(null, "¡PDF 'Reporte_Lista_Paises.pdf' generado con éxito!");

        } catch (DocumentException | IOException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al generar el reporte PDF: " + e.getMessage());
            System.out.println("--------------- Error PDF: " + e);
        }
    }
}