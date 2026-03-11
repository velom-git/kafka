package utils;

import java.util.List;
import java.util.Random;

public class NameGenerator {
    private static final List<String> SURNAMES = List.of(
        "Алексеев", "Амакин", "Бобров", "Борисов", "Васильев", "Волков", "Воробьёв", "Григорьев", "Егоров",
        "Зайцев", "Захаров", "Иванов", "Козлов", "Кузнецов", "Лебедев", "Макаров",
        "Морозов", "Николаев", "Новиков", "Носков", "Орлов", "Ояков",
        "Павлов", "Петров", "Попов", "Романов", "Семёнов", "Сергеев", "Яковлев", "Якунин"
    );

    private static final Random RANDOM = new Random();

    public static String randomSurname() {
        return SURNAMES.get(RANDOM.nextInt(SURNAMES.size()));
    }
}
