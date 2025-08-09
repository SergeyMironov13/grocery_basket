import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String[] products = {"Молоко", "Хлеб", "Гречневая крупа"};

        int[] prices = {50, 14, 80};

        int[] cart = new int[products.length];
        int sumProducts = 0;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Список возможных товаров для покупки:");
        for (int i = 0; i < products.length; i++) {
            System.out.println((i + 1) + ". " + products[i] + " " + prices[i] + " руб/шт");
        }

        while (true) {
            System.out.println("Выберите номер товара и количество или введите end");
            String input = scanner.nextLine();
            if ("end".equals(input)) {
                break;
            }

            String[] parts = input.split(" ");
            int productNumber = Integer.parseInt(parts[0]) - 1; //номер
            int productCount = Integer.parseInt(parts[1]);//кол-во
            cart[productNumber] = productCount;

        }
        System.out.println("\nВаша корзина:");
        for (int i = 0; i < cart.length; i++) {
            if (cart[i] > 0) {
                int productSum = cart[i] * prices[i];
                System.out.printf("%s %d шт %d руб/шт %d руб в сумме%n",
                        products[i], cart[i], prices[i], productSum);
                sumProducts += productSum;
            }
        }

        System.out.println("Итого " + sumProducts + " руб");

    }
}