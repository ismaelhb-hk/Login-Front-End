package login.front.end.view;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;

public class MenuController {

    @FXML
    public void handleGoToProducts(ActionEvent e) {
        System.out.println("Navegando a Productos");
    }

    @FXML
    public void handleGoToOrders(ActionEvent e) {
        System.out.println("Navegando a Pedidos");
    }

    @FXML
    public void handleGoToMain(ActionEvent e) {
        System.out.println("Volviendo al menú principal");
    }

    @FXML
    public void handleLogout(ActionEvent e) {
        System.out.println("Cerrando sesión");
    }

    @FXML
    public void handleExit(ActionEvent e) {
        System.exit(0);
    }

    @FXML
    public void handleCreate(ActionEvent e) {
        System.out.println("Crear");
    }

    @FXML
    public void handleModify(ActionEvent e) {
        System.out.println("Modificar");
    }

    @FXML
    public void handleRefresh(ActionEvent e) {
        System.out.println("Actualizar");
        
        
    }

    @FXML
    public void handleDelete(ActionEvent e) {
        System.out.println("Borrar");
    }

    @FXML
    public void handleExportPdf(ActionEvent e) {
        System.out.println("Exportar PDF");
    }

    @FXML
    public void handleHelp(ActionEvent e) {

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);

        alerta.setTitle("Ayuda");
        alerta.setHeaderText("Centro de ayuda");
        alerta.setContentText(
            "Bienvenido a nuestra aplicación.\n\n" +
            "Puedes gestionar productos, pedidos y exportar informes."
        );

        alerta.showAndWait();
    }
}