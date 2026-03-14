package co.unicauca.biblioteca.view;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;

import co.unicauca.biblioteca.controller.BookController;
import co.unicauca.biblioteca.core.events.LibraryEvent;
import co.unicauca.biblioteca.core.events.LibraryEventType;
import co.unicauca.biblioteca.core.events.LibraryObserver;

public class DashboardObserverView extends JPanel implements LibraryObserver {

    private JLabel lblTotal;
    private JLabel lblLastAction;
    private JLabel lblTime;

    private final BookController controller;

    public DashboardObserverView(BookController controller) {

        this.controller = controller;

        setLayout(new GridLayout(3,1));
        setBorder(BorderFactory.createTitledBorder("Dashboard Observer"));

        lblTotal = new JLabel("Total libros: 0");
        lblLastAction = new JLabel("Última acción: -");
        lblTime = new JLabel("Hora: -");

        add(lblTotal);
        add(lblLastAction);
        add(lblTime);

        updateTotal();
    }

    private void updateTotal() {
        lblTotal.setText("Total libros: " + controller.list().size());
    }

    @Override
    public void onEvent(LibraryEvent event) {

        if(event.getType() == LibraryEventType.BOOKS_CHANGED){

            updateTotal();

            lblLastAction.setText("Evento: " + event.getMessage());
            lblTime.setText("Hora: " + LocalDateTime.now());
        }
    }
}