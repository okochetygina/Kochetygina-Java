import java.util.Scanner;

public class StringComparison {
    public static void main(String[] args) {
        // Создаем сканер для чтения текста
        Scanner scanner = new Scanner(System.in);
        
        // Просим ввести первую строку
        System.out.print("Введите первую строку: ");
        String text1 = scanner.nextLine();
        
        // Просим ввести вторую строку
        System.out.print("Введите вторую строку: ");
        String text2 = scanner.nextLine();
        
        // Проверяем, одинаковые ли строки
        boolean areEqual = text1.equals(text2);
        
        // Выводим результат
        if (areEqual) {
            System.out.println("Строки идентичны");
        } else {
            System.out.println("Строки неидентичны");
        }
        
        // Закрываем сканер
        scanner.close();
    }
}