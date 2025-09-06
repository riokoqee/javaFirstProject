import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Введите номер задания: (1-10)");
        String numberTask = sc.nextLine();

        if (numberTask.equals("1")) {
            firstTask();
        }
        else if (numberTask.equals("2")) {
            secondTask();
        }
        else if (numberTask.equals("3")) {
            thirdTask();
        }
        else if (numberTask.equals("4")) {
            fourthTask();
        }
        else if (numberTask.equals("5")) {
            fifthTask();
        }
        else if (numberTask.equals("6")) {
            sixthTask();
        }
        else if (numberTask.equals("7")) {
            seventhTask();
        }
        else if (numberTask.equals("8")) {
            eighthTask();
        }
        else if (numberTask.equals("9")) {
            ninthTask();
        }
        else if (numberTask.equals("10")) {
            tenthTask();
        }
        else {
            System.out.println("Такого задания нет.");
        }
    }

    public static void firstTask() { // Приветствие
        System.out.println("Введите ваш псевдоним:");
        String userName = sc.nextLine();

        System.out.println("Введите ваш возраст:");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.println("Привет, " + userName + "! Тебе " + age + " лет.");
    }

    public static void secondTask() {
        System.out.println("Введите температуру в цельсиях:");
        double temperatureCelcius = sc.nextDouble();
        sc.nextLine();

        double temperatureFahrenheit = (temperatureCelcius  * (double) 9 / 5) + 32;
        System.out.println("Данная температура в фаренгейтах: " + temperatureFahrenheit);
    }

    public static void thirdTask() {
        System.out.println("Введите число высоты:");
        int height = sc.nextInt();
        sc.nextLine();

        System.out.println("Введите число ширины:");
        int width = sc.nextInt();
        sc.nextLine();

        int perimeter = 2 * (height + width);
        int area = width * height;

        System.out.println("Периметр: " + perimeter);
        System.out.println("Площадь: " + area);
    }

    public static void fourthTask() {
        System.out.println("Введите число:");
        int number = sc.nextInt();
        sc.nextLine();

        if (number < 0) {
            System.out.println("Число является отрицательным.");
        }
        else if (number > 0) {
            System.out.println("Число является положительным.");
        }
        else {
            System.out.println("Число является нулем.");
        }
    }
    public static void fifthTask() {
        System.out.println("Введите число:");
        int number = sc.nextInt();
        sc.nextLine();

        if (number % 2 == 0) {
            System.out.println("Число четное.");
        }
        else {
            System.out.println("Число нечетное.");
        }
    }
    public static void sixthTask() {
        System.out.println("Введите массив из трех чисел:");
        int firstNumber = sc.nextInt();
        sc.nextLine();

        int secondNumber = sc.nextInt();
        sc.nextLine();

        int thirdNumber = sc.nextInt();
        sc.nextLine();

        int[] numbers =  {firstNumber, secondNumber, thirdNumber};
        int min = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }

        System.out.println("Наименьшим числом является: " + min);
    }

    public static void seventhTask() {
        System.out.println("Введите вашу оценку (0-100):");
        int grade = sc.nextInt();
        sc.nextLine();

        if (grade >= 90 && grade <= 100) {
            System.out.println("Ваша оценка в буквенной форме: A");
        }
        else if (grade >= 80 && grade <= 89) {
            System.out.println("Ваша оценка в буквенной форме: B");
        }
        else if (grade >= 70 && grade <= 79) {
            System.out.println("Ваша оценка в буквенной форме: C");
        }
        else if (grade >= 60 && grade <= 69) {
            System.out.println("Ваша оценка в буквенной форме: D");
        }
        else {
            System.out.println("Ваша оценка в буквенной форме: F");
        }
    }

    public static void eighthTask() {
        System.out.println("Введите число: ");
        int number  = sc.nextInt();
        sc.nextLine();

        int sum = 0;
        for (int i = 1; i <= number; i++)  {
            sum += i;
        }

        System.out.println("Сложение всех чисел от 1 до вашего числа: " + sum);
    }

    public static void ninthTask() {
        int sum = 0;

        while (true) {
            System.out.println("Введите массив чисел (0 = завершение).");
            int number = sc.nextInt();

            if (number == 0) {
                break;
            }

            else if (number > 0) {
                sum += number;
            }
        }

        System.out.println("Сложение всех положительных чисел: " + sum);
    }

    public static void tenthTask() {
        System.out.println("Введите ваш возраст: ");
        int age  = sc.nextInt();
        sc.nextLine();

        if (age < 12) {
            System.out.println("Вы являетесь ребенком.");
        }
        else if (age < 18) {
            System.out.println("Вы являетесь подростком.");
        }
        else {
            System.out.println("Вы являетесь взрослым.");
        }
    }
}