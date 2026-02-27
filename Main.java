import java.util.Scanner;

class Student {
    String name;
    int id;
    double[] grades;  

    
    Student(String name, int id, int n) {
        this.name = name;
        this.id = id;
        grades = new double[n]; 
    }


    void enterGrades(Scanner input) {
        for (int i = 0; i < grades.length; i++) {
            System.out.print("Enter grade " + (i + 1) + ": ");
            grades[i] = input.nextDouble();
        }
    }

    
    double average() {
        double sum = 0;
        for (double g : grades) {
            sum += g;
        }
        return sum / grades.length;
    }

   
    String finalGrade() {
        double avg = average();

        if (avg >= 90)
            return "A";
        else if (avg >= 80)
            return "B";
        else if (avg >= 70)
            return "C";
        else if (avg >= 60)
            return "D";
        else
            return "F";
    }

    
    void print() {
        System.out.println("\nStudent Name: " + name);
        System.out.println("Student ID: " + id);
        System.out.printf("Average: %.2f\n", average());
        System.out.println("Final Grade: " + finalGrade());
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = input.nextLine();

        System.out.print("Enter student id: ");
        int id = input.nextInt();

        System.out.print("Enter number of subjects: ");
        int num = input.nextInt();

        Student s1 = new Student(name, id, num);

        s1.enterGrades(input);

        s1.print();

        input.close();
    }
}
