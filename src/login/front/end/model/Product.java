
package login.front.end.model;

import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.xml.bind.annotation.XmlTransient;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;

import javafx.beans.property.LongProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;

public class Product implements Serializable {

    private static final long serialVersionUID = 1L;

    private SimpleLongProperty id;
    private SimpleStringProperty name;
    private SimpleObjectProperty<BigDecimal> price;
    private SimpleIntegerProperty stock;
    private SimpleStringProperty category;
    private SimpleStringProperty brand;
    private SimpleStringProperty description;
    private SimpleBooleanProperty active;
    private SimpleObjectProperty<List<Item>> itemList;

    // Constructor sin parámetros
    public Product() {
        this.id = new SimpleLongProperty(0);
        this.name = new SimpleStringProperty();
        this.price = new SimpleObjectProperty<>();
        this.stock = new SimpleIntegerProperty(0);
        this.category = new SimpleStringProperty();
        this.brand = new SimpleStringProperty();
        this.description = new SimpleStringProperty();
        this.active = new SimpleBooleanProperty(false);
        this.itemList = new SimpleObjectProperty<>();
    }

    // Constructor con todos los atributos
    public Product(Long id, String name, BigDecimal price,
                   int stock, String category, String brand,
                   String description, boolean active,
                   List<Item> itemList) {

        this.id = new SimpleLongProperty(id != null ? id : 0);
        this.name = new SimpleStringProperty(name);
        this.price = new SimpleObjectProperty<>(price);
        this.stock = new SimpleIntegerProperty(stock);
        this.category = new SimpleStringProperty(category);
        this.brand = new SimpleStringProperty(brand);
        this.description = new SimpleStringProperty(description);
        this.active = new SimpleBooleanProperty(active);
        this.itemList = new SimpleObjectProperty<>(itemList);
    }

    // Constructores originales
    public Product(Long id) {
        this();
        setId(id);
    }

    public Product(Long id, String name, BigDecimal price,
                   int stock, boolean active) {
        this();
        setId(id);
        setName(name);
        setPrice(price);
        setStock(stock);
        setActive(active);
    }

    // ID
    public Long getId() {
        return id.get();
    }

    public void setId(Long id) {
        this.id.set(id != null ? id : 0);
    }

    public LongProperty idProperty() {
        return id;
    }

    // NAME
    public String getName() {
        return name.get();
    }

    public void setName(String name) {
        this.name.set(name);
    }

    public StringProperty nameProperty() {
        return name;
    }

    // PRICE
    public BigDecimal getPrice() {
        return price.get();
    }

    public void setPrice(BigDecimal price) {
        this.price.set(price);
    }

    public ObjectProperty<BigDecimal> priceProperty() {
        return price;
    }

    // STOCK
    public int getStock() {
        return stock.get();
    }

    public void setStock(int stock) {
        this.stock.set(stock);
    }

    public IntegerProperty stockProperty() {
        return stock;
    }

    // CATEGORY
    public String getCategory() {
        return category.get();
    }

    public void setCategory(String category) {
        this.category.set(category);
    }

    public StringProperty categoryProperty() {
        return category;
    }

    // BRAND
    public String getBrand() {
        return brand.get();
    }

    public void setBrand(String brand) {
        this.brand.set(brand);
    }

    public StringProperty brandProperty() {
        return brand;
    }

    // DESCRIPTION
    public String getDescription() {
        return description.get();
    }

    public void setDescription(String description) {
        this.description.set(description);
    }

    public StringProperty descriptionProperty() {
        return description;
    }

    // ACTIVE
    public boolean getActive() {
        return active.get();
    }

    public void setActive(boolean active) {
        this.active.set(active);
    }

    public BooleanProperty activeProperty() {
        return active;
    }

    // ITEM LIST
    @JsonbTransient
    @XmlTransient
    public List<Item> getItemList() {
        return itemList.get();
    }

    public void setItemList(List<Item> itemList) {
        this.itemList.set(itemList);
    }

    public ObjectProperty<List<Item>> itemListProperty() {
        return itemList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (getId() != null ? getId().hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Product)) {
            return false;
        }

        Product other = (Product) object;

        if ((this.getId() == null && other.getId() != null)
                || (this.getId() != null
                && !this.getId().equals(other.getId()))) {
            return false;
        }

        return true;
    }

    @Override
    public String toString() {
        return "Product[ id=" + getId() + " ]";
    }
}
