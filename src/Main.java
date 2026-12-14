import java.util.Random;
import java.util.Scanner;

public class Main {
    static final String CASTLE = "\uD83C\uDFF0";
    static final String PERSON = "\uD83E\uDDD9";
    static final String MONSTER = "\uD83E\uDDDF";
    static final String EMPTY = "  ";

    static final int SIZE = 5;
    static final String WALL = "+ —— + —— + —— + —— + —— +";
    static final String LEFT = "| ";
    static final String RIGHT = "|";

    static Random random = new Random();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Привет! Ты готов начать играть в игру? (Напиши: ДА или НЕТ)");
        String answer = scanner.nextLine();
        System.out.println("Ваш ответ:\t" + answer);

        if (!answer.equalsIgnoreCase("ДА")) {
            System.out.println("До встречи!");
            return;
        }

        System.out.println("Выбери сложность игры (от 1 до 5):");
        int difficultGame = scanner.nextInt();
        System.out.println("Выбранная сложность:\t" + difficultGame);

        String[][] board = new String[SIZE][SIZE];
        for (int y = 0; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {
                board[y][x] = EMPTY;
            }
        }

        int personX = 1;
        int personY = SIZE;
        int personLive = 3;

        int castleX = 1 + random.nextInt(SIZE);
        int castleY = 1;
        board[castleY - 1][castleX - 1] = CASTLE;

        // генерируем монстров
        int countMonster = SIZE * SIZE - 2; // -1 персонаж, -1 замок (примерно)
        for (int i = 0; i < countMonster; i++) {
            int mx = random.nextInt(SIZE);
            int my = random.nextInt(SIZE);
            if (board[my][mx].equals(EMPTY)
                    && !(mx == personX - 1 && my == personY - 1)
                    && !(mx == castleX - 1 && my == castleY - 1)) {
                board[my][mx] = MONSTER;
            }
        }

        board[personY - 1][personX - 1] = PERSON;

        while (true) {
            outputBoard(board, personLive);

            System.out.println("Введите куда будет ходить персонаж (ход возможен только по вертикали и горизонтали на одну клетку)");
            System.out.println("Координаты персонажа - (x: " + personX + ", y: " + personY + ")");

            int x = scanner.nextInt();
            int y = scanner.nextInt();

            if (x < 1 || x > SIZE || y < 1 || y > SIZE) {
                System.out.println("Выход за пределы поля!");
                continue;
            }

            int dx = Math.abs(x - personX);
            int dy = Math.abs(y - personY);

            if (!((dx == 1 && dy == 0) || (dx == 0 && dy == 1))) {
                System.out.println("Некорректный ход. Можно двигаться только на 1 клетку по вертикали или горизонтали.");
                continue;
            }

            // убираем персонажа со старой позиции
            board[personY - 1][personX - 1] = EMPTY;

            personX = x;
            personY = y;

            // проверка клетки
            if (board[personY - 1][personX - 1].equals(MONSTER)) {
                boolean won = fightMonster(scanner);
                if (won) {
                    board[personY - 1][personX - 1] = EMPTY;
                } else {
                    personLive--;
                    if (personLive <= 0) {
                        System.out.println("Ты проиграл! Игра окончена.");
                        return;
                    }
                    // отступаем на старую позицию
                    // (упрощённо оставим персонажа на месте боя, убрав монстра — или вернём назад)
                    board[personY - 1][personX - 1] = EMPTY;
                }
            } else if (board[personY - 1][personX - 1].equals(CASTLE)) {
                board[personY - 1][personX - 1] = PERSON;
                outputBoard(board, personLive);
                System.out.println("Поздравляем! Ты добрался до замка и победил!");
                return;
            }

            board[personY - 1][personX - 1] = PERSON;
        }
    }

    static boolean fightMonster(Scanner scanner) {
        int a = random.nextInt(400);
        int b = random.nextInt(400);
        int trueAnswer = a + b;
        System.out.println("Реши пример: " + a + " + " + b + " = ?");
        int ans = scanner.nextInt();
        if (trueAnswer == ans) {
            System.out.println("Верно! Ты победил монстра");
            return true;
        } else {
            System.out.println("Ты проиграл эту битву!");
            return false;
        }
    }

    static void outputBoard(String[][] board, int live) {
        for (String[] row : board) {
            System.out.println(WALL);
            for (String cell : row) {
                System.out.print(LEFT + cell + " ");
            }
            System.out.println(RIGHT);
        }
        System.out.println(WALL);
        System.out.println("Количество жизней:\t" + live + "\n");
    }
}