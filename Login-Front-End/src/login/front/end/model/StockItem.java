package login.front.end.model;

import java.io.Serializable;
import java.util.Date;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.LongProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.ObjectProperty;

public class StockItem implements Serializable {

    private static final long serialVersionUID = 1L;

    // Atributos
    private SimpleLongProperty id;
    private SimpleStringProperty serialNumber;
    private SimpleObjectProperty<Date> entryDate;
    private SimpleObjectProperty<Product> productId;

    // Constructores
    public StockItem() {
        this.id = new SimpleLongProperty();
        this.serialNumber = new SimpleStringProperty();
        this.entryDate = new SimpleObjectProperty<>();
        this.productId = new SimpleObjectProperty<>();
    }

    public StockItem(Long id, String serialNumber, Date entryDate, Product productId) {
        this.id = new SimpleLongProperty(id);
        this.serialNumber = new SimpleStringProperty(serialNumber);
        this.entryDate = new SimpleObjectProperty<>(entryDate);
        this.productId = new SimpleObjectProperty<>(productId);
    }

    // Getters y setters
    public Long getId() {
        return id.get();
    }

    public void setId(Long id) {
        this.id.set(id);
    }

    public LongProperty idProperty() {
        return id;
    }

    public String getSerialNumber() {
        return serialNumber.get();
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber.set(serialNumber);
    }

    public StringProperty serialNumberProperty() {
        return serialNumber;
    }

    public Date getEntryDate() {
        return entryDate.get();
    }

    public void setEntryDate(Date entryDate) {
        this.entryDate.set(entryDate);
    }

    public ObjectProperty<Date> entryDateProperty() {
        return entryDate;
    }

    public Product getProductId() {
        return productId.get();
    }

    public void setProductId(Product productId) {
        this.productId.set(productId);
    }

    public ObjectProperty<Product> productIdProperty() {
        return productId;
    }

    @Override
    public int hashCode() {
        return getId() != null ? getId().hashCode() : 0;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof StockItem)) {
            return false;
        }

        StockItem other = (StockItem) object;

        return getId() == null
                ? other.getId() == null
                : getId().equals(other.getId());
    }

    @Override
    public String toString() {
        return "StockItem[ id=" + getId() + " ]";
    }
}