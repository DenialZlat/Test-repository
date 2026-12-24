import java.util.*;

public class ExceptionTest {
    
    // Завдання 1: Ділення на нуль
    public static int divide(int a, int b) {
        try {
            return a / b;
        } catch (ArithmeticException e) {
            System.out.println("Помилка: Дiлення на нуль!");
            return 0;
        }
    }

    // Завдання 2: Обробка некоректного введення
    public static int getValidInteger() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            try {
                System.out.print("Введiть цiле число: ");
                return scanner.nextInt();
            } 
            
            catch (InputMismatchException e) {
                System.out.println("Помилка: Введено не число. Спробуйте ще раз.");
                scanner.next();
            }
        }
    }

    // Завдання 3: Масивний індекс
    public static int getElementAtIndex(int[] array, int index) {
        try {
            return array[index];
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Помилка: Iндекс виходить за межi масиву.");
            return -1;
        }
    }

    // Завдання 4: Каст до неправильного типу
    public static void castElements() {
        List<Object> list = new ArrayList<>();

        list.add("Тестовий текст для тестування");
        list.add(42);

        for (Object obj : list) {
            try {
                Integer num = (Integer) obj;
                System.out.println("Число: " + num);
            } catch (ClassCastException e) {
                System.out.println("Помилка: Неможливо привести об'єкт до Integer -> " + obj);
            }
        }
    }

      // Тест
    public static void main(String[] args) {

        System.out.println("Результат дiлення: " + divide(10, 2));
        System.out.println("Результат дiлення: " + divide(10, 0));

        int validInt = getValidInteger();
        System.out.println("Введене число: " + validInt);

        int[] arr = {1, 2, 3};
        System.out.println("Елемент за iндексом: " + getElementAtIndex(arr, 5));

        castElements();
    }
}