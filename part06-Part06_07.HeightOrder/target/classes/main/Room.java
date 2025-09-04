public class Room {

    private ArrayList<Person> listofPersons;

    public Room() {
        this.listofPersons = new ArrayList<>();
    }

    public void add(Person person) {
        this.listofPersons.add(person);
    }

    public boolean isEmpty() {
        if (this.listofPersons.isEmpty()) {
            return true;
        }
        return false;
    }

    public ArrayList<Person> getPersons() {

    }
}
