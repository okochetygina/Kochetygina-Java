public class EvenNumbers {
    public static void main(String[] args) {
        // Создаем массив с числами
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        
        // Выводим четные числа
        System.out.println("Четные числа:");
        
        // Перебираем каждое число в массиве
        for (int i = 0; i < 10; i++) {
            // Берем текущее число
            int currentNumber = numbers[i];
            
            // Проверяем: если число делится на 2 без остатка - оно четное
            if (currentNumber % 2 == 0) {
                // Выводим это число
                System.out.print(currentNumber + " ");
            }
        }
        
        // Переходим на новую строку после вывода всех чисел
        System.out.println();
    }
}