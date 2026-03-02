import java.util.Scanner;
public class Main {
    public static double fee(double price, int weight) {
        // цена товара (price) + вес товара (weight)
        // расчет: комиссия = 0.01 * price, доставка = 100 * weigh
        double commission = 0.01 * price;
        double delivery = 100 * weight;
        return commission + delivery;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("КУ! ВВЕДИ СТОИМОСТЬ ТОВАРА!");
        double price = scanner.nextDouble();
        System.out.println("ЗДОРОВО! А ТЕПЕРЬ ВЕС ТОВАРА (в кг)!");
        int weight = scanner.nextInt();
        double totalCost = fee(price, weight);
        double commission = 0.01 * price;
        double delivery = 100 * weight;
        System.out.println("Комиссия: " + commission + " руб.");
        System.out.println("Доставка: " + delivery + " руб.");
        System.out.println("Итого: " + totalCost + " руб.");
    }
}