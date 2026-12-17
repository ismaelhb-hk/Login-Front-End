package login.front.end.view;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;
import javafx.util.Callback;
import javafx.util.converter.DateStringConverter;
import login.front.end.client.CustomerOrderClient;
import login.front.end.model.CustomerOrder;
import login.front.end.model.User;

public class OrderController {

    @FXML
    private TableView<CustomerOrder> tblOrders;
    @FXML
    private TableColumn<CustomerOrder, Number> tbcolId;
    @FXML
    private TableColumn<CustomerOrder, String> tbcolNombre;
    @FXML
    private TableColumn<CustomerOrder, Date> tbcolFecha;
    @FXML
    private TableColumn<CustomerOrder, String> tbcolEstado;
    @FXML
    private TableColumn<CustomerOrder, BigDecimal> tbcolTotal;

    private final ObservableList<CustomerOrder> ordersData = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        try{
        tbcolId.setCellValueFactory(new PropertyValueFactory<>("id"));
        tbcolNombre.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<CustomerOrder, String>,
                ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<CustomerOrder, String> cell) {
                User customer = cell.getValue().getUserId();
                return customer == null ? new ReadOnlyStringWrapper() : customer.firstNameProperty();
            }
        });
        tbcolFecha.setCellValueFactory(new PropertyValueFactory<>("date"));
        tbcolFecha.setCellFactory(TextFieldTableCell.forTableColumn(new DateStringConverter("dd/MM/yyyy")));
        tbcolEstado.setCellValueFactory(new PropertyValueFactory<>("status"));
        tbcolTotal.setCellValueFactory(new PropertyValueFactory<>("total"));
        tblOrders.setItems(ordersData);
        List<CustomerOrder> orders = new ArrayList<>();
        CustomerOrderClient client = new CustomerOrderClient();
        }catch(Exception e){
        }
    }

    static void showOrders(Window owner, User user, boolean administrator) throws IOException {

        
        FXMLLoader loader = new FXMLLoader(OrderController.class.getResource("OrderTableView.fxml"));
        Parent root = loader.load();
        OrderController controller = loader.getController();
        controller.ordersData.setAll(orders);

        Stage dialog = new Stage();
        dialog.initOwner(owner);
        dialog.initModality(Modality.WINDOW_MODAL);
        dialog.setTitle(administrator ? "Gestionar pedidos" : "Mis pedidos");
        dialog.setScene(new Scene(root));
        dialog.show();
    }
}







