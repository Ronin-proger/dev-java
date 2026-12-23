import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class PhoneBook {

    private HashMap<String, List<Contact>> groups = new HashMap<>();
    private HashMap<String, Contact> contactByPhone = new HashMap<>();

    public void addGroup(String groupName) {
        if (!groups.containsKey(groupName)) {
            groups.put(groupName, new ArrayList<>());
        }
    }

    public void addContact(String groupName, Contact contact) {
        if (contact == null || contact.getPhone().isEmpty()) {
            return;
        }
        addGroup(groupName);
        List<Contact> contacts = groups.get(groupName);
        if (contacts.contains(contact)) {
            return;
        }
        contacts.add(contact);
        contactByPhone.put(contact.getPhone(), contact);
    }

    public List<Contact> findByGroup(String groupName) {
        List<Contact> contacts = groups.get(groupName);
        if (contacts == null) {
            return new ArrayList<>();
        }
        return contacts;
    }

    public Contact findByPhone(String phone) {
        return contactByPhone.get(phone);
    }

    public void printGroups() {
        if (groups.isEmpty()) {
            System.out.println("Телефонная книга пуста");
            return;
        }
        for (String groupName : groups.keySet()) {
            System.out.println(groupName + ": " + groups.get(groupName));
        }
    }
}
