public class classmethod {
    // Instance variables
    private String name;
    private int age;
    private double gpa;

    // Constructor with parameters
    public classmethod(String name, int age, double gpa) {
        this.name = name;
        this.age = age;
        this.gpa = gpa;
    }

    // Constructor with no parameters (default constructor)
    public classmethod() {
        this.name = "mark";
        this.age = 19;
        this.gpa = 4.0;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getGpa() {
        return gpa;
    }

    // Display method
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("GPA: " + gpa);
    }

    // Main method to test the constructors
    public static void main(String[] args) {
        // Creating object using parameterized constructor
        classmethod student1 = new classmethod("John Doe", 20, 3.85);
        System.out.println("Student 1 Information:");
        student1.displayInfo();

        System.out.println();

        // Creating object using default constructor
        classmethod student2 = new classmethod();
        System.out.println("Student 2 Information:");
        student2.displayInfo();
    }
}
