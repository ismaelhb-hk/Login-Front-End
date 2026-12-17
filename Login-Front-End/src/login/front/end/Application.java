package login.front.end;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import login.front.end.view.StockItemViewController;

public class Application extends javafx.application.Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("view/StockItemView.fxml")
        );

        Parent root = loader.load();

        StockItemViewController controller = loader.getController();

        Scene scene = new Scene(root);

        stage.setTitle("Aplicación");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}