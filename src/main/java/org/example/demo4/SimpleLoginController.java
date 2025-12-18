
package org.example.demo4;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import java.io.IOException;

public class SimpleLoginController {

    private static String registeredUsername = "user";
    private static String registeredPassword = "pass";

    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private TextField emailField;
    @FXML
    private Label messageLabel;
    @FXML
    private Label toggleModeLabel;
    @FXML
    private Label emailLabel;

    private boolean isLoginMode = true;

    @FXML
    protected void handleAuthButton() {
        String currentUsername = usernameField.getText();
        String currentPassword = passwordField.getText();

        if (isLoginMode) {
            boolean isAuthenticated = registeredUsername.equals(currentUsername) && registeredPassword.equals(currentPassword);

            if (isAuthenticated) {
                messageLabel.setText("Успішний вхід!");
                switchToCatalogScene(currentUsername);
            } else {
                messageLabel.setText("Помилка: Невірний логін або пароль.");
            }

        } else {
            String email = emailField.getText();

            if (currentUsername.isEmpty() || currentPassword.isEmpty() || email.isEmpty()) {
                messageLabel.setText("Помилка: Заповніть усі поля.");
            } else {
                registeredUsername = currentUsername;
                registeredPassword = currentPassword;

                messageLabel.setText("Реєстрація успішна для: " + currentUsername + ". Тепер увійдіть.");

                usernameField.setText(currentUsername);
                passwordField.setText(currentPassword);
                emailField.clear();
                switchToSigninMode(null);
            }
        }
    }

    @FXML
    private void switchToSignupMode(MouseEvent event) {
        isLoginMode = false;
        emailLabel.setVisible(true);
        emailField.setVisible(true);
        toggleModeLabel.setText("Вже маєте акаунт? Увійдіть");
        messageLabel.setText("");
        ((javafx.scene.control.Button) toggleModeLabel.getScene().lookup("#authButton")).setText("SIGN UP");
    }

    @FXML
    private void switchToSigninMode(MouseEvent event) {
        isLoginMode = true;
        emailLabel.setVisible(false);
        emailField.setVisible(false);
        toggleModeLabel.setText("Не маєте акаунта? Зареєструйтесь");
        messageLabel.setText("");
        ((javafx.scene.control.Button) toggleModeLabel.getScene().lookup("#authButton")).setText("LOGIN");
    }

    private void switchToCatalogScene(String username) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(SimpleAuthApp.class.getResource("simple-view.fxml"));
            Parent root = fxmlLoader.load();

            SimpleBookController controller = fxmlLoader.getController();
            controller.setPrimaryStage((Stage) usernameField.getScene().getWindow());
            controller.setUserName(username);

            Scene scene = new Scene(root, 1200, 800);
            Stage stage = (Stage) usernameField.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Книжковий Каталог");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            messageLabel.setText("Помилка завантаження каталогу: " + e.getMessage());
        }
    }
}