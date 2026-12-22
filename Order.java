/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deliverysystem;


import java.util.ArrayList;

public class Order {
    // Static sabitler ve sayaçlar
    private static int nextOrderNumber = 1001;
    public static final double MIN_ORDER = 100.0;
    public static final double DELIVERY_FEE = 20.0;
    private static int completedOrders = 0;
    private static double totalRevenue = 0.0;

    // Nesne değişkenleri
    private int orderNumber;
    private Customer customer;
    private ArrayList<MenuItem> items;
    private Coupon coupon;
    private boolean completed;

    public Order(Customer customer) {
        this.orderNumber = nextOrderNumber++;
        this.customer = customer;
        this.items = new ArrayList<>();
        this.coupon = null;
        this.completed = false;
    }

    public int getOrderNumber() {
        return orderNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    // Dışarıdan listenin değiştirilmesini önlemek için kopya döndürür
    public ArrayList<MenuItem> getItems() {
        ArrayList<MenuItem> copy = new ArrayList<>();
        for (MenuItem item : items) {
            copy.add(new MenuItem(item));
        }
        return copy;
    }

    public void addItem(MenuItem item) throws InvalidQuantityException {
        for (MenuItem existing : items) {
            if (existing.getName().equalsIgnoreCase(item.getName())) {
                existing.setQuantity(existing.getQuantity() + item.getQuantity());
                return;
            }
        }
        items.add(new MenuItem(item));
    }

    public void removeItem(String name) throws ItemNotFoundException {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getName().equalsIgnoreCase(name)) {
                items.remove(i);
                return;
            }
        }
        throw new ItemNotFoundException("Siparişte '" + name + "' bulunamadı!");
    }

    public void updateQuantity(String name, int quantity) throws ItemNotFoundException, InvalidQuantityException {
        for (MenuItem item : items) {
            if (item.getName().equalsIgnoreCase(name)) {
                item.setQuantity(quantity);
                return;
            }
        }
        throw new ItemNotFoundException("Güncellenecek ürün '" + name + "' siparişte bulunamadı!");
    }

    public double getSubtotal() {
        double subtotal = 0.0;
        for (MenuItem item : items) {
            subtotal += item.getTotalPrice();
        }
        return subtotal;
    }

    public void applyCoupon(Coupon coupon) {
        this.coupon = coupon;
    }

    public double checkout() throws MinimumOrderException {
        if (completed) {
            System.out.println("Hata: Sipariş #" + orderNumber + " zaten tamamlanmış!");
            return 0.0;
        }

        double subtotal = getSubtotal();
        if (subtotal < MIN_ORDER) {
            throw new MinimumOrderException(
                "Minimum sipariş tutarı " + MIN_ORDER + " TL olmalıdır. Mevcut tutar: " + subtotal + " TL"
            );
        }

        double discount = 0.0;
        if (coupon != null && subtotal >= coupon.getMinSubtotal()) {
            discount = subtotal * coupon.getDiscountRate();
        }

        double total = (subtotal - discount) + DELIVERY_FEE;

        // Fiş yazdırma
        System.out.println("\n================ SİPARİŞ FİŞİ ================");
        System.out.println("Sipariş No   : #" + orderNumber);
        System.out.println("Müşteri      : " + customer.getName());
        System.out.println("Adres        : " + customer.getAddress());
        System.out.println("----------------------------------------------");
        for (MenuItem item : items) {
            System.out.println(" - " + item);
        }
        System.out.println("----------------------------------------------");
        System.out.printf("Ara Toplam   : %.2f TL\n", subtotal);
        if (coupon != null && discount > 0) {
            System.out.printf("Kupon (%s): -%.2f TL\n", coupon.getCode(), discount);
        } else if (coupon != null) {
            System.out.println("Kupon (" + coupon.getCode() + "): Uygulanmadı (min. tutar sağlanmadı)");
        }
        System.out.printf("Teslimat     : %.2f TL\n", DELIVERY_FEE);
        System.out.printf("TOPLAM       : %.2f TL\n", total);
        System.out.println("==============================================\n");

        completed = true;
        completedOrders++;
        totalRevenue += total;
        return total;
    }

    // Static getter metotları
    public static int getCompletedOrders() {
        return completedOrders;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }
}