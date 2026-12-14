public class DemoData {
    public static Category catalog() {
        Category root = new Category("Інтернет-магазин");

        Category laptops = new Category("Ноутбуки");
        laptops.add(new Product("Lenovo IdeaPad", 32000));
        laptops.add(new Product("ASUS ZenBook", 41000));
        laptops.add(new Product("Acer Swift", 27500));

        Category phones = new Category("Телефони");
        phones.add(new Product("Samsung Galaxy", 15500));
        phones.add(new Product("Google Pixel", 23000));

        Category accessories = new Category("Аксесуари");
        accessories.add(new Product("Миша Logitech", 850));
        Bundle kit = new Bundle("Набір периферії", 10);
        kit.add(new Product("Клавіатура", 1400));
        kit.add(new Product("Навушники", 1600));
        accessories.add(kit);

        Category software = new Category("Програми");
        software.add(new DigitalProduct("Антивірус", 640, "https://example.com/antivirus"));

        root.add(laptops);
        root.add(phones);
        root.add(accessories);
        root.add(software);
        return root;
    }

    public static void fill(ShopFacade shop) {
        shop.pay(shop.placeOrder("Коваленко", "Lenovo IdeaPad"));
        shop.placeOrder("Шевченко", "Samsung Galaxy");
        shop.ship(shop.placeOrder("Бондар", "Миша Logitech"));
        shop.cancel(shop.placeOrder("Ткаченко", "ASUS ZenBook"));
        shop.pay(shop.placeOrder("Коваленко", "Набір периферії"));
        shop.ship(shop.placeOrder("Мельник", "Google Pixel"));
        shop.placeOrder("Шевченко", "Acer Swift");
        shop.pay(shop.placeOrder("Кравченко", "Антивірус"));
    }
}
