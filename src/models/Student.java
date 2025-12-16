package models;

public class Student extends Person {
    private String yearAndSection;
    private String department;

    public Student(int id, String name, String yearAndSection, String contact, String department) {
        super(id, name, contact);
        this.yearAndSection = yearAndSection;
        this.department = department;
    }

    public String getYearAndSection() { return yearAndSection; }
    public void setYearAndSection(String yearAndSection) { this.yearAndSection = yearAndSection; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    @Override
    public String getRoleInfo() {
        return "Student in " + department;
    }

    @Override
    public void displayInfo() {
        System.out.printf("%d | %s | %s | %s | %s%n", id, name, yearAndSection, contact, department);
    }
}

