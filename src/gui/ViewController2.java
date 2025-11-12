package gui;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.shape.Polygon;
import javafx.stage.Stage;

public class ViewController2 {

	@FXML
	private Polygon myPolygon;

	private double x = 0; // Inicializando a coordenada x
	private double y = 0; // Inicializando a coordenada y

	// Método de inicialização (caso precise configurar algo)
	@FXML
	public void initialize() {
		// Pode colocar alguma lógica adicional aqui se necessário
	}

	@FXML
	public void onEsquerda(ActionEvent e) {
		x -= 10;
		myPolygon.setTranslateX(x);
	}

	public void onDireita(ActionEvent e) {
		x += 10;
		myPolygon.setTranslateX(x);
	}

	@FXML
	public void onCima(ActionEvent e) {
		y -= 10;
		myPolygon.setTranslateY(y);
	}

	@FXML
	public void onBaixo(ActionEvent e) {
		y += 10;
		myPolygon.setTranslateY(y);
	}

	private Stage stage;
	private Scene scene;
	private Parent parent;

	public void switchScene1(ActionEvent e) throws IOException {
		switchScene(e, "View.fxml");
	}

	public void switchScene2(ActionEvent e) throws IOException {
		switchScene(e, "View2.fxml");
	}

	public void switchScene3(ActionEvent e) throws IOException {
		switchScene(e, "View3.fxml");
	}

	public void switchScene4(ActionEvent e) throws IOException {
		switchScene(e, "View4.fxml");
	}

	private void switchScene(ActionEvent e, String fxmlFile) throws IOException {
		Parent parent = FXMLLoader.load(getClass().getResource(fxmlFile));
		stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
		scene = new Scene(parent);
		stage.setScene(scene);
		stage.show();
	}
}
