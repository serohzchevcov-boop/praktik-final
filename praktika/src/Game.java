import java.util.Random;
import java.util.Scanner;

public class Game {

    // ANSI-кольори
    static final String RESET = "\u001B[0m";
    static final String RED = "\u001B[31m";
    static final String GREEN = "\u001B[32m";
    static final String YELLOW = "\u001B[33m";
    static final String BLUE = "\u001B[34m";
    static final String CYAN = "\u001B[36m";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        boolean again = true;

        while (again) {

            System.out.println(CYAN + "==============================");
            System.out.println("Ласкаво просимо до гри");
            System.out.println("КАМІНЬ - НОЖИЦІ - ПАПІР");
            System.out.println("==============================" + RESET);

            System.out.println(YELLOW + "Оберіть рівень складності:");
            System.out.println("1 - Легкий");
            System.out.println("2 - Середній");
            System.out.println("3 - Важкий" + RESET);

            int difficulty;
            do {
                difficulty = sc.nextInt();
            } while (difficulty < 1 || difficulty > 3);

            System.out.print(BLUE + "Введіть кількість раундів: " + RESET);
            int rounds = sc.nextInt();

            int playerScore = 0;
            int pcScore = 0;

            for (int i = 1; i <= rounds; i++) {

                System.out.println(CYAN + "\nРаунд " + i + "/" + rounds + RESET);
                System.out.println("1 - Камінь");
                System.out.println("2 - Ножиці");
                System.out.println("3 - Папір");

                int player;
                do {
                    System.out.print("Ваш вибір: ");
                    player = sc.nextInt();
                } while (player < 1 || player > 3);

                int pc;

                if (difficulty == 1) {
                    pc = rand.nextInt(3) + 1;
                } else if (difficulty == 2) {
                    if (rand.nextBoolean()) {
                        pc = rand.nextInt(3) + 1;
                    } else {
                        pc = winMove(player);
                    }
                } else {
                    if (rand.nextInt(10) < 8) {
                        pc = winMove(player);
                    } else {
                        pc = rand.nextInt(3) + 1;
                    }
                }

                System.out.println("Комп'ютер обрав: " + moveName(pc));

                if (player == pc) {
                    System.out.println(YELLOW + "Нічия!" + RESET);
                } else if (
                        (player == 1 && pc == 2) ||
                                (player == 2 && pc == 3) ||
                                (player == 3 && pc == 1)
                ) {
                    System.out.println(GREEN + "Ви виграли раунд!" + RESET);
                    playerScore++;
                } else {
                    System.out.println(RED + "Комп'ютер виграв раунд!" + RESET);
                    pcScore++;
                }

                System.out.println("Рахунок: " + GREEN + playerScore + RESET +
                        " : " + RED + pcScore + RESET);
            }

            System.out.println(CYAN + "\n===== ПІДСУМОК ГРИ =====" + RESET);
            System.out.println("Ви: " + playerScore);
            System.out.println("Комп'ютер: " + pcScore);

            if (playerScore > pcScore) {
                System.out.println(GREEN + "ВИ ПЕРЕМОГЛИ!" + RESET);
            } else if (playerScore < pcScore) {
                System.out.println(RED + "ПЕРЕМІГ КОМП'ЮТЕР!" + RESET);
            } else {
                System.out.println(YELLOW + "НІЧИЯ!" + RESET);
            }

            System.out.print("\nБажаєте зіграти ще раз? (так / ні): ");
            String answer = sc.next();

            again = answer.equalsIgnoreCase("так");
        }

        System.out.println(CYAN + "Дякуємо за гру!" + RESET);
    }

    static int winMove(int player) {
        if (player == 1) return 3; // камінь -> папір
        if (player == 2) return 1; // ножиці -> камінь
        return 2;                  // папір -> ножиці
    }

    static String moveName(int move) {
        if (move == 1) return "Камінь";
        if (move == 2) return "Ножиці";
        return "Папір";
    }
}
