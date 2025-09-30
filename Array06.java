//create Student class with id and name as fields,then create a array for student class and 5 student informations.Display array elements.

public class Array06 {

    public static void main(String[] args) {
        Student[] students = new Student[5];
        students[0] = new Student(1, "Santhosh");
        students[1] = new Student(10, "Anadha");
        students[2] = new Student(20, "Ramya");
        students[3] = new Student(44, "Ganesh");
        students[4] = new Student(45, "Reshma");

        // Displaying using for each loop
        System.out.println("Through for each:");
        for (Student e : students) {
            System.out.println("Id: " + e.id + "  Name: " + e.name);
        }

        // Displaying using for loop
        System.out.println("Through for :");
        for (int i = 0; i < students.length; i++) {
            Student s = students[i];
            System.out.println("Id: " + s.id + "  Name: " + s.name);
            // we can replace above two lines with following
            // System.out.println("Id: " + students[i].id + "  Name: " + students[i].name);
        }
    }
}

class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}
