
import java.util.Scanner;

class Student {
    String name;
    int mathScore;
    int physicsScore;
    int chemistryScore;

    Student(String name, int math, int physics, int chemistry) {
        this.name = name;
        this.mathScore = math;
        this.physicsScore = physics;
        this.chemistryScore = chemistry;
    }

    double average() {
        return (mathScore + physicsScore + chemistryScore) / 3.0;
    }

    boolean hasPassed() {
        return mathScore >= 50 &&
                physicsScore >= 50 &&
                chemistryScore >= 50;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            String name = sc.next();
            int math = sc.nextInt();
            int physics = sc.nextInt();
            int chemistry = sc.nextInt();

            students[i] = new Student(name, math, physics, chemistry);
        }

        for (Student s : students) {
            if (s.hasPassed()) {
                System.out.println(s.name + " " + s.average());
            }
        }
    }
}
