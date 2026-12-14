public final class Movie {
    private final String code;
    private final String title;
    private final String genre;
    private final int durationMin;
    private final int ageLimit;

    public Movie(String code, String title, String genre, int durationMin, int ageLimit) {
        this.code = requireText(code, "Код фильма");
        this.title = requireText(title, "Название фильма");
        this.genre = requireText(genre, "Жанр");
        if (durationMin <= 0) {
            throw new IllegalArgumentException("Длительность должна быть больше нуля");
        }
        if (ageLimit < 0 || ageLimit > 18) {
            throw new IllegalArgumentException("Возрастное ограничение должно быть от 0 до 18");
        }
        this.durationMin = durationMin;
        this.ageLimit = ageLimit;
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + ": требуется непустая строка");
        }
        return value;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public int getDurationMin() {
        return durationMin;
    }

    public int getAgeLimit() {
        return ageLimit;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof Movie && code.equals(((Movie) other).code);
    }

    @Override
    public int hashCode() {
        return code.hashCode();
    }

    @Override
    public String toString() {
        return code + " — " + title + " (" + genre + ", " + durationMin + " мин., " + ageLimit + "+)";
    }
}
