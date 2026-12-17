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
import login.front.end.client.StockItemClient;
import login.front.end.model.StockItem;

/**
 *
 * @author E. Jamil
 */
public class StockItemViewController {
     private static final Logger logger = Logger.getLogger("login.front.end.view.StockItemViewController");

    
    @FXML
    private TableView tbStockItems;
    
    @FXML
    private TableColumn tbcolId;
    /**
     * Table column for Item's ID.
     */
    
    @FXML
    private TableColumn tbcolSerialNumber;
    /**
     * Table column for Items's serial number.
     */

    @FXML
    private TableColumn tbcolEntryDate;
    /**
     * Table column for Item's entry date.
     */
    
    @FXML
    private TableColumn tbcolProductId;
    /**
     * Table column for Item's product's id.
     */
    
    private StockItemClient client;
    
    @FXML
    public void initialize(){
    try{
        //Set cell value factories for each column
        this.tbcolId.setCellValueFactory(new PropertyValueFactory<>("id"));
        this.tbcolSerialNumber.setCellValueFactory(new PropertyValueFactory<>("serialNumber"));
        this.tbcolEntryDate.setCellValueFactory(new PropertyValueFactory<>("entryDate"));
        this.tbcolProductId.setCellValueFactory(new PropertyValueFactory<>("productId"));

        //Get data for all users
        client=new StockItemClient();

        List<StockItem> stockItem=client.findAll_XML(new GenericType<List<StockItem>>(){});

        //Set data for table
        this.tbStockItems.setItems(FXCollections.observableArrayList(stockItem));

        }catch(Exception e){
            logger.warning(e.getLocalizedMessage());
        }
    }
}
