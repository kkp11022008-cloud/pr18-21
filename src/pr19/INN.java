package pr19;
import java.util.Scanner;

public class INN {
    public static void validateInn(String inn)
            throws InvalidINNException {
        if (inn == null || !inn.matches("[0-9]{12}")) {
            throw new InvalidINNException("ИНН должен содержать ровно 12 цифр");
        }
        int[] digits = new int[12];
        for (int i = 0; i < 12; i++) {
            digits[i] = inn.charAt(i) - '0';
        }
        int[] weights1 = {7, 2, 4, 10, 3, 5, 9, 4, 6, 8};
        int sum1 = 0;
        for (int i = 0; i < 10; i++) {
            sum1 += digits[i] * weights1[i];
        }
        int control1 = (sum1 % 11) % 10;
        if (control1 != digits[10]) {
            throw new InvalidINNException("Первая контрольная цифра ИНН неверна");
        }
        int[] weights2 = {3, 7, 2, 4, 10, 3, 5, 9, 4, 6, 8};
        int sum2 = 0;
        for (int i = 0; i < 11; i++) {
            sum2 += digits[i] * weights2[i];
        }
        int control2 = (sum2 % 11) % 10;
        if (control2 != digits[11]) {
            throw new InvalidINNException(
                    "Вторая контрольная цифра ИНН неверна"
            );
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите ФИО: ");
        String Name = scanner.nextLine().trim();
        if (Name.isEmpty()) {
            System.out.println("Ошибка: ФИО не может быть пустым");
            return;
        }
        System.out.print("Введите ИНН: ");
        String inn = scanner.nextLine().trim();
        try {
            validateInn(inn);
            System.out.println("Проверка ИНН пройдена");
        } catch (InvalidINNException e) {
            System.out.println("Ошибка проверки ИНН: " + e.getMessage());
        }
    }
}