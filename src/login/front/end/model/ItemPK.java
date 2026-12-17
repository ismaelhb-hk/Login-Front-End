
package login.front.end.model;

import java.io.Serializable;

import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.LongProperty;

public class ItemPK implements Serializable {

    private static final long serialVersionUID = 1L;

    private SimpleLongProperty orderId;
    private SimpleLongProperty productId;

    // Constructor sin parámetros
    public ItemPK() {
        this.orderId = new SimpleLongProperty(0);
        this.productId = new SimpleLongProperty(0);
    }

    // Constructor con parámetros
    public ItemPK(long orderId, long productId) {
        this.orderId = new SimpleLongProperty(orderId);
        this.productId = new SimpleLongProperty(productId);
    }

    // ORDER ID
    public long getOrderId() {
        return orderId.get();
    }

    public void setOrderId(long orderId) {
        this.orderId.set(orderId);
    }

    public LongProperty orderIdProperty() {
        return orderId;
    }

    // PRODUCT ID
    public long getProductId() {
        return productId.get();
    }

    public void setProductId(long productId) {
        this.productId.set(productId);
    }

    public LongProperty productIdProperty() {
        return productId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) getOrderId();
        hash += (int) getProductId();
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof ItemPK)) {
            return false;
        }

        ItemPK other = (ItemPK) object;

        if (this.getOrderId() != other.getOrderId()) {
            return false;
        }

        if (this.getProductId() != other.getProductId()) {
            return false;
        }

        return true;
    }

    @Override
    public String toString() {
        return "ItemPK[ orderId=" + getOrderId()
                + ", productId=" + getProductId() + " ]";
    }
}
