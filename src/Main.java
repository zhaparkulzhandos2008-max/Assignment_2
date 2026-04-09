import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Choose task (1-4): ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1: Tasks.task1(sc); break;
            case 2: Tasks.task2(sc); break;
            case 3: Tasks.task3(sc); break;
            case 4: Tasks.task4(sc); break;
            default: System.out.println("Invalid choice");
        }
    }
}