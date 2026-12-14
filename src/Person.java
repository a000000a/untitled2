import java.util.Random;

public class Person {
    int x, y;
    String image = "\uD83E\uDDD9"; // Эмодзи мага/персонажа
    int live = 3;

    Person(int sizeBoard) {
        Random random = new Random();
        x = 1 + random.nextInt(sizeBoard);
        y = sizeBoard;
    }

    void move(int newX, int newY) {
        x = newX;
        y = newY;
    }
}
