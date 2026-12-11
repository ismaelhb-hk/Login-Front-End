
package login.front.end.model;

import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigInteger;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleObjectProperty;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.LongProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.ObjectProperty;

@XmlRootElement(name = "user")
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    private SimpleIntegerProperty zip;
    private SimpleLongProperty id;
    private SimpleObjectProperty<BigInteger> phone;

    private SimpleStringProperty city;
    private SimpleStringProperty email;
    private SimpleStringProperty firstName;
    private SimpleStringProperty lastName;
    private SimpleStringProperty middleInitial;
    private SimpleStringProperty password;
    private SimpleStringProperty state;
    private SimpleStringProperty street;

    // Constructor sin parámetros
    public User() {
        this.zip = new SimpleIntegerProperty(0);
        this.id = new SimpleLongProperty(0);
        this.phone = new SimpleObjectProperty<>();

        this.city = new SimpleStringProperty();
        this.email = new SimpleStringProperty();
        this.firstName = new SimpleStringProperty();
        this.lastName = new SimpleStringProperty();
        this.middleInitial = new SimpleStringProperty();
        this.password = new SimpleStringProperty();
        this.state = new SimpleStringProperty();
        this.street = new SimpleStringProperty();
    }

    // Constructor con todos los parámetros
    public User(Integer zip, Long id, BigInteger phone,
                String city, String email, String firstName,
                String lastName, String middleInitial,
                String password, String state, String street) {

        this.zip = new SimpleIntegerProperty(zip != null ? zip : 0);
        this.id = new SimpleLongProperty(id != null ? id : 0);
        this.phone = new SimpleObjectProperty<>(phone);

        this.city = new SimpleStringProperty(city);
        this.email = new SimpleStringProperty(email);
        this.firstName = new SimpleStringProperty(firstName);
        this.lastName = new SimpleStringProperty(lastName);
        this.middleInitial = new SimpleStringProperty(middleInitial);
        this.password = new SimpleStringProperty(password);
        this.state = new SimpleStringProperty(state);
        this.street = new SimpleStringProperty(street);
    }

    // Constructor original
    public User(Long id) {
        this();
        setId(id);
    }

    // ZIP
    public Integer getZip() {
        return zip.get();
    }

    public void setZip(Integer zip) {
        this.zip.set(zip != null ? zip : 0);
    }

    public IntegerProperty zipProperty() {
        return zip;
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

    // PHONE
    public BigInteger getPhone() {
        return phone.get();
    }

    public void setPhone(BigInteger phone) {
        this.phone.set(phone);
    }

    public ObjectProperty<BigInteger> phoneProperty() {
        return phone;
    }

    // CITY
    public String getCity() {
        return city.get();
    }

    public void setCity(String city) {
        this.city.set(city);
    }

    public StringProperty cityProperty() {
        return city;
    }

    // EMAIL
    public String getEmail() {
        return email.get();
    }

    public void setEmail(String email) {
        this.email.set(email);
    }

    public StringProperty emailProperty() {
        return email;
    }

    // FIRST NAME
    public String getFirstName() {
        return firstName.get();
    }

    public void setFirstName(String firstName) {
        this.firstName.set(firstName);
    }

    public StringProperty firstNameProperty() {
        return firstName;
    }

    // LAST NAME
    public String getLastName() {
        return lastName.get();
    }

    public void setLastName(String lastName) {
        this.lastName.set(lastName);
    }

    public StringProperty lastNameProperty() {
        return lastName;
    }

    // MIDDLE INITIAL
    public String getMiddleInitial() {
        return middleInitial.get();
    }

    public void setMiddleInitial(String middleInitial) {
        this.middleInitial.set(middleInitial);
    }

    public StringProperty middleInitialProperty() {
        return middleInitial;
    }

    // PASSWORD
    public String getPassword() {
        return password.get();
    }

    public void setPassword(String password) {
        this.password.set(password);
    }

    public StringProperty passwordProperty() {
        return password;
    }

    // STATE
    public String getState() {
        return state.get();
    }

    public void setState(String state) {
        this.state.set(state);
    }

    public StringProperty stateProperty() {
        return state;
    }

    // STREET
    public String getStreet() {
        return street.get();
    }

    public void setStreet(String street) {
        this.street.set(street);
    }

    public StringProperty streetProperty() {
        return street;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (getId() != null ? getId().hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof User)) {
            return false;
        }

        User other = (User) object;

        if ((this.getId() == null && other.getId() != null)
                || (this.getId() != null
                && !this.getId().equals(other.getId()))) {
            return false;
        }

        return true;
    }

    @Override
    public String toString() {
        return "User[ id=" + getId() + " ]";
    }
}
