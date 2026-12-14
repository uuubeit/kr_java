import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Cinema {
    private final Map<String, Movie> movies = new LinkedHashMap<>();

    public void add(Movie movie) {
        String code = movie.getCode();
        if (movies.putIfAbsent(code, movie) != null) {
            throw new IllegalArgumentException("Фильм с кодом " + code + " уже есть");
        }
    }

    public Optional<Movie> findByCode(String code) {
        return Optional.ofNullable(movies.get(code));
    }

    public boolean remove(String code) {
        return movies.remove(code) != null;
    }

    public List<Movie> getAll() {
        return new ArrayList<>(movies.values());
    }

    public List<String> titlesShorterThan(String genre, int maxMinutes) {
        return movies.values().stream()
                .filter(movie -> movie.getGenre().equals(genre) && movie.getDurationMin() < maxMinutes)
                .sorted(Comparator.comparingInt(Movie::getDurationMin))
                .map(Movie::getTitle)
                .toList();
    }

    public Map<Integer, List<Movie>> groupByAgeLimit() {
        return movies.values().stream()
                .collect(Collectors.groupingBy(Movie::getAgeLimit));
    }
}
