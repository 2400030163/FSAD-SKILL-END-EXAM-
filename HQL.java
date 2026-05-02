class Student {
    int id;
    int marks;

    Student(int id, int marks) {
        this.id = id;
        this.marks = marks;
    }
}

public class HQL {
    public static void main(String[] args) {
        Student s1 = new Student(1, 90);

        // Simulate save + transaction commit
        System.out.println("Saving student...");
        System.out.println("id=" + s1.id + ", marks=" + s1.marks);
        System.out.println("Transaction committed.");
    }
}
