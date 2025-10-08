import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1
        System.out.println("\n ЗАДАЧА 1");
        System.out.print("Введите x: ");
        double x1 = scanner.nextDouble();
        System.out.print("Введите a: ");
        double a1 = scanner.nextDouble();
        System.out.print("Введите b: ");
        double b1 = scanner.nextDouble();

        double y1;
        if (x1 <= 3) {
            y1 = b1 + 2 * Math.log(Math.abs(x1));
        } else {
            y1 = (x1 * x1) / (x1 * x1 + a1);
        }
        System.out.println("Результат: y = " + y1);

        // 4
        System.out.println("\nЗАДАЧА 4");
        System.out.print("Введите x: ");
        double x4 = scanner.nextDouble();
        System.out.print("Введите a: ");
        double a4 = scanner.nextDouble();
        System.out.print("Введите b: ");
        double b4 = scanner.nextDouble();

        double y4;
        if (x4 <= 2) {
            y4 = (a4 + x4 * x4) / (b4 + Math.log(Math.abs(x4)) + 1);
        } else {
            y4 = Math.exp(x4) + x4 * x4;
        }
        System.out.println("Результат: y = " + y4);

        // 7
        System.out.println("\nЗАДАЧА 7");
        System.out.print("Введите x: ");
        double x7 = scanner.nextDouble();
        System.out.print("Введите a: ");
        double a7 = scanner.nextDouble();
        System.out.print("Введите b: ");
        double b7 = scanner.nextDouble();

        double y7;
        if (x7 > 3) {
            y7 = (a7 + x7) * Math.atan(a7 * x7);
        } else {
            y7 = Math.cos(b7 + x7 * x7 * x7);
            y7 = y7 * y7; // cos в квадрате
        }
        System.out.println("Результат: y = " + y7);

        // 10
        System.out.println("\nЗАДАЧА 10");
        System.out.print("Введите x: ");
        double x10 = scanner.nextDouble();
        System.out.print("Введите a: ");
        double a10 = scanner.nextDouble();
        System.out.print("Введите b: ");
        double b10 = scanner.nextDouble();

        double y10;
        if (x10 <= 0) {
            y10 = Math.sqrt(Math.exp(x10 - b10) - 1);
        } else {
            y10 = 1.0 / (x10 * x10 + a10);
        }
        System.out.println("Результат: y = " + y10);

        // 13
        System.out.println("\nЗАДАЧА 13");
        System.out.print("Введите x: ");
        double x13 = scanner.nextDouble();
        System.out.print("Введите a: ");
        double a13 = scanner.nextDouble();
        System.out.print("Введите b: ");
        double b13 = scanner.nextDouble();

        double y13;
        if (x13 >= 2) {
            y13 = Math.log(a13 + x13 * x13);
        } else {
            y13 = Math.exp(Math.sin(x13)) + 2 * b13;
        }
        System.out.println("Результат: y = " + y13);

        // 16
        System.out.println("\nЗАДАЧА 16 ");
        System.out.print("Введите x: ");
        double x16 = scanner.nextDouble();
        System.out.print("Введите a: ");
        double a16 = scanner.nextDouble();
        System.out.print("Введите b: ");
        double b16 = scanner.nextDouble();

        double y16;
        if (x16 < 2) {
            y16 = Math.cos(x16 + a16 * a16);
        } else {
            y16 = Math.log(x16 * x16 + 2 * x16 + b16);
        }
        System.out.println("Результат: y = " + y16);

        scanner.close();
        System.out.println("КОНЕЦ!!!!!!!!");
    }
}