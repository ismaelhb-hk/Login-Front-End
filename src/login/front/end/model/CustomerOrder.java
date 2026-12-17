package login.front.end.model;

import jakarta.json.bind.annotation.JsonbTransient;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.LongProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.ObjectProperty;

public class CustomerOrder implements Serializable {

    private static final long serialVersionUID = 1L;

    private SimpleLongProperty id;
    private SimpleObjectProperty<Date> date;
    private SimpleStringProperty status;
    private SimpleObjectProperty<BigDecimal> total;
    private SimpleStringProperty payMethod;
    private SimpleStringProperty address;
    private SimpleObjectProperty<Date> updatedAt;
    private SimpleObjectProperty<List<Item>> itemList;
    private SimpleObjectProperty<User> userId;

    // Constructor sin parámetros
    public CustomerOrder() {
        this.id = new SimpleLongProperty(0);
        this.date = new SimpleObjectProperty<>();
        this.status = new SimpleStringProperty();
        this.total = new SimpleObjectProperty<>();
        this.payMethod = new SimpleStringProperty();
        this.address = new SimpleStringProperty();
        this.updatedAt = new SimpleObjectProperty<>();
        this.itemList = new SimpleObjectProperty<>();
        this.userId = new SimpleObjectProperty<>();
    }

    // Constructor con todos los parámetros
    public CustomerOrder(Long id, Date date, String status,
                         BigDecimal total, String payMethod,
                         String address, Date updatedAt,
                         List<Item> itemList, User userId) {

        this.id = new SimpleLongProperty(id != null ? id : 0);
        this.date = new SimpleObjectProperty<>(date);
        this.status = new SimpleStringProperty(status);
        this.total = new SimpleObjectProperty<>(total);
        this.payMethod = new SimpleStringProperty(payMethod);
        this.address = new SimpleStringProperty(address);
        this.updatedAt = new SimpleObjectProperty<>(updatedAt);
        this.itemList = new SimpleObjectProperty<>(itemList);
        this.userId = new SimpleObjectProperty<>(userId);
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

    // DATE
    public Date getDate() {
        return date.get();
    }

    public void setDate(Date date) {
        this.date.set(date);
    }

    public ObjectProperty<Date> dateProperty() {
        return date;
    }

    // STATUS
    public String getStatus() {
        return status.get();
    }

    public void setStatus(String status) {
        this.status.set(status);
    }

    public StringProperty statusProperty() {
        return status;
    }

    // TOTAL
    public BigDecimal getTotal() {
        return total.get();
    }

    public void setTotal(BigDecimal total) {
        this.total.set(total);
    }

    public ObjectProperty<BigDecimal> totalProperty() {
        return total;
    }

    // PAY METHOD
    public String getPayMethod() {
        return payMethod.get();
    }

    public void setPayMethod(String payMethod) {
        this.payMethod.set(payMethod);
    }

    public StringProperty payMethodProperty() {
        return payMethod;
    }

    // ADDRESS
    public String getAddress() {
        return address.get();
    }

    public void setAddress(String address) {
        this.address.set(address);
    }

    public StringProperty addressProperty() {
        return address;
    }

    // UPDATED AT
    public Date getUpdatedAt() {
        return updatedAt.get();
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt.set(updatedAt);
    }

    public ObjectProperty<Date> updatedAtProperty() {
        return updatedAt;
    }

    // ITEM LIST
    @JsonbTransient
    public List<Item> getItemList() {
        return itemList.get();
    }

    public void setItemList(List<Item> itemList) {
        this.itemList.set(itemList);
    }

    public ObjectProperty<List<Item>> itemListProperty() {
        return itemList;
    }

    // USER ID
    public User getUserId() {
        return userId.get();
    }

    public void setUserId(User userId) {
        this.userId.set(userId);
    }

    public ObjectProperty<User> userIdProperty() {
        return userId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (getId() != null ? getId().hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof CustomerOrder)) {
            return false;
        }

        CustomerOrder other = (CustomerOrder) object;

        if ((this.getId() == null && other.getId() != null)
                || (this.getId() != null
                && !this.getId().equals(other.getId()))) {
            return false;
        }

        return true;
    }

    @Override
    public String toString() {
        return "CustomerOrder[ id=" + getId() + " ]";
    }
}

