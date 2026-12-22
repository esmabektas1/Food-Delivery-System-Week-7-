
package deliverysystem;
public class MenuItem {
    private String name;
    private double price;
    private int quantity;

    public MenuItem(String name, double price, int quantity) throws InvalidQuantityException {
        this.name = name;
        setPrice(price);
        setQuantity(quantity);
    }

    // Defensive copy (kopya döndürme) için yardımcı copy constructor
    public MenuItem(MenuItem other) {
        this.name = other.name;
        this.price = other.price;
        this.quantity = other.quantity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Fiyat pozitif olmalıdır!");
        }
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) throws InvalidQuantityException {
        if (quantity <= 0) {
            throw new InvalidQuantityException("Adet 0 veya negatif olamaz! Girilen: " + quantity);
        }
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return price * quantity;
    }

    @Override
    public String toString() {
        return name + " x" + quantity + " (" + price + " TL) = " + getTotalPrice() + " TL";
    }
}