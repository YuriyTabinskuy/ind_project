
package org.example.demo4;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Priority;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.List;
import java.net.URL;

public class ShoppingListController {

    @FXML private VBox shoppingListContainer;
    @FXML private Label totalLabel;


    @FXML private ImageView backgroundImageView;
    @FXML private StackPane mainContentStack;
    @FXML private BorderPane rootPane;
    @FXML private Label userNameLabel;

    private String currentUserName;
    private List<SimpleBook> shoppingList;

    @FXML
    public void initialize() {
        // Ініціалізація
    }

    private String transliterate(String text) {
        return text.toLowerCase()
                .replaceAll("а", "a").replaceAll("б", "b").replaceAll("в", "v").replaceAll("г", "h")
                .replaceAll("ґ", "g").replaceAll("д", "d").replaceAll("е", "e").replaceAll("є", "e")
                .replaceAll("ж", "zh").replaceAll("з", "z").replaceAll("и", "y").replaceAll("і", "i")
                .replaceAll("ї", "yi").replaceAll("й", "i").replaceAll("к", "k").replaceAll("л", "l")
                .replaceAll("м", "m").replaceAll("н", "n").replaceAll("о", "o").replaceAll("п", "p")
                .replaceAll("р", "r").replaceAll("с", "s").replaceAll("т", "t").replaceAll("у", "u")
                .replaceAll("ф", "f").replaceAll("х", "kh").replaceAll("ц", "c").replaceAll("ч", "ch")
                .replaceAll("ш", "sh").replaceAll("щ", "sch").replaceAll("ь", "")
                .replaceAll("ю", "yu").replaceAll("я", "ya")
                .replaceAll(" ", "_")
                .replaceAll("[^a-z0-9_.]", "");
    }

    public void setShoppingList(List<SimpleBook> list) {
        this.shoppingList = list;
        displayShoppingList();
    }

    public void setUserName(String username) {
        this.currentUserName = username;
        if (userNameLabel != null) {
            userNameLabel.setText("Shopping List - " + username);
        }
    }

    private void displayShoppingList() {
        shoppingListContainer.getChildren().clear();
        double total = 0.0;

        boolean isEmpty = shoppingList == null || shoppingList.isEmpty();

        // 1. Керування видимістю фонового зображення
        if (backgroundImageView != null) {
            backgroundImageView.setVisible(isEmpty);
            if (mainContentStack != null) {
                // Розтягуємо зображення на весь StackPane
                backgroundImageView.fitWidthProperty().bind(mainContentStack.widthProperty());
                backgroundImageView.fitHeightProperty().bind(mainContentStack.heightProperty());
            }
        }

        // 2. Відображення списку або повідомлення "порожній"
        if (isEmpty) {
            Label emptyLabel = new Label("Ваш кошик порожній. Додайте кілька книг!");
            emptyLabel.setStyle("-fx-text-fill: #333333; -fx-font-size: 20px; -fx-font-weight: bold;"); // Стиль, схожий на запит

            VBox emptyVBox = new VBox(20, emptyLabel);
            emptyVBox.setAlignment(Pos.CENTER);
            emptyVBox.setMinHeight(300);

            shoppingListContainer.getChildren().add(emptyVBox);
            totalLabel.setText("Total: $0.00");
            return;
        }

        for (SimpleBook book : shoppingList) {
            HBox item = createShoppingListItem(book);
            shoppingListContainer.getChildren().add(item);
            total += book.price;
        }

        totalLabel.setText(String.format("Total: $%.2f", total));
    }

    private HBox createShoppingListItem(SimpleBook book) {
        // 1. Обкладинка
        ImageView cover = new ImageView();
        cover.setFitWidth(50);
        cover.setFitHeight(75);

        try {
            // ... (Логіка завантаження обкладинки) ...
            String standardizedTitle = transliterate(book.title) + ".jpg";
            String imagePath = "/org/example/demo4/image/" + standardizedTitle;
            URL resource = getClass().getResource(imagePath);

            if (resource == null) {
                switch (book.title) {
                    case "I Will Find You": resource = getClass().getResource("/org/example/demo4/image/i_will_find_you.jpg"); break;
                    case "Hello Beautiful": resource = getClass().getResource("/org/example/demo4/image/hello_beautiful.jpg"); break;
                    case "It Starts With Us": resource = getClass().getResource("/org/example/demo4/image/it_starts_with_us.jpg"); break;
                    case "DAISY JONES & THE SIX": resource = getClass().getResource("/org/example/demo4/image/daisy_jones_the_six.jpg"); break;
                    case "SAVED": resource = getClass().getResource("/org/example/demo4/image/saved.jpg"); break;
                    case "SPARE": resource = getClass().getResource("/org/example/demo4/image/spare.jpg"); break;
                    case "PARIS": resource = getClass().getResource("/org/example/demo4/image/paris.jpg"); break;
                    case "THE COURAGE TO BE FREE": resource = getClass().getResource("/org/example/demo4/image/the_courage_to_be_free.jpg"); break;
                    case "THE BODY KEEPS THE SCORE": resource = getClass().getResource("/org/example/demo4/image/thebodykeepsthescore_grande.jpg"); break;
                    case "LESSONS IN CHEMISTRY": resource = getClass().getResource("/org/example/demo4/image/lessons_in_chemistry.jpg"); break;
                    case "STORM WATCH": resource = getClass().getResource("/org/example/demo4/image/storm_watch.jpg"); break;
                    case "Дюна": resource = getClass().getResource("/org/example/demo4/image/duna.jpg"); break;
                    case "Майстер і Маргарита": resource = getClass().getResource("/org/example/demo4/image/master_i_margarita.jpg"); break;
                    case "1984": resource = getClass().getResource("/org/example/demo4/image/1984.jpg"); break;
                    case "451° за Фаренгейтом": resource = getClass().getResource("/org/example/demo4/image/451_za_farenhajtom.jpg"); break;
                    case "Кафе на краю світу": resource = getClass().getResource("/org/example/demo4/image/kafe_na_krayu_svitu.jpg"); break;
                    case "Життя у позику": resource = getClass().getResource("/org/example/demo4/image/zhittya_u_poziku.jpg"); break;
                    case "Сніданок у «Тіффані»": resource = getClass().getResource("/org/example/demo4/image/snidanok_u_tiffany.jpg"); break;
                    case "Маленький принц": resource = getClass().getResource("/org/example/demo4/image/malenkij_princ.jpg"); break;
                    case "Квіти для Елджернона": resource = getClass().getResource("/org/example/demo4/image/kviti_dlya_eldzhnernon.jpg"); break;
                }

                if (resource == null) {
                    throw new IOException("Resource not found for book: " + book.title);
                }
            }

            Image image = new Image(resource.toExternalForm());

            if (image.isError() || image.getWidth() == 0) {
                throw new IOException("Image loading failed: " + imagePath);
            }
            cover.setImage(image);
        } catch (Exception e) {
            System.err.println("Error loading cover for book " + book.title + ": " + e.getMessage());
            cover.setStyle("-fx-background-color: #e0e0e0; -fx-border-color: #bbbbbb; -fx-border-width: 1;");
        }

        // 2. Інформація про книгу
        VBox infoBox = new VBox(5);
        Label titleLabel = new Label(book.title);
        titleLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        Label authorLabel = new Label(book.author);
        authorLabel.setStyle("-fx-text-fill: #888888;");

        infoBox.getChildren().addAll(titleLabel, authorLabel);

        // 3. Ціна
        Label priceLabel = new Label(String.format("$%.2f", book.price));
        priceLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px; -fx-text-fill: #6a5acd;");
        priceLabel.setAlignment(Pos.CENTER_RIGHT);
        HBox.setHgrow(priceLabel, Priority.ALWAYS);

        // 4. Кнопка "Remove"
        Button removeButton = new Button("Remove");
        removeButton.setStyle("-fx-background-color: #dc3545; -fx-text-fill: white; -fx-background-radius: 5;");
        removeButton.setOnAction(event -> handleRemoveItem(book));

        // 5. Збір усіх елементів
        HBox item = new HBox(20, cover, infoBox, priceLabel, removeButton);
        item.setAlignment(Pos.CENTER_LEFT);
        item.setStyle("-fx-padding: 10px; -fx-border-color: #eeeeee; -fx-border-width: 0 0 1 0;");
        return item;
    }

    private void handleRemoveItem(SimpleBook book) {
        SimpleBookController.removeFromShoppingList(book);
        displayShoppingList();
    }

    @FXML
    public void handleGoToCatalog() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(SimpleAuthApp.class.getResource("simple-view.fxml"));
            Parent root = fxmlLoader.load();

            Stage stage = (Stage) rootPane.getScene().getWindow();

            SimpleBookController controller = fxmlLoader.getController();
            controller.setPrimaryStage(stage);
            controller.setUserName(currentUserName);

            Scene scene = new Scene(root, 1200, 800);
            stage.setScene(scene);
            stage.setTitle("Книжковий Каталог");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}