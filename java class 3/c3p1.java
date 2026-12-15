class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;

        System.out.println("Person constructor executed");
    }
}

class Employee extends Person {
    int empId;
    double salary;

    Employee(String name, int age, int empId, double salary) {
        super(name, age);

        this.empId = empId;
        this.salary = salary;

        System.out.println("Employee constructor executed");
    }
}

class Developer extends Employee {
    String language;
    String projectName;

    Developer(String name, int age, int empId, double salary,
              String language, String projectName) {

        super(name, age, empId, salary);

        this.language = language;
        this.projectName = projectName;

        System.out.println("Developer constructor executed");
    }

    void display() {
        System.out.println("\n--- Developer Details ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Employee ID: " + empId);
        System.out.println("Salary: " + salary);
        System.out.println("Programming Language: " + language);
        System.out.println("Project Name: " + projectName);
    }
}

public class c3p1 {
    public static void main(String[] args) {
        Developer d = new Developer(
            "dhruv", 19, 101, 60000, "Java", "Library System"
        );

        d.display();
    }
}