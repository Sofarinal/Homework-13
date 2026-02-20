public class Main {
    public static void main(String[] args) {
        System.out.println("=== ТЕСТИРОВАНИЕ ТОВАРОВ ===");

        Product product1 = new Product(101, "Ноутбук", 75000, "Электроника");
        Product product2 = new Product(102, "Мышь", 1500, "Аксессуары");
        Product product3 = new Product(101, "Ноутбук", 75000, "Электроника");
        Product product4 = new Product(101, "Ноутбук", 80000, "Электроника");
        Product product5 = new Product(101, "Ноутбук", 75000, "Компьютеры");
        Product product6 = null;

        System.out.println("product1: " + product1);
        System.out.println("product2: " + product2);
        System.out.println("product3: " + product3);
        System.out.println("product4: " + product4);
        System.out.println("product5: " + product5);
        System.out.println("product6: " + product6);

        System.out.println("--- Сравнение товаров ---");
        System.out.println("product1.equals(product2): " + product1.equals(product2));
        System.out.println("product1.equals(product3): " + product1.equals(product3));
        System.out.println("product1.equals(product4): " + product1.equals(product4));
        System.out.println("product1.equals(product5): " + product1.equals(product5));
        System.out.println("product1.equals(null): " + product1.equals(null));

        System.out.println("=== ТЕСТИРОВАНИЕ ЗАКАЗОВ ===");

        Product[] basket1 = {product1, product2};
        Product[] basket2 = {product1, product2};
        Product[] basket3 = {product2, product1};
        Product[] basket4 = {product1, product2, product3};
        Product[] basket5 = {product1, product6};

        Order order1 = new Order("Иван Петров", basket1);
        Order order2 = new Order("Иван Петров", basket2);
        Order order3 = new Order("Иван Петров", basket3);
        Order order4 = new Order("Иван Петров", basket4);
        Order order5 = new Order("Анна Смирнова", basket1);
        Order order6 = new Order("Иван Петров", basket5);
        Order order7 = new Order(null, basket1);
        Order order8 = new Order("Иван Петров", null);

        System.out.println("order1: " + order1);
        System.out.println("order2: " + order2);
        System.out.println("order3: " + order3);
        System.out.println("order4: " + order4);
        System.out.println("order5: " + order5);
        System.out.println("order6: " + order6);
        System.out.println("order7: " + order7);
        System.out.println("order8: " + order8);

        System.out.println("--- Сравнение заказов ---");
        System.out.println("order1.equals(order2): " + order1.equals(order2));
        System.out.println("order1.equals(order3): " + order1.equals(order3));
        System.out.println("order1.equals(order4): " + order1.equals(order4));
        System.out.println("order1.equals(order5): " + order1.equals(order5));
        System.out.println("order1.equals(order6): " + order1.equals(order6));
        System.out.println("order1.equals(order7): " + order1.equals(order7));
        System.out.println("order1.equals(order8): " + order1.equals(order8));
        System.out.println("order7.equals(order7): " + order7.equals(order7));
        System.out.println("order8.equals(null): " + order8.equals(null));
    }
}