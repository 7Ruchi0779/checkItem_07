
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.geometry.Pos;

public class Main extends Application {
	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage primaryStage) {
		primaryStage.setTitle("Hello World");
		Button btn = new Button();
		Label l = new Label("Button not selected");
		btn.setText("Say Hello World");

		EventHandler<ActionEvent> event = new EventHandler<ActionEvent>() {
			public void handle(ActionEvent e) {
				l.setText("Button select");
			}
		};
		btn.setOnAction(event);

		VBox root = new VBox(10);
		root.setAlignment(Pos.CENTER);
		root.setPrefSize(870, 650);
		root.getChildren().addAll(btn,l);
		primaryStage.setScene(new Scene(root));
		primaryStage.show();
	}
}
