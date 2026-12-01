import java.time.LocalDateTime;
import java.util.Map;
import java.util.TreeMap;

public class MissedCalls {

    private TreeMap<LocalDateTime, String> calls = new TreeMap<>();

    public void addCall(String phone) {
        LocalDateTime time = LocalDateTime.now();
        while (calls.containsKey(time)) {
            time = time.plusNanos(1);
        }
        calls.put(time, phone);
    }

    public void addCall(LocalDateTime time, String phone) {
        while (calls.containsKey(time)) {
            time = time.plusNanos(1);
        }
        calls.put(time, phone);
    }

    public void printCalls(PhoneBook phoneBook) {
        if (calls.isEmpty()) {
            System.out.println("Пропущенных вызовов нет");
            return;
        }

        System.out.println("Пропущенные вызовы:");
        for (Map.Entry<LocalDateTime, String> entry : calls.entrySet()) {
            String phone = entry.getValue();
            Contact contact = phoneBook.findByPhone(phone);
            if (contact != null) {
                System.out.println(entry.getKey() + " - " + contact.getName());
            } else {
                System.out.println(entry.getKey() + " - " + phone);
            }
        }
    }
}
