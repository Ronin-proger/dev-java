public class Contact {

    private String name;
    private String phone;

    public Contact(String name, String phone) {
        if (name == null || name.trim().isEmpty()) {
            this.name = "Без имени";
        } else {
            this.name = name.trim();
        }
        if (phone == null || phone.trim().isEmpty()) {
            this.phone = "";
        } else {
            this.phone = phone.trim();
        }
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Contact contact = (Contact) obj;
        return phone.equals(contact.phone);
    }

    public int hashCode() {
        return phone.hashCode();
    }

    public String toString() {
        return name + " (" + phone + ")";
    }
}
