import java.util.Scanner;

public class DiscreteMathToolkit {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int choice = 0;

        while (choice != 5) {

            System.out.println("\n===== DISCRETE MATH TOOLKIT =====");
            System.out.println("1. Truth Table");
            System.out.println("2. GCD and LCM");
            System.out.println("3. Fibonacci Sequence");
            System.out.println("4. Graph Degree");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();

            // TRUTH TABLE
            if (choice == 1) {

                System.out.println("\nA\tB\tA AND B\tA OR B\tNOT A");

                boolean[] values = {true, false};

                for (int i = 0; i < values.length; i++) {
                    for (int j = 0; j < values.length; j++) {

                        boolean A = values[i];
                        boolean B = values[j];

                        System.out.println(A + "\t" + B + "\t" +
                                (A && B) + "\t" +
                                (A || B) + "\t" +
                                (!A));
                    }
                }

            }

            // GCD AND LCM
            else if (choice == 2) {

                System.out.print("Enter first number: ");
                int a = input.nextInt();

                System.out.print("Enter second number: ");
                int b = input.nextInt();

                int tempA = a;
                int tempB = b;

                // finding GCD
                while (tempB != 0) {
                    int temp = tempB;
                    tempB = tempA % tempB;
                    tempA = temp;
                }

                int gcd = tempA;
                int lcm = (a * b) / gcd;

                System.out.println("GCD = " + gcd);
                System.out.println("LCM = " + lcm);
            }

            // FIBONACCI
            else if (choice == 3) {

                System.out.print("How many terms: ");
                int n = input.nextInt();

                int a = 0;
                int b = 1;

                System.out.print("Fibonacci: ");

                for (int i = 0; i < n; i++) {
                    System.out.print(a + " ");

                    int next = a + b;
                    a = b;
                    b = next;
                }

                System.out.println();
            }

            // GRAPH DEGREE
            else if (choice == 4) {

                System.out.print("Enter number of vertices: ");
                int v = input.nextInt();

                int[][] matrix = new int[v][v];

                System.out.println("Enter adjacency matrix:");

                for (int i = 0; i < v; i++) {
                    for (int j = 0; j < v; j++) {
                        matrix[i][j] = input.nextInt();
                    }
                }

                for (int i = 0; i < v; i++) {
                    int degree = 0;

                    for (int j = 0; j < v; j++) {
                        degree += matrix[i][j];
                    }

                    System.out.println("Degree of vertex " + i + " = " + degree);
                }
            }

            else if (choice == 5) {
                System.out.println("Program ended.");
            }

            else {
                System.out.println("Invalid choice, try again.");
            }
        }

        input.close();
    }
}

