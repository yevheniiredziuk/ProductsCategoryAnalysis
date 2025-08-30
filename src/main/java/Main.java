import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();

        // Weapons
        products.add(new Product("Assault Rifle M4", "Weapons", 1200));
        products.add(new Product("Sniper Rifle Horizon's Lord", "Weapons", 8000));
        products.add(new Product("Combat Knife", "Weapons", 150));

        // Uniform & Gear
        products.add(new Product("Tactical Helmet", "Uniform & Gear", 600));
        products.add(new Product("Bulletproof Vest", "Uniform & Gear", 1200));
        products.add(new Product("Combat Boots", "Uniform & Gear", 200));

        // Communication
        products.add(new Product("Military Radio PRC-152", "Communication", 3500));
        products.add(new Product("Satellite Phone", "Communication", 4500));
        products.add(new Product("Signal Flare Gun", "Communication", 300));

        // Vehicles
        products.add(new Product("Armored Personnel Carrier", "Vehicles", 750000));
        products.add(new Product("Military Jeep", "Vehicles", 55000));
        products.add(new Product("Tactical Drone", "Vehicles", 25000));

        // Medical Supplies
        products.add(new Product("First Aid Kit", "Medical Supplies", 75));
        products.add(new Product("Field Stretcher", "Medical Supplies", 400));
        products.add(new Product("Combat Tourniquet", "Medical Supplies", 50));

        Map<String, List<Product>> groupByCategories = products.stream()
                .collect(Collectors.groupingBy(Product::category));

        System.out.println("Products grouped by categories:\n");
        groupByCategories.forEach((category, productList) ->
                System.out.println(category + " : " + productList));
        System.out.println("_".repeat(100));

        System.out.println("Average price in each category:\n");
        Map<String, Double> averagedPrice = products.stream()
                .collect(Collectors.groupingBy(Product::category,
                        Collectors.averagingDouble(Product::price)));
        averagedPrice.forEach((categories, price) ->
                System.out.printf("%-16s : %.2f$\n", categories, price));
            /*
            Average price in each category:

            Weapons          : 3116.67$
            Medical Supplies : 175.00$
            Uniform & Gear   : 666.67$
            Vehicles         : 276666.67$
            Communication    : 2766.67$
             */
        System.out.println("_".repeat(100));

        System.out.println("Find category with highest average price:\n");
        averagedPrice.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .ifPresentOrElse(max -> System.out.printf("%s : %.2f$",max.getKey(), max.getValue()),
                        () -> System.out.println("No category with highest average price found") );

    }
}
