/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package teoria.labuivjfxpuntodeventa;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author xavis
 */
public class LogingController {
    @FXML
    private TextField txtUsuario;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Label lblMensaje;

    @FXML
    private Button btnLogin;

    @FXML
    public void initialize() {
        lblMensaje.setText("");

        limpiarMensajeOnInput(txtUsuario);
        limpiarMensajeOnInput(txtPassword);
    }

    @FXML
    private void onLoginButtonClick(ActionEvent event) {
        String usuario = txtUsuario.getText();
        String password = txtPassword.getText();

        if (usuario.equals("admin") && password.equals("campusjalpa")) {
            abrirVentanaPrincipal();
        } else {
            lblMensaje.setText("Nombre de Usuario o Contraseña incorrectos");
            lblMensaje.setStyle("-fx-text-fill: red;");

            if (!usuario.equals("admin")) {
                txtUsuario.requestFocus();
            } else {
                txtPassword.requestFocus();
            }
        }
    }

    private void abrirVentanaPrincipal() {
        try {
        Stage stage = (Stage) btnLogin.getScene().getWindow();

        Scene scene = new Scene(
            FXMLLoader.load(
                getClass().getResource("/teoria/labuivjfxpuntodeventa/ventanaprincipal-view.fxml")
            )
        );

        stage.setScene(scene);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void limpiarMensajeOnInput(TextInputControl campo) {
        campo.textProperty().addListener((obs, oldText, newText) ->{
            lblMensaje.setText("");
        });
    }
}
