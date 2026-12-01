import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {
        Contact vasya = new Contact("Вася", "+79001112233");
        Contact petya = new Contact("Петя", "+79002223344");
        Contact masha = new Contact("Маша", "+79003334455");

        PhoneBook phoneBook = new PhoneBook();
        phoneBook.addContact("Работа", vasya);
        phoneBook.addContact("Работа", petya);
        phoneBook.addContact("Работа", vasya);
        phoneBook.addContact("Друзья", petya);
        phoneBook.addContact("Друзья", masha);
        phoneBook.addContact("Семья", masha);

        System.out.println("Группы:");
        phoneBook.printGroups();

        System.out.println("Поиск по группе Работа:");
        System.out.println(phoneBook.findByGroup("Работа"));

        System.out.println("Поиск по номеру +79001112233:");
        System.out.println(phoneBook.findByPhone("+79001112233"));

        MissedCalls missedCalls = new MissedCalls();
        missedCalls.addCall(LocalDateTime.of(2026, 12, 1, 10, 15, 0), "+79001112233");
        missedCalls.addCall(LocalDateTime.of(2026, 12, 1, 10, 18, 0), "+79002223344");
        missedCalls.addCall(LocalDateTime.of(2026, 12, 1, 11, 0, 0), "+79009998877");
        missedCalls.addCall(LocalDateTime.of(2026, 12, 1, 11, 5, 0), "+79003334455");

        missedCalls.printCalls(phoneBook);
    }
}
