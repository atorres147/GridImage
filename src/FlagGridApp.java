import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

import java.util.Objects;

public class FlagGridApp extends Application {
    @Override
    public void start(Stage primaryStage) {
        // Title label
        Label title = new Label("Flag Grid");
        title.setFont(Font.font("Arial", 24));
        title.setStyle("-fx-font-weight: bold;");
        title.setAlignment(Pos.CENTER);

        // Grid layout
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        grid.setAlignment(Pos.CENTER);

        // Load flag images
        String[] flags = {"flag1.gif", "flag2.gif", "flag6.gif", "flag7.gif"};
        int index = 0;
        for (int row = 0; row < 2; row++) {
            for (int col = 0; col < 2; col++) {
                String path = "/images/" + flags[index++];
                Image img = new Image(Objects.requireNonNull(getClass().getResource(path)).toExternalForm());
                ImageView view = new ImageView(img);
                view.setFitWidth(200);
                view.setFitHeight(150);
                grid.add(view, col, row);
            }
        }

        // Layout container
        VBox layout = new VBox(15, title, grid);
        layout.setAlignment(Pos.CENTER);

        // Scene setup
        Scene scene = new Scene(layout, 500, 450);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Flag Grid");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

