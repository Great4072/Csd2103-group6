import java.util.Scanner;

public class PairStudents {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("จำนวนนักศึกษา: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] students = new String[n];

        for (int i = 0; i < n; i++) {
            System.out.print("ชื่อนักศึกษาคนที่ " + (i + 1) + ": ");
            students[i] = sc.nextLine();
        }

        System.out.println("\nคู่ที่เกิดขึ้น");

        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                System.out.println(students[i] + " - " + students[j]);
            }
        }

        sc.close();
    }
}
