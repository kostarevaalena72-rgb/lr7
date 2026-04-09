package timus;

import java.util.Scanner;

public class task1493 {


    private static boolean isLucky(String ticket) {
        int firstSum = 0;
        int secondSum = 0;

        // Сумма первых трёх цифр
        for (int i = 0; i < 3; i++) {
            firstSum += Character.getNumericValue(ticket.charAt(i));
        }

        // Сумма последних трёх цифр
        for (int i = 3; i < 6; i++) {
            secondSum += Character.getNumericValue(ticket.charAt(i));
        }

        return firstSum == secondSum;
    }

    private static String formatTicket(int number) {
        return String.format("%06d", number);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String ticket = scanner.nextLine().trim();

        // Преобразуем номер билета в число для арифметических операций
        int ticketNumber = Integer.parseInt(ticket);

        // Получаем номера предыдущего и следующего билетов
        // с сохранением формата (6 цифр с ведущими нулями)
        String prevTicket = formatTicket(ticketNumber - 1);
        String nextTicket = formatTicket(ticketNumber + 1);

        // Проверяем, является ли предыдущий или следующий билет счастливым
        if (isLucky(prevTicket) || isLucky(nextTicket)) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }

        scanner.close();
    }
}

