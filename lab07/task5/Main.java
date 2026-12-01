import java.util.Comparator;
import java.util.HashSet;
import java.util.TreeSet;

public class Main {

    public static void main(String[] args) {
        HashSet<Candidate> unique = new HashSet<>();
        unique.add(new Candidate("Иванов Иван", "муж", "25", 5, 4));
        unique.add(new Candidate("Петрова Анна", "жен", "30", 4, 5));
        unique.add(new Candidate("Сидоров Петр", "муж", "22", 5, 5));
        unique.add(new Candidate("Иванов Иван", "муж", "28", 3, 2));
        unique.add(new Candidate("Козлова Мария", "жен", "27", 4, 5));
        unique.add(new Candidate("Сидоров Петр", "муж", "40", 2, 3));
        unique.add(new Candidate("Алексеев Олег", "муж", "35", 3, 4));

        TreeSet<Candidate> sorted = new TreeSet<>(new Comparator<Candidate>() {
            public int compare(Candidate first, Candidate second) {
                if (first.getRelevance() != second.getRelevance()) {
                    return second.getRelevance() - first.getRelevance();
                }
                if (first.getRating() != second.getRating()) {
                    return second.getRating() - first.getRating();
                }
                return first.getName().compareTo(second.getName());
            }
        });
        sorted.addAll(unique);

        System.out.println("Кандидаты по релевантности и рейтингу:");
        for (Candidate candidate : sorted) {
            System.out.println("- " + candidate);
        }
    }
}
