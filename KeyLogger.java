import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class KeyLogger extends Application {

    @Override
    public void start(Stage stage) {
        TextField input = new TextField();
        TextArea log = new TextArea();
        log.setEditable(false);
        log.setPrefRowCount(5);

        Button clear = new Button("Clear Log");

        input.setOnKeyPressed(e -> {
            log.appendText(String.format(
                "PRESSED | Code: %s | Shift: %b | Ctrl: %b\n",
                e.getCode(), e.isShiftDown(), e.isControlDown()
            ));
        });

        input.setOnKeyReleased(e -> {
            log.appendText("RELEASED | Code: " + e.getCode() + "\n");
        });

        input.setOnKeyTyped(e -> {
            log.appendText("TYPED | Char: " + e.getCharacter() + "\n");
        });

        clear.setOnAction(e -> log.clear());

        VBox root = new VBox(10, input, log, clear);
        root.setPadding(new Insets(20));

        stage.setScene(new Scene(root, 420, 320));
        stage.setTitle("Key Logger");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}