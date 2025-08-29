import java.util.Scanner;

public class NumberOperations {
    public static void main(String[] args) {
        // Создаем сканер для чтения чисел с клавиатуры
        Scanner scanner = new Scanner(System.in);
        
        // Просим ввести число a
        System.out.print("Введите число a: ");
        int a = scanner.nextInt();
        
        // Просим ввести число b
        System.out.print("Введите число b: ");
        int b = scanner.nextInt();
        
        // Сравниваем числа
        if (a > b) {
            System.out.println("a > b");
        }
        if (a < b) {
            System.out.println("a < b");
        }
        if (a == b) {
            System.out.println("a = b");
        }
        
        // Считаем и выводим результаты
        int sum = a + b;
        int difference = a - b;
        int product = a * b;
        
        System.out.println("Сложение: " + a + " + " + b + " = " + sum);
        System.out.println("Вычитание: " + a + " - " + b + " = " + difference);
        System.out.println("Умножение: " + a + " * " + b + " = " + product);
        
        // Деление с проверкой на ноль
        if (b != 0) {
            int division = a / b;
            System.out.println("Деление: " + a + " / " + b + " = " + division);
        } else {
            System.out.println("Деление на ноль невозможно!");
        }
        
        // Закрываем сканер
        scanner.close();
    }
}