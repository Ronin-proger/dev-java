public class Main {

    public static void main(String[] args) {
        Event[] movies = getMovies();
        Event[] theatres = getTheatres();

        validateEvents(movies);
        validateEvents(theatres);

        System.out.println("Все события корректны");
    }

    public static Event[] getMovies() {
//        return new Event[]{
//                new Movie("Матрица", 1999, 16),
//                new Movie(null, 2010, 12),
//                new Movie("Начало", 0, 12)
//        };
        return new Event[]{
                new Movie("Матрица", 1999, 16),
                new Movie("Начало", 2010, 12),
                new Movie("Интерстеллар", 2014, 12)
        };
    }

    public static Event[] getTheatres() {
//        return new Event[]{
//                new Theatre("Гамлет", 1603, 12),
//                new Theatre("Чайка", 1896, 0)
//        };
        return new Event[]{
                new Theatre("Гамлет", 1603, 12),
                new Theatre("Чайка", 1896, 16),
                new Theatre("Вишнёвый сад", 1904, 12)
        };
    }

    public static void validateEvents(Event[] events) {
        for (int i = 0; i < events.length; i++) {
            Event event = events[i];
            if (event.getTitle() == null
                    || event.getReleaseYear() == 0
                    || event.getAge() == 0) {
                throw new RuntimeException(event.toString());
            }
        }
    }
}
