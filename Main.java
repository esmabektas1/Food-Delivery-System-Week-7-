/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package deliverysystem;


public class Main {
    public static void main(String[] args) {
        // 1. Müşterileri oluşturma
        Customer customer1 = new Customer("Ahmet Yılmaz", "0555 111 22 33", "Atatürk Cd. No:12", "Melikgazi", "Kayseri");
        Customer customer2 = new Customer("Ayşe Demir", "0555 444 55 66", "Cumhuriyet Mah. 5. Sk", "Kocasinan", "Kayseri");

        // 2. Siparişleri oluşturma (Otomatik sipariş numaraları: 1001, 1002, 1003)
        Order order1 = new Order(customer1);
        Order order2 = new Order(customer2);
        Order order3 = new Order(customer1);

        System.out.println("Oluşturulan Sipariş No'lar: " + order1.getOrderNumber() + ", " + order2.getOrderNumber() + ", " + order3.getOrderNumber());

        // Kuponlar
        Coupon validCoupon = new Coupon("INDIRIM20", 0.20, 150.0); // %20 indirim, min 150 TL
        Coupon highMinCoupon = new Coupon("VIP50", 0.50, 500.0);   // %50 indirim, min 500 TL

        try {
            // Order 1: Ürün ekleme (aynı ürünü iki kez ekleme), güncelleme ve silme
            order1.addItem(new MenuItem("Hamburger", 120.0, 1));
            order1.addItem(new MenuItem("Hamburger", 120.0, 1)); // Adet 2 olur
            order1.addItem(new MenuItem("Kola", 30.0, 2));
            order1.addItem(new MenuItem("Patates", 40.0, 1));

            order1.updateQuantity("Kola", 1); // Kola adedini 1 yap
            order1.removeItem("Patates");     // Patatesi sil

            // Kuponun uygulandığı checkout
            order1.applyCoupon(validCoupon);
            order1.checkout();

            // Tamamlanmış siparişi tekrar tamamlamaya çalışma
            order1.checkout();

            // Order 2: Kuponun uygulanmadığı (min tutar yetersiz) checkout
            order2.addItem(new MenuItem("Pizza", 200.0, 1));
            order2.applyCoupon(highMinCoupon); // 200 < 500 olduğu için uygulanmayacak
            order2.checkout();

        } catch (InvalidQuantityException | ItemNotFoundException | MinimumOrderException e) {
            System.out.println("Beklenmeyen hata: " + e.getMessage());
        }

        // --- Özel İstisnaların (Exceptions) Test Edilmesi ---

        // 1. InvalidQuantityException testi
        try {
            MenuItem invalidItem = new MenuItem("Ayran", 20.0, 0);
        } catch (InvalidQuantityException e) {
            System.out.println("[Yakalanan Hata 1 - InvalidQuantityException]: " + e.getMessage());
        }

        // 2. ItemNotFoundException testi
        try {
            order2.removeItem("Lahmacun");
        } catch (ItemNotFoundException e) {
            System.out.println("[Yakalanan Hata 2 - ItemNotFoundException]: " + e.getMessage());
        }

        // 3. MinimumOrderException testi (Order 3 tutarı 100 TL'nin altında)
        try {
            order3.addItem(new MenuItem("Çorba", 60.0, 1));
            order3.checkout();
        } catch (MinimumOrderException | InvalidQuantityException e) {
            System.out.println("[Yakalanan Hata 3 - MinimumOrderException]: " + e.getMessage());
        }

        // Static istatistikleri sınıf adıyla yazdırma
        System.out.println("\n--- GENEL İSTATİSTİKLER ---");
        System.out.println("Tamamlanan Sipariş Sayısı: " + Order.getCompletedOrders());
        System.out.printf("Toplam Ciro (Revenue)    : %.2f TL\n", Order.getTotalRevenue());
    }
}