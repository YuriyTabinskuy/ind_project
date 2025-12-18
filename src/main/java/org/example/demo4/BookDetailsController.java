
package org.example.demo4;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class BookDetailsController {

    @FXML
    private Label titleLabel;
    @FXML
    private Label authorLabel;
    @FXML
    private Label descriptionLabel;
    @FXML
    private ImageView coverImageView;
    @FXML
    private Button addToShoppingListButton;

    private SimpleBook currentBook;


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

    public void setBookDetails(SimpleBook book) {
        this.currentBook = book;
        authorLabel.setText(book.author + String.format(" ($%.2f) - %s", book.price, book.genre));
        titleLabel.setText(book.title);
        descriptionLabel.setText(book.description);

        updateButtonText();

        try {
            // 1. Спроба завантажити обкладинку через стандартну транслітерацію
            String standardizedTitle = transliterate(book.title) + ".jpg";
            String imagePath = "/org/example/demo4/image/" + standardizedTitle;
            URL resource = getClass().getResource(imagePath);

            // 2. Індивідуальні перевірки для кожної книги
            if (resource == null) {
                switch (book.title) {
                    case "I Will Find You":
                        resource = getClass().getResource("/org/example/demo4/image/i_will_find_you.jpg"); break;
                    case "Hello Beautiful":
                        resource = getClass().getResource("/org/example/demo4/image/hello_beautiful.jpg"); break;
                    case "It Starts With Us":
                        resource = getClass().getResource("/org/example/demo4/image/it_starts_with_us.jpg"); break;
                    case "DAISY JONES & THE SIX":
                        resource = getClass().getResource("/org/example/demo4/image/daisy_jones_the_six.jpg"); break;
                    case "SAVED":
                        resource = getClass().getResource("/org/example/demo4/image/saved.jpg"); break;
                    case "SPARE":
                        resource = getClass().getResource("/org/example/demo4/image/spare.jpg"); break;
                    case "PARIS":
                        resource = getClass().getResource("/org/example/demo4/image/paris.jpg"); break;
                    case "THE COURAGE TO BE FREE":
                        resource = getClass().getResource("/org/example/demo4/image/the_courage_to_be_free.jpg"); break;
                    case "THE BODY KEEPS THE SCORE":
                        resource = getClass().getResource("/org/example/demo4/image/thebodykeepsthescore_grande.jpg"); break;
                    case "LESSONS IN CHEMISTRY":
                        resource = getClass().getResource("/org/example/demo4/image/lessons_in_chemistry.jpg"); break;
                    case "STORM WATCH":
                        resource = getClass().getResource("/org/example/demo4/image/storm_watch.jpg"); break;
                    case "Дюна":
                        resource = getClass().getResource("/org/example/demo4/image/duna.jpg"); break;
                    case "Майстер і Маргарита":
                        resource = getClass().getResource("/org/example/demo4/image/master_i_margarita.jpg"); break;
                    case "1984":
                        resource = getClass().getResource("/org/example/demo4/image/1984.jpg"); break;
                    case "451° за Фаренгейтом":
                        resource = getClass().getResource("/org/example/demo4/image/451_za_farenhajtom.jpg"); break;
                    case "Кафе на краю світу":
                        resource = getClass().getResource("/org/example/demo4/image/kafe_na_krayu_svitu.jpg"); break;
                    case "Життя у позику":
                        resource = getClass().getResource("/org/example/demo4/image/zhittya_u_poziku.jpg"); break;
                    case "Сніданок у «Тіффані»":
                        resource = getClass().getResource("/org/example/demo4/image/snidanok_u_tiffany.jpg"); break;
                    case "Маленький принц":
                        resource = getClass().getResource("/org/example/demo4/image/malenkij_princ.jpg"); break;
                    case "Квіти для Елджернона":
                        resource = getClass().getResource("/org/example/demo4/image/kviti_dlya_eldzhnernon.jpg"); break;
                }

                if (resource == null) {
                    throw new IOException("Resource not found for book: " + book.title);
                }
            }

            Image image = new Image(resource.toExternalForm());
            coverImageView.setImage(image);

            if (image.isError() || image.getWidth() == 0) {
                throw new IOException("Image loading failed: " + imagePath);
            }
        } catch (Exception e) {
            System.err.println("Помилка завантаження обкладинки в деталях для: " + book.title + ": " + e.getMessage());
            // Відображення заглушки
            coverImageView.setImage(null);
            coverImageView.setStyle("-fx-border-color: red; -fx-border-width: 2; -fx-background-color: #f0f0f0;");
        }
    }

    private void updateButtonText() {
        if (currentBook.isInShoppingList) {
            addToShoppingListButton.setText("REMOVE FROM SHOPPING LIST");
            addToShoppingListButton.setStyle("-fx-background-color: #dc3545; -fx-text-fill: white; -fx-font-size: 16; -fx-background-radius: 25;");
        } else {
            addToShoppingListButton.setText("ADD TO SHOPPING LIST");
            addToShoppingListButton.setStyle("-fx-background-color: #6a5acd; -fx-text-fill: white; -fx-font-size: 16; -fx-background-radius: 25;");
        }
    }

    @FXML
    private void handleAddToShoppingList() {
        if (currentBook.isInShoppingList) {
            SimpleBookController.removeFromShoppingList(currentBook);
        } else {
            SimpleBookController.addToShoppingList(currentBook);
        }
        currentBook.isInShoppingList = !currentBook.isInShoppingList;
        updateButtonText();
    }

    @FXML
    private void handleCloseButton() {
        Stage stage = (Stage) titleLabel.getScene().getWindow();
        stage.close();
    }
}