package co.unicauca.biblioteca.plugins.report.simple;

import co.unicauca.biblioteca.core.kernel.Plugin;
import co.unicauca.biblioteca.core.kernel.PluginContext;
import co.unicauca.biblioteca.core.spi.ReportProvider;
import co.unicauca.biblioteca.model.entity.Book;

import java.io.File;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Plugin (Microkernel) - Reporte HTML.
 */
public class SimpleTxtReportPlugin implements Plugin, ReportProvider {

    @Override
    public String id() {
        return "html-report";
    }

    @Override
    public void start(PluginContext context) {
        context.services().registerReportProvider(this);

        context.eventBus().publish(new co.unicauca.biblioteca.core.events.LibraryEvent(
            co.unicauca.biblioteca.core.events.LibraryEventType.STATUS_MESSAGE,
            "Plugin activado: " + name()
        ));
    }

    @Override
    public String name() {
        return "HTML Report";
    }

    @Override
    public File generateReport(List<Book> books) {

        try {

            File folder = new File("reports");

            if (!folder.exists()) {
                folder.mkdirs();
            }

            String fileName = "reports/reporte_biblioteca_" 
                    + System.currentTimeMillis() + ".html";

            File file = new File(fileName);

            FileWriter writer = new FileWriter(file);

            writer.write("<html>");
            writer.write("<head><title>Reporte Biblioteca</title></head>");
            writer.write("<body>");

            writer.write("<h1>Reporte de Biblioteca</h1>");
            writer.write("<p>Fecha de generación: " + LocalDateTime.now() + "</p>");

            writer.write("<table border='1'>");

            writer.write("<tr>");
            writer.write("<th>Titulo</th>");
            writer.write("<th>Autor</th>");
            writer.write("<th>ISBN</th>");
            writer.write("<th>Reservas</th>");
            writer.write("</tr>");

            for (Book b : books) {

                writer.write("<tr>");
                writer.write("<td>" + b.getTitle() + "</td>");
                writer.write("<td>" + b.getAuthor() + "</td>");
                writer.write("<td>" + b.getIsbn() + "</td>");
                writer.write("<td>" + b.getReservations() + "</td>");
                writer.write("</tr>");
            }

            writer.write("</table>");
            writer.write("</body>");
            writer.write("</html>");

            writer.close();

            return file;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}