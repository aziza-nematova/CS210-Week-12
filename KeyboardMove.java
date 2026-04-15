import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class KeyboardMove extends Application {

    @Override
    public void start(Stage stage) {
        Pane pane = new Pane();
        pane.setPrefSize(500, 400);

        Rectangle rect = new Rectangle(60, 40, Color.BLUE);
        rect.setX(220);
        rect.setY(180);

        TextField position = new TextField();
        position.setEditable(false);

        updatePosition(position, rect);

        pane.getChildren().add(rect);

        BorderPane root = new BorderPane();
        root.setCenter(pane);
        root.setBottom(position);

        Scene scene = new Scene(root);

        scene.setOnKeyPressed(e -> {
            switch (e.getCode()) {
                case UP -> rect.setY(Math.max(0, rect.getY() - 10));
                case DOWN -> rect.setY(Math.min(400 - 40, rect.getY() + 10));
                case LEFT -> rect.setX(Math.max(0, rect.getX() - 10));
                case RIGHT -> rect.setX(Math.min(500 - 60, rect.getX() + 10));
            }
            updatePosition(position, rect);
        });

        stage.setScene(scene);
        stage.setTitle("Keyboard Move");
        stage.show();

        scene.getRoot().requestFocus();
    }

    private void updatePosition(TextField field, Rectangle r) {
        field.setText(String.format("X: %.0f Y: %.0f", r.getX(), r.getY()));
    }

    public static void main(String[] args) {
        launch();
    }
}