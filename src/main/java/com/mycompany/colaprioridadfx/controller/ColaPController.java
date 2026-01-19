package com.mycompany.colaprioridadfx.controller;

import com.mycompany.colaprioridadfx.model.Cola;
import com.mycompany.colaprioridadfx.model.Nodo;
import com.mycompany.colaprioridadfx.view.CanvaColaP;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;

import java.util.ArrayList;
import java.util.List;

public class ColaPController {

    @FXML private TextField txtDato;
    @FXML private TextField txtPrioridad;
    @FXML private Label lblEstado;
    @FXML private StackPane canvasPane;

    private Cola cola;
    private CanvaColaP canvas;

    @FXML
    public void initialize() {
        cola = new Cola();
        canvas = new CanvaColaP();
        canvasPane.getChildren().add(canvas);
        refreshCanvas();
    }

    @FXML
    private void encolar() {
        String dato = txtDato.getText();
        int prioridad;

        try {
            prioridad = Integer.parseInt(txtPrioridad.getText());
        } catch (NumberFormatException e) {
            lblEstado.setText("Prioridad inválida");
            return;
        }

        if (!dato.isEmpty()) {
            cola.encolar(dato, prioridad);
            lblEstado.setText("Elemento encolado");
            refreshCanvas();
        }

        txtDato.clear();
        txtPrioridad.clear();
    }

    @FXML
    private void desencolar() {
        if (cola.isEmpty()) {
            lblEstado.setText("Cola vacía");
            return;
        }
        lblEstado.setText(cola.desencolar());
        refreshCanvas();
    }

    @FXML
    private void mostrarPeek() {
        if (cola.isEmpty()) {
            lblEstado.setText("Cola vacía");
        } else {
            lblEstado.setText("Frente: " + cola.peek());
        }
    }

    @FXML
    private void mostrarIsEmpty() {
        lblEstado.setText(cola.isEmpty() ? "Cola vacía" : "Cola con elementos");
    }

    private void refreshCanvas() {
        canvas.setValues(obtenerNodos());
        canvas.render();
    }

    private List<Nodo> obtenerNodos() {
        List<Nodo> lista = new ArrayList<>();
        Nodo actual = cola.getFrente();
        while (actual != null) {
            lista.add(actual);
            actual = actual.siguiente;
        }
        return lista;
    }
}
