package es.instituto.ejercicio8;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class EjemploGUI extends Application {

	private Button boton1, boton2;
	private Label etiqueta1;
	private TextArea textArea1;

	@Override
	public void start(Stage stage) {
		// Pane = equivalente a setLayout(null): posicionamiento absoluto
		Pane root = new Pane();

		// Botones
		boton1 = new Button("Hola");
		boton1.setLayoutX(100);
		boton1.setLayoutY(50);
		boton1.setPrefSize(200, 30);
		boton1.setOnAction(e -> {
			etiqueta1.setText("Has pulsado el botón HOLA");
			textArea1.setText("Hola");
		});

		boton2 = new Button("Adiós");
		boton2.setLayoutX(100);
		boton2.setLayoutY(100);
		boton2.setPrefSize(200, 30);
		boton2.setOnAction(e -> {
			etiqueta1.setText("Has pulsado el botón ADIÓS");
			textArea1.setText("Adiós");
		});

		// Mensaje
		textArea1 = new TextArea("");
		textArea1.setLayoutX(150);
		textArea1.setLayoutY(150);
		textArea1.setPrefSize(100, 30);

		// Etiqueta
		etiqueta1 = new Label("");
		etiqueta1.setLayoutX(150);
		etiqueta1.setLayoutY(200);
		etiqueta1.setPrefSize(300, 30);

		root.getChildren().addAll(boton1, boton2, textArea1, etiqueta1);

		// Ventana (Stage = JFrame, Scene = contenido)
		stage.setTitle("SALUDO-DESPEDIDA");
		stage.setScene(new Scene(root, 400, 300));
		stage.show(); // al cerrar la ventana, la aplicación termina (como EXIT_ON_CLOSE)
	}

	public static void main(String[] args) {
		launch(args);
	}
}
