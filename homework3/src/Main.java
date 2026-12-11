import java.util.Scanner;

class Main {

    public static int getDaysInYear(int year) {
        if (year % 400 == 0) {
            return 366;
        } else if (year % 100 == 0) {
            return 365;
        } else if (year % 4 == 0) {
            return 366;
        } else {
            return 365;
        }
    }

    public static void main (String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        int sum = 0;

        while (true) {
            System.out.println ("Введите год в формате yyyy: ");
            int year = scanner.nextInt();
            System.out.println ("Введите кол-во дней: ");
            int days = scanner.nextInt();

            int correctDays = getDaysInYear(year);

            if (days == correctDays) {
                sum++;
            } else {
                System.out.println ("Неправильно! В этом году " + correctDays + " дней");
                break;
            }
        }

        System.out.println ("Набрано очков: " + sum);

        scanner.close();

    }
}
