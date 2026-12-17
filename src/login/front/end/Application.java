package login.front.end;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import login.front.end.view.MenuController;
import login.front.end.view.SignInViewController;

public class Application extends javafx.application.Application {

    @Override
    public void start(Stage stage) throws Exception {

    /**FXMLLoader loader = new FXMLLoader(getClass().getResource("view/SignInView.fxml"));
    Parent root =(Parent)loader.load();
      
    SignInViewController controller=((SignInViewController)loader.getController());
        
        controller.setStage(stage);
        controller.init();
        Scene scene = new Scene(root);
        
        stage.setScene(scene);
        stage.show();
        **/
        
    //Para probar menu comenta lo de arriba
    Parent root=FXMLLoader.load(getClass().getResource("view/OrderTableView.fxml"));
    stage.setScene(new Scene(root));
    stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}