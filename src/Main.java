import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Nhap mot so nguyen: ");
        int number = Integer.parseInt(input.nextLine());

        if (number < 0) {
            number = -number;
        }

        int sum = 0;
        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }
        System.out.printf("Tong cac chu so la: %d", sum);
    }
}
