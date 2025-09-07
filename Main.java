import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите первое число: ");
        int x = sc.nextInt();
        System.out.print("Введите второе число: ");
        int y = sc.nextInt();
        System.out.println("Результат первой операции: " + var1(x, y));
        System.out.println("Результат второй операции: " + var2(x, y));
        System.out.println("Результат третьей операции: " + var3(x, y));
    }
    public static int var1(int x, int y) {
        int result = 0;
        for (int i = 0; i < y; i++) {
            result += x;
        }
        return result;
    }
    public static int var2(int x, int y) {
        int result = 0;
        while (y > 0) {
            if ((y & 1) == 1) {
                result += x;
            }
            x <<= 1;
            y >>= 1;
        }
        return result;
    }
    public static int var3(int x, int y) {
        int result = 0;
        while (y > 0) {
            if ((y & 1) == 1) {
                result += x;
            }
            x <<= 1;
            y >>= 1;
        }
        return result;
    }
}