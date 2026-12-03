package shop;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Category electronics = new Category(1, "Електроніка");
        Category smartphones = new Category(2, "Смартфони");
        Category accessories = new Category(3, "Аксесуари");

        List<Product> catalog = List.of(
                new Product(1, "Ноутбук", 19999.99, "Високопродуктивний ноутбук для роботи та ігор", electronics),
                new Product(2, "Смартфон", 12999.50, "Смартфон з великим екраном та високою автономністю", smartphones),
                new Product(3, "Навушники", 2499.00, "Бездротові навушники з шумозаглушенням", accessories)
        );

        Scanner scanner = new Scanner(System.in);
        Cart cart = new Cart();
        List<Order> orders = new ArrayList<>();

        while (true) {
            System.out.println("\nВиберіть опцію:");
            System.out.println("1 - Переглянути список товарів");
            System.out.println("2 - Додати товар до кошика");
            System.out.println("3 - Переглянути кошик");
            System.out.println("4 - Зробити замовлення");
            System.out.println("5 - Видалити товар з кошика");
            System.out.println("6 - Пошук товарів за назвою або категорією");
            System.out.println("7 - Історія замовлень");
            System.out.println("0 - Вийти");

            int choice = Integer.parseInt(scanner.nextLine().trim());
            switch (choice) {
                case 1 -> catalog.forEach(System.out::println);
                case 2 -> {
                    System.out.println("Введіть ID товару для додавання до кошика:");
                    Product product = findById(catalog, Integer.parseInt(scanner.nextLine().trim()));
                    if (product == null) {
                        System.out.println("Товар з таким ID не знайдено");
                    } else {
                        cart.addProduct(product);
                    }
                }
                case 3 -> System.out.println(cart);
                case 4 -> {
                    if (cart.getProducts().isEmpty()) {
                        System.out.println("Кошик порожній. Додайте товари перед оформленням замовлення.");
                    } else {
                        Order order = new Order(cart);
                        orders.add(order);
                        System.out.println("Замовлення оформлено:");
                        System.out.println(order);
                        cart.clear();
                    }
                }
                case 5 -> {
                    System.out.println("Введіть ID товару для видалення з кошика:");
                    Product product = findById(cart.getProducts(), Integer.parseInt(scanner.nextLine().trim()));
                    if (product == null || !cart.removeProduct(product)) {
                        System.out.println("Товару з таким ID немає в кошику");
                    }
                }
                case 6 -> {
                    System.out.println("Введіть назву або категорію:");
                    String query = scanner.nextLine().trim().toLowerCase();
                    catalog.stream()
                            .filter(p -> p.getName().toLowerCase().contains(query)
                                    || p.getCategory().getName().toLowerCase().contains(query))
                            .forEach(System.out::println);
                }
                case 7 -> {
                    if (orders.isEmpty()) {
                        System.out.println("Історія замовлень порожня");
                    }
                    orders.forEach(System.out::println);
                }
                case 0 -> {
                    System.out.println("Дякуємо, що використовували наш магазин!");
                    return;
                }
                default -> System.out.println("Невідома опція. Спробуйте ще раз.");
            }
        }
    }

    private static Product findById(List<Product> products, int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }
}
