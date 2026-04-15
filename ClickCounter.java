import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class ClickCounter extends Application {

    private int count = 0;

    @Override
    public void start(Stage stage) {
        // Label
        Label label = new Label("Clicks: 0");
        label.setFont(Font.font("Arial", FontWeight.BOLD, 24));

        // Button
        Button button = new Button("Click me!");

        // Button action
        button.setOnAction(e -> {
            count++;
            label.setText("Clicks: " + count);
        });

        // Layout
        VBox root = new VBox(20);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(label, button);

        // Scene
        Scene scene = new Scene(root, 300, 200);

        // Stage
        stage.setTitle("Click Counter");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}