package co.unicauca.biblioteca.plugins.report.simple;

import co.unicauca.biblioteca.core.kernel.Plugin;
import co.unicauca.biblioteca.core.kernel.PluginContext;
import co.unicauca.biblioteca.core.spi.ReportProvider;
import co.unicauca.biblioteca.model.entity.Book;

import java.io.File;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.util.List;

public class HtmlReportPlugin implements Plugin, ReportProvider {

    @Override
    public String id() {
        return "html-report";
    }

    @Override
    public void start(PluginContext context) {
        context.services().registerReportProvider(this);
    }

    @Override
    public String name() {
        return "HTML Report";
    }

    @Override
    public File generateReport(List<Book> books) throws Exception {

        File folder = new File("reports");
        if (!folder.exists()) {
            folder.mkdirs();
        }

        String fileName = "reports/reporte_biblioteca_" + System.currentTimeMillis() + ".html";
        File file = new File(fileName);

        FileWriter writer = new FileWriter(file);

        writer.write("<html><body>");
        writer.write("<h1>Reporte Biblioteca</h1>");
        writer.write("<p>Fecha: " + LocalDateTime.now() + "</p>");

        writer.write("<table border='1'>");
        writer.write("<tr><th>Titulo</th><th>Autor</th><th>ISBN</th><th>Reservas</th></tr>");

        for (Book b : books) {
            writer.write("<tr>");
            writer.write("<td>" + b.getTitle() + "</td>");
            writer.write("<td>" + b.getAuthor() + "</td>");
            writer.write("<td>" + b.getIsbn() + "</td>");
            writer.write("<td>" + b.getReservations() + "</td>");
            writer.write("</tr>");
        }

        writer.write("</table>");
        writer.write("</body></html>");

        writer.close();

        return file;
    }
}