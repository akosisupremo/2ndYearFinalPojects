package models;

/**
 * Abstract base class for people - demonstrates Abstraction & Inheritance.
 */
public abstract class Person {
    protected int id;
    protected String name;
    protected String contact;

    public Person(int id, String name, String contact) {
        this.id = id;
        this.name = name;
        this.contact = contact;
    }

    // Encapsulation: protected fields with getters/setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    // Abstract method: subclasses must implement
    public abstract String getRoleInfo();

    // Polymorphism: can be overridden
    public void displayInfo() {
        System.out.println(id + " | " + name + " | " + contact);
    }
}
