import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Calculadora extends Application {

    @Override
    public void start(Stage palco) {

        Label etiquetaPeso = new Label("Peso:");
        Label etiquetaAltura = new Label("Altura:");

        TextField campoPeso = new TextField();
        campoPeso.setPromptText("Peso em kg");

        TextField campoAltura = new TextField();
        campoAltura.setPromptText("Altura em metros");

        Label etiquetaResultado = new Label();
        etiquetaResultado.setId("resultado");

        Button botaoParaCalcular = new Button("Calcular IMC");

        botaoParaCalcular.setOnAction(e -> {

            double peso = Double.parseDouble(campoPeso.getText());
            double altura = Double.parseDouble(campoAltura.getText());

            double imc = peso / (altura * altura);

            if (imc <= 18.5) {
                etiquetaResultado.setText("Abaixo do peso");
            }

            if (imc >= 18.6 && imc <= 25) {
                etiquetaResultado.setText("Peso normal");
            }

            if (imc >= 25.01 && imc <= 29.9) {
                etiquetaResultado.setText("Sobrepeso");
            }

            if (imc >= 30 && imc <= 34.9) {
                etiquetaResultado.setText("Obesidade grau 1");
            }

            if (imc >= 35 && imc <= 39.9) {
                etiquetaResultado.setText("Obesidade grau 2");
            }

            if (imc >= 40) {
                etiquetaResultado.setText("Obesidade grau 3");
            }
        });

        VBox layout = new VBox(
                etiquetaPeso,
                campoPeso,
                etiquetaAltura,
                campoAltura,
                botaoParaCalcular,
                etiquetaResultado
        );

        Scene cena = new Scene(layout, 400, 300);

        cena.getStylesheets().add(
                getClass().getResource("/style.css").toExternalForm()
        );

        palco.setScene(cena);
        palco.setTitle("Calculadora IMC");
        palco.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}