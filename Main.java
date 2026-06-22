import java.util.*;

public class Main {
    static void main() {
        int totalCost = 0;
        Map<Address, Integer> costPerAddress = new HashMap<>();
        Address address1 = new Address();
        address1.country = "Russia";
        address1.city = "Moscow";
        costPerAddress.put(address1, 250);

        Address address2 = new Address();
        address2.country = "Russia";
        address2.city = "SPB";
        costPerAddress.put(address2, 300);

        Address address3 = new Address();
        address3.country = "Russia";
        address3.city = "Kazan";
        costPerAddress.put(address3, 200);

        Scanner sc = new Scanner(System.in);

        Set<String> uniqueCountries = new HashSet<>();

        while (true) {
            System.out.println("Введите страну: ");
            String country = sc.nextLine();
            if(country.equals("end")) {
                break;
            }
            System.out.println("Введите город: ");
            String city = sc.nextLine();
            System.out.println("Введите вес (кг): ");
            int weight = sc.nextInt();
            sc.nextLine();
            Address searchAddress = new Address();
            searchAddress.country = country;
            searchAddress.city = city;
            Integer pricePerKg = costPerAddress.get(searchAddress);
            if (pricePerKg == null) {
                System.out.println("Доставки по этому адресу нет");
            } else {
                int currentOrderCost = pricePerKg * weight;
                totalCost += currentOrderCost;
                System.out.println("Стоимость доставки: " + currentOrderCost);
                System.out.println("Общая стоимость всех доставок: " + totalCost);
                uniqueCountries.add(country);
                System.out.println("Количество уникальных стран: " + uniqueCountries.size());
            }
        }

    }
}
