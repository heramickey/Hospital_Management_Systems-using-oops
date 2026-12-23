
abstract class Person {

    protected String name;
    protected String contact;

    
    Person(String name, String contact) {
        this.name = name;
        this.contact = contact;
    }

    
    abstract void displayDetails();
}
