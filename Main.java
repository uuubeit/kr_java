import java.util.List;

public class Main {
    public static void main(String[] args) {
        Cinema cinema = new Cinema();
        Movie first = new Movie("M1", "Последний трамвай", "Драма", 95, 12);
        cinema.add(first);
        cinema.add(new Movie("M2", "Тихий берег", "Драма", 78, 12));
        cinema.add(new Movie("M3", "Бумажный змей", "Анимация", 65, 0));
        cinema.add(new Movie("M4", "Дальний свет", "Драма", 100, 16));
        cinema.add(new Movie("M5", "Поздний звонок", "Комедия", 89, 16));

        System.out.println("После добавления: " + cinema.getAll());
        System.out.println("Поиск M2: " + cinema.findByCode("M2"));
        System.out.println("Поиск M9: " + cinema.findByCode("M9"));
        System.out.println("Драмы короче 100 минут: " + cinema.titlesShorterThan("Драма", 100));
        System.out.println("Группы по возрасту: " + cinema.groupByAgeLimit());

        List<Movie> copy = cinema.getAll();
        copy.clear();
        System.out.println("Фильмов после очистки копии: " + cinema.getAll().size());

        try {
            new Movie("M6", "Короткий путь", "Драма", 0, 6);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка конструктора: " + e.getMessage());
        }

        try {
            cinema.add(new Movie(first.getCode(), "Другой фильм", "Комедия", 80, 6));
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка добавления: " + e.getMessage());
        }

        System.out.println("Удаление M3: " + cinema.remove("M3"));
        System.out.println("Повторное удаление M3: " + cinema.remove("M3"));
        System.out.println("Оставшиеся фильмы: " + cinema.getAll());
    }
}
