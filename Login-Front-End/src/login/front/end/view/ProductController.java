package login.front.end.view;

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.GenericType;
import java.util.List;
import java.util.logging.Logger;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventType;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.MenuItem;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;


import javafx.scene.control.cell.PropertyValueFactory;

import login.front.end.client.ProductClient;
import login.front.end.model.Product;




/**
 *
 * @author Abdel
 */




public class ProductController {
    private ProductClient client;

private static final Logger logger = Logger.getLogger("login.front.end.view.SignInViewController");    
@FXML    
private TableColumn tbcolName;

@FXML   
private TableColumn tbcolPrice;

@FXML   
private TableColumn tbcolStock;

@FXML   
private TableColumn tbcolCategory;

@FXML   
private TableColumn tbcolBrand;

@FXML   
private TableColumn tbcolDescription;

@FXML   
private TableColumn tbcolActive;

@FXML 
private TableView tbProduct;


@FXML 
private MenuItem mnDelete;
    
    
 public void initialize(){

     try{
         this.tbcolName.setCellValueFactory(new PropertyValueFactory<>("name"));
         this.tbcolPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
         this.tbcolStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
         this.tbcolCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
         this.tbcolBrand.setCellValueFactory(new PropertyValueFactory<>("brand"));
         this.tbcolDescription.setCellValueFactory(new PropertyValueFactory<>("description"));
         this.tbcolActive.setCellValueFactory(new PropertyValueFactory<>("active"));
         

         
         
        client = new ProductClient();

        List<Product> products =
            client.findAll_XML(new GenericType<List<Product>>() {});

        ObservableList<Product> productData =
            FXCollections.observableArrayList(products);

        tbProduct.setItems(productData);
        
         //Set multiselection
         
         this.tbProduct.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
         //Set table as editable
         this.tbProduct.setEditable(true);
         
         //Add delete menuitem ActionEvent handler
         this.mnDelete.setOnAction(this::handleOnDelete);
     }
     catch(Exception e){
         logger.warning(e.getLocalizedMessage());
         
         //Shows error dialog
         Alert alert= new Alert(Alert.AlertType.ERROR,
            e.getLocalizedMessage(), ButtonType.OK);
                  
     }
    
 }
 /**
  * Delete action event handler deletes all selected rows.
  * @param e The ActionEvent object 
  */
 public void handleOnDelete(ActionEvent e){

     try{
         
         //get selected rows
         List<Product> selectedProducts =
         this.tbProduct.getSelectionModel().getSelectedItems();
     
         //for each selected user we delete it
         for (Product product: selectedProducts)
             //Deletes user in the server side
             this.client.remove(product.getId().toString());
             //Remove selected products from UI
             ;
             this.tbProduct.getItems().removeAll(selectedProducts);
             
             //Refresh table
             this.tbProduct.refresh();
             
          }catch(Exception ex){
         logger.warning(ex.getLocalizedMessage());
         
         //Shows error dialog
         Alert alert= new Alert(Alert.AlertType.ERROR,
            ex.getLocalizedMessage(), ButtonType.OK);
                  
         alert.show();
          }
     
 }
}

