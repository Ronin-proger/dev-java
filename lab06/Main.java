import java.util.Scanner;

public class Main {

    private static final int MIN_AGE = 18;

    public static void main(String[] args)
            throws UserNotFoundException, AccessDeniedException {
//        Scanner scanner = new Scanner(System.in);
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Введите логин:");
            String login = scanner.nextLine().trim();
            System.out.println("Введите пароль:");
            String password = scanner.nextLine().trim();

            User user = getUserByLoginAndPassword(login, password);
            validateUser(user);
            System.out.println("Доступ предоставлен");
        }
//        scanner.close();
    }

    public static User[] getUsers() {
        User user1 = new User("vasya", "qwerty", 16, "vasya@mail.ru");
        User user2 = new User("petya", "12345", 20, "petya@mail.ru");
        User user3 = new User("masha", "password", 25, "masha@mail.ru");
        return new User[]{user1, user2, user3};
    }

    public static User getUserByLoginAndPassword(String login, String password)
            throws UserNotFoundException {
        User[] users = getUsers();
        for (int i = 0; i < users.length; i++) {
            if (users[i].getLogin().equals(login)
                    && users[i].getPassword().equals(password)) {
                return users[i];
            }
        }
        throw new UserNotFoundException("Пользователь не найден");
    }

    public static void validateUser(User user) throws AccessDeniedException {
        if (user.getAge() < MIN_AGE) {
            throw new AccessDeniedException("Возраст меньше 18 лет");
        }
    }
}
