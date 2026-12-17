/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package login.front.end.view;

import jakarta.ws.rs.core.GenericType;
import java.util.List;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import login.front.end.client.ItemClient;
import login.front.end.model.Item;


/**
 *
 * @author E. Jamil
 */
public class ItemViewController {

    private static final Logger logger = Logger.getLogger("login.front.end.view.ItemViewController");

    
    @FXML
    private TableView tbItems;
    
    @FXML
    private TableColumn tbcolItemPK;
    /**
     * Table column for Item's serial number.
     */
    
    @FXML
    private TableColumn tbcolName;
    /**
     * Table column for Items's name.
     */

    @FXML
    private TableColumn tbcolQuantity;
    /**
     * Table column for Item's quantity.
     */
    
    @FXML
    private TableColumn tbcolCustomerOrder;
    /**
     * Table column for Item's customer order.
     */
    
    @FXML
    private TableColumn tbcolProduct;
    /**
     * Table column for Item's product name.
     */    
    
    private ItemClient client;
    
    @FXML
    public void initialize(){
    try{
        //Set cell value factories for each column
        this.tbcolItemPK.setCellValueFactory(new PropertyValueFactory<>("itemPK"));
        this.tbcolName.setCellValueFactory(new PropertyValueFactory<>("name"));
        this.tbcolQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        this.tbcolCustomerOrder.setCellValueFactory(new PropertyValueFactory<>("customerOrder"));
        this.tbcolProduct.setCellValueFactory(new PropertyValueFactory<>("product"));

        //Get data for all users
        client=new ItemClient();

        List<Item> item=client.findAll_XML(new GenericType<List<Item>>(){});

        //Set data for table
        this.tbItems.setItems(FXCollections.observableArrayList(item));

        }catch(Exception e){
            logger.warning(e.getLocalizedMessage());
   }
  }
}
