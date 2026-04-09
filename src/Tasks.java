import java.util.*;

public class Tasks {

    //Task1
    public static void task1(Scanner sc) {
        int n = sc.nextInt();
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int d = sc.nextInt();
            ArrayList<Integer> row = new ArrayList<>();
            for (int j = 0; j < d; j++) {
                row.add(sc.nextInt());
            }
            arr.add(row);
        }

        int q = sc.nextInt();

        for (int i = 0; i < q; i++) {
            int x = sc.nextInt();
            int y = sc.nextInt();

            try {
                System.out.println(arr.get(x - 1).get(y - 1));
            } catch (Exception e) {
                System.out.println("ERROR!");
            }
        }
    }

    //Task2
    public static void task2(Scanner sc) {
        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        int q = sc.nextInt();

        for (int i = 0; i < q; i++) {
            String cmd = sc.next();

            if (cmd.equals("Insert")) {
                int x = sc.nextInt();
                int y = sc.nextInt();
                list.add(x, y);
            } else if (cmd.equals("Delete")) {
                int x = sc.nextInt();
                if (x >= 0 && x < list.size()) {
                    list.remove(x);
                }
            }
        }

        for (int num : list) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    //Task3
    public static void task3(Scanner sc) {
        int n = sc.nextInt();
        Deque<Integer> dq = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            int cmd = sc.nextInt();

            if (cmd == 1) {
                dq.addFirst(sc.nextInt());
            } else if (cmd == 2) {
                dq.addLast(sc.nextInt());
            } else if (cmd == 3) {
                System.out.println(dq.removeFirst());
            } else if (cmd == 4) {
                System.out.println(dq.removeLast());
            }
        }
    }

    //Task4
    static void insertBottom(Stack<Integer> stack, int x) {
        if (stack.isEmpty()) {
            stack.push(x);
            return;
        }
        int temp = stack.pop();
        insertBottom(stack, x);
        stack.push(temp);
    }

    static void reverse(Stack<Integer> stack) {
        if (!stack.isEmpty()) {
            int temp = stack.pop();
            reverse(stack);
            insertBottom(stack, temp);
        }
    }

    public static void task4(Scanner sc) {
        Stack<Integer> stack = new Stack<>();

        while (sc.hasNextInt()) {
            stack.push(sc.nextInt());
        }

        reverse(stack);

        for (int num : stack) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}