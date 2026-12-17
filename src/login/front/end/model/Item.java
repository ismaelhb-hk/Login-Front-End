
package login.front.end.model;

import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;

public class Item implements Serializable {

    private static final long serialVersionUID = 1L;

    private SimpleObjectProperty<ItemPK> itemPK;

    private SimpleStringProperty name;

    private SimpleIntegerProperty quantity;

    private SimpleObjectProperty<CustomerOrder> customerOrder;

    private SimpleObjectProperty<Product> product;

    // Constructor sin parámetros
    public Item() {
        this.itemPK = new SimpleObjectProperty<>();
        this.name = new SimpleStringProperty();
        this.quantity = new SimpleIntegerProperty(0);
        this.customerOrder = new SimpleObjectProperty<>();
        this.product = new SimpleObjectProperty<>();
    }

    // Constructor con todos los parámetros
    public Item(ItemPK itemPK, String name, int quantity,
                CustomerOrder customerOrder, Product product) {

        this.itemPK = new SimpleObjectProperty<>(itemPK);
        this.name = new SimpleStringProperty(name);
        this.quantity = new SimpleIntegerProperty(quantity);
        this.customerOrder = new SimpleObjectProperty<>(customerOrder);
        this.product = new SimpleObjectProperty<>(product);
    }

    // Constructores originales
    public Item(ItemPK itemPK) {
        this();
        this.itemPK.set(itemPK);
    }

    public Item(ItemPK itemPK, String name, int quantity) {
        this();
        this.itemPK.set(itemPK);
        this.name.set(name);
        this.quantity.set(quantity);
    }

    public Item(long orderId, long productId) {
        this();
        this.itemPK.set(new ItemPK(orderId, productId));
    }

    // ITEM PK
    public ItemPK getItemPK() {
        return itemPK.get();
    }

    public void setItemPK(ItemPK itemPK) {
        this.itemPK.set(itemPK);
    }

    public ObjectProperty<ItemPK> itemPKProperty() {
        return itemPK;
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

    // QUANTITY
    public int getQuantity() {
        return quantity.get();
    }

    public void setQuantity(int quantity) {
        this.quantity.set(quantity);
    }

    public IntegerProperty quantityProperty() {
        return quantity;
    }

    // CUSTOMER ORDER
    @XmlTransient
    public CustomerOrder getCustomerOrder() {
        return customerOrder.get();
    }

    public void setCustomerOrder(CustomerOrder customerOrder) {
        this.customerOrder.set(customerOrder);
    }

    public ObjectProperty<CustomerOrder> customerOrderProperty() {
        return customerOrder;
    }

    // PRODUCT
    public Product getProduct() {
        return product.get();
    }

    public void setProduct(Product product) {
        this.product.set(product);
    }

    public ObjectProperty<Product> productProperty() {
        return product;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (getItemPK() != null ? getItemPK().hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Item)) {
            return false;
        }

        Item other = (Item) object;

        if ((this.getItemPK() == null && other.getItemPK() != null)
                || (this.getItemPK() != null
                && !this.getItemPK().equals(other.getItemPK()))) {
            return false;
        }

        return true;
    }

    @Override
    public String toString() {
        return "entities.Item[ itemPK=" + getItemPK() + " ]";
    }
}
