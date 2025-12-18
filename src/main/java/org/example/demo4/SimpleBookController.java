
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
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.net.URL;
import java.awt.Desktop;
import java.net.URI;

public class SimpleBookController {

    @FXML
    private FlowPane bookContainer;
    @FXML
    private Label userNameLabel;
    @FXML
    private Button logOutButton;
    @FXML
    private HBox userProfileBox;

    private final List<SimpleBook> bookList = new ArrayList<>();
    private static final List<SimpleBook> shoppingList = new ArrayList<>();

    private Stage primaryStage;

    public void setPrimaryStage(Stage stage) {
        this.primaryStage = stage;
    }

    public void setUserName(String username) {
        if (userNameLabel != null && username != null && !username.isEmpty()) {
            this.userNameLabel.setText(username.substring(0, 1).toUpperCase() + username.substring(1));
        }
    }

    @FXML
    public void initialize() {
        populateBookList();
        displayBooks();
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

    private void populateBookList() {
        bookList.clear();
        String FICTION = "Fiction";
        String NONFICTION = "Nonfiction";
        String MEMOIR = "Memoir";
        String FANTASY = "Fantasy";
        String THRILLER = "Thriller";

        bookList.add(new SimpleBook("I Will Find You", "Harlan Coben", "A gripping thriller about a father searching for his son.", 15.99, THRILLER));
        bookList.add(new SimpleBook("Hello Beautiful", "Ann Napolitano", "A modern retelling of Little Women, set in Chicago.", 12.50, FICTION));
        bookList.add(new SimpleBook("It Starts With Us", "Colleen Hoover", "The sequel to It Ends With Us.", 10.99, FICTION));
        bookList.add(new SimpleBook("DAISY JONES & THE SIX", "Taylor Jenkins Reid", "A rock band's dramatic rise and fall.", 14.00, FICTION));
        bookList.add(new SimpleBook("SAVED", "N. D. Wilson", "A fantastical adventure about finding the truth.", 9.50, FANTASY));
        bookList.add(new SimpleBook("SPARE", "Prince Harry", "The memoir of Prince Harry.", 22.00, MEMOIR));
        bookList.add(new SimpleBook("PARIS", "Paris Hilton", "A reflection on her life and career.", 18.00, MEMOIR));
        bookList.add(new SimpleBook("THE COURAGE TO BE FREE", "Ron DeSantis", "A political memoir.", 16.50, NONFICTION));
        bookList.add(new SimpleBook("THE BODY KEEPS THE SCORE", "Bessel van der Kolk", "Mind, brain and body in the transformation of trauma.", 19.99, NONFICTION));
        bookList.add(new SimpleBook("LESSONS IN CHEMISTRY", "Bonnie Garmus", "A female scientist faces challenges in the 1950s.", 13.50, FICTION));
        bookList.add(new SimpleBook("STORM WATCH", "C.J. Box", "A Joe Pickett novel.", 11.99, THRILLER));
        bookList.add(new SimpleBook("Дюна", "Френк Герберт", "Епічна науково-фантастична сага про планету Арракіс.", 18.99, FANTASY));
        bookList.add(new SimpleBook("Майстер і Маргарита", "Михайло Булгаков", "Сатиричний роман про вічні теми добра і зла.", 14.50, FICTION));
        bookList.add(new SimpleBook("1984", "Джордж Орвелл", "Антиутопічний роман про тоталітарний режим.", 11.00, FICTION));
        bookList.add(new SimpleBook("451° за Фаренгейтом", "Рей Бредбері", "Роман про суспільство, в якому заборонені книги.", 9.99, FICTION));
        bookList.add(new SimpleBook("Кафе на краю світу", "Джон П. Стрелекі", "Філософська повість про пошук сенсу життя.", 8.50, NONFICTION));
        bookList.add(new SimpleBook("Життя у позику", "Еріх Марія Ремарк", "Трагічна історія кохання на тлі європейської дійсності.", 16.00, FICTION));
        bookList.add(new SimpleBook("Сніданок у «Тіффані»", "Трумен Капоте", "Історія про пошук ідентичності та свободи.", 10.50, FICTION));
        bookList.add(new SimpleBook("Маленький принц", "Антуан де Сент-Екзюпері", "Філософська казка для дорослих.", 7.99, FANTASY));
        bookList.add(new SimpleBook("Квіти для Елджернона", "Деніел Кіз", "Науково-фантастична історія про інтелект і людство.", 12.99, FICTION));
        bookList.add(new SimpleBook("Гаррі Потер", "Джоан Роулі", "Науково-фантастична історія про інтелект і людство.", 13.99, FICTION));
    }

    private VBox createSimpleBookCard(SimpleBook book) {
        ImageView cover = new ImageView();
        cover.setFitWidth(120);
        cover.setFitHeight(180);

        try {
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
                    case "THE COURAGE TO BE FREE": resource = getClass().getResource("/org/example/demo4/image/the_courageto_be_free.jpg"); break;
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
                    case " Гаррі Потер": resource = getClass().getResource("/org/example/demo4/image/garri_poter.jpg"); break;
                }

                if (resource == null) {
                    throw new IOException("Resource not found for book: " + book.title + " (path: " + imagePath + ")");
                }
            }

            Image image = new Image(resource.toExternalForm());

            if (image.isError() || image.getWidth() == 0) {
                throw new IOException("Image loading failed: " + imagePath);
            }
            cover.setImage(image);
        } catch (Exception e) {
            System.err.println("Error loading cover for book " + book.title + ": " + e.getMessage());
            VBox placeholder = new VBox(5, new Label("No Cover"), new Label(String.format("$%.2f", book.price)));
            placeholder.setAlignment(Pos.CENTER);
            placeholder.setPrefSize(120, 180);
            placeholder.setStyle("-fx-background-color: #f0f0f0; -fx-border-color: #aaaaaa; -fx-border-width: 1;");
            return placeholder;
        }

        Label titleLabel = new Label(book.title);
        titleLabel.setStyle("-fx-font-size: 13px; -fx-font-weight: bold;");
        titleLabel.setWrapText(true);
        titleLabel.setMaxWidth(120);

        Label authorLabel = new Label(book.author);
        authorLabel.setStyle("-fx-font-size: 11px; -fx-text-fill: #888888;");

        Label priceLabel = new Label(String.format("$%.2f", book.price));
        priceLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14; -fx-text-fill: #6a5acd;");

        VBox card = new VBox(5, cover, titleLabel, authorLabel, priceLabel);
        card.setPrefSize(140, 290);
        card.setAlignment(Pos.TOP_LEFT);
        card.setStyle("-fx-padding: 10px; -fx-background-color: #ffffff; -fx-border-color: #cccccc; -fx-border-width: 1; -fx-background-radius: 5; -fx-cursor: hand;");

        card.setOnMouseClicked(event -> {
            showBookDetailsDialog(book);
        });

        return card;
    }

    @FXML
    public void handleGoToShoppingList() {
        try {
            // 1. Завантаження FXML кошика
            FXMLLoader fxmlLoader = new FXMLLoader(SimpleAuthApp.class.getResource("shopping-list-view.fxml"));
            Parent root = fxmlLoader.load();

            // 2. Отримання контролера кошика
            ShoppingListController controller = fxmlLoader.getController();

            // 3. Передача даних
            controller.setShoppingList(shoppingList);
            controller.setUserName(userNameLabel.getText());

            // 4. Визначення поточного Stage
            Stage stage = primaryStage;
            if (stage == null && bookContainer != null && bookContainer.getScene() != null) {
                stage = (Stage) bookContainer.getScene().getWindow();
            }

            if (stage == null) {
                System.err.println("Помилка: Не вдалося знайти Stage для перемикання сцени.");
                return;
            }

            // 5. Встановлення нової сцени
            Scene scene = new Scene(root, 1000, 700);
            stage.setScene(scene);
            stage.setTitle("Shopping List");
            stage.show();
        } catch (IOException e) {
            System.err.println("Помилка завантаження shopping-list-view.fxml:");
            e.printStackTrace();
        }
    }

    @FXML
    public void handleToggleLogOut() {
        if (logOutButton != null) {
            logOutButton.setVisible(!logOutButton.isVisible());
        }
    }

    @FXML
    public void handleLogOut() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(SimpleAuthApp.class.getResource("login-view.fxml"));
            Parent root = fxmlLoader.load();

            Scene scene = new Scene(root, 400, 600);
            Stage stage = primaryStage;
            if (stage == null) {
                stage = (Stage) userNameLabel.getScene().getWindow();
            }
            stage.setScene(scene);
            stage.setTitle("Авторизація");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void showBookDetailsDialog(SimpleBook book) {
        try {
            FXMLLoader loader = new FXMLLoader(SimpleAuthApp.class.getResource("book-details-view.fxml"));
            Parent root = loader.load();

            BookDetailsController controller = loader.getController();
            controller.setBookDetails(book);

            Stage dialogStage = new Stage();
            dialogStage.setTitle("Деталі Книги: " + book.title);
            dialogStage.initModality(Modality.APPLICATION_MODAL);
            if (primaryStage != null) {
                dialogStage.initOwner(primaryStage);
            } else if (bookContainer != null && bookContainer.getScene() != null) {
                dialogStage.initOwner(bookContainer.getScene().getWindow());
            }

            dialogStage.initStyle(StageStyle.UNDECORATED);

            Scene scene = new Scene(root);
            dialogStage.setScene(scene);
            dialogStage.showAndWait();

            displayBooks();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void displayBooks(String filterGenre) {
        bookContainer.getChildren().clear();
        bookContainer.setHgap(20);
        bookContainer.setVgap(20);

        String fiction = "Fiction";
        String nonfiction = "Nonfiction";

        for (SimpleBook book : bookList) {
            boolean matchesFilter = filterGenre == null ||
                    (filterGenre.equals(fiction) && (book.getGenre().equals(fiction) || book.getGenre().equals("Fantasy") || book.getGenre().equals("Thriller"))) ||
                    (filterGenre.equals(nonfiction) && (book.getGenre().equals(nonfiction) || book.getGenre().equals("Memoir")));

            if (matchesFilter) {
                VBox card = createSimpleBookCard(book);
                bookContainer.getChildren().add(card);
            }
        }
    }

    private void displayBooks() {
        displayBooks(null);
    }

    @FXML private void handleFilterAll() { displayBooks(null); }
    @FXML private void handleFilterFiction() { displayBooks("Fiction"); }
    @FXML private void handleFilterNonfiction() { displayBooks("Nonfiction"); }

    public static List<SimpleBook> getShoppingList() { return shoppingList; }

    public static void addToShoppingList(SimpleBook book) {
        if (!shoppingList.contains(book)) {
            shoppingList.add(book);
            book.isInShoppingList = true;
        }
    }

    public static void removeFromShoppingList(SimpleBook book) {
        shoppingList.remove(book);
        book.isInShoppingList = false;
    }

    private void openLink(String url) {
        try {
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(new URI(url));
            } else {
                System.err.println("Автоматичне відкриття браузера не підтримується на цій системі.");
            }
        } catch (Exception e) {
            System.err.println("Помилка відкриття посилання: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML private void openSaveTheChildren() { openLink("https://www.savethechildren.org/us/where-we-work/ukraine"); }
    @FXML private void openHope() { openLink("https://www.projecthope.org/country/ukraine/"); }
    @FXML private void openInternationalMedicalCorps() { openLink("https://internationalmedicalcorps.org/country/ukraine/"); }
    @FXML private void openRazom() { openLink("https://razomforukraine.org/"); }
    @FXML private void openPrytula() { openLink("https://prytulafoundation.org/"); }
}