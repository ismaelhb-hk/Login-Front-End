package login.front.end.view;

import jakarta.ws.rs.core.GenericType;
import java.util.List;
import java.util.logging.Logger;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import javafx.fxml.FXML;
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

    
    
 public void initialize(){


    System.out.println("INITIALIZE EJECUTADO");

    System.out.println("TableView: " + tbProduct);

    // Resto del código...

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
            client.findAll_JSON(new GenericType<List<Product>>() {});

        System.out.println("Productos encontrados: " + products.size());

        ObservableList<Product> productData =
            FXCollections.observableArrayList(products);

        tbProduct.setItems(productData);
        
     }
     catch(Exception e){
         logger.warning(e.getMessage());
     }
    
 }   
}
