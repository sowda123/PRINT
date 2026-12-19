package queue;
import java.util.Scanner;

public class main {
     public static void main(String[] args)

     {

        Scanner input = new Scanner(System.in);
        circular queue = new circular();

        int jobNumber = 101;
        int choice;

        do {
            System.out.println("\n==================================");
            System.out.println(" PRINT JOB QUEUE MANAGEMENT");
            System.out.println("==================================");
            System.out.println("1. Add Print Job");
            System.out.println("2. Print Next Job");
            System.out.println("3. Display All Jobs");
            System.out.println("4. Queue Size");
            System.out.println("5. Check Empty");
            System.out.println("6. Check Full");
            System.out.println("7. Show Queue Information");
            System.out.println("8. Expand Capacity");
            System.out.println("9. Run Test Scenarios");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Student Name: ");
                    String name = input.nextLine().trim();

                    System.out.print("Document Name: ");
                    String document = input.nextLine().trim();

                    System.out.print("Number of Pages: ");
                    int pages = input.nextInt();
                    input.nextLine();

                    if (name.isEmpty() ||
                            document.isEmpty() || pages <= 0) {
                        System.out.println("Invalid input!");
                        break;
                    }

                    String id = "J" + jobNumber++;

                    printjob job = new printjob(
                            id, name, document, pages
                    );

                    queue.enqueue(job);

                case 2:
                    queue.dequeue();
                    break;

                case 3:
                    queue.displayAll();
                    break;

                case 4:
                    System.out.println(
                            "Queue Size: " + queue.size()
                    );
                    break;

                case 5:
                    System.out.println(
                            "Is Empty: " + queue.isEmpty()
                    );
                    break;

                case 6:
                    System.out.println(
                            "Is Full: " + queue.isFull()
                    );
                    break;

                case 7:
                    System.out.println("Size: " + queue.size());
                    System.out.println("Capacity: " +
                            queue.getCapacity());
                    System.out.println("Front: " +
                            queue.getFront());
                    System.out.println("Rear: " +
                            queue.getRear());
                    break;

                case 8:
                    queue.expandCapacity();
                    break;

                case 9:
                    runTests();
                    break;

                case 0:
                    System.out.println("Program closed.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        input.close();
    }

    public static void runTests() {

        circular testQueue =
                new circular();

        System.out.println("\n--- TEST 1 ---");
        System.out.println("Size: " + testQueue.size());
        System.out.println("Empty: " + testQueue.isEmpty());
        testQueue.dequeue();

        System.out.println("\n--- TEST 2 ---");

        for (int i = 101; i <= 104; i++) {
            testQueue.enqueue(new printjob(
                    "J" + i, "Student" + i,
                    "Document" + i, 5
            ));
        }

        System.out.println("Size: " + testQueue.size());
        System.out.println("Full: " + testQueue.isFull());

        System.out.println("\n--- TEST 3 ---");
        testQueue.dequeue();
        testQueue.dequeue();
        System.out.println("Size: " + testQueue.size());

        System.out.println("\n--- TEST 4 ---");

        testQueue.enqueue(new printjob(
                "J105", "Student105", "Doc105", 5
        ));

        testQueue.enqueue(new printjob(
                "J106", "Student106", "Doc106", 5
        ));

        System.out.println("Front: " + testQueue.getFront());
        System.out.println("Rear: " + testQueue.getRear());

        System.out.println("\n--- TEST 5 ---");

        testQueue.enqueue(new printjob(
                "J107", "Student107", "Doc107", 5
        ));

        System.out.println("Capacity: " +
                testQueue.getCapacity());
        System.out.println("Size: " + testQueue.size());

        testQueue.displayAll();

        System.out.println("\n--- TEST 6 ---");

        while (!testQueue.isEmpty()) {
            testQueue.dequeue();
        }

        System.out.println("Size: " + testQueue.size());
        System.out.println("Empty: " + testQueue.isEmpty());

        System.out.println("\n--- TEST 7 ---");

        testQueue.enqueue(new printjob(
                "J108", "Student108", "Doc108", 5
        ));

        int oldSize = testQueue.size();

        testQueue.expandCapacity();

        System.out.println("Capacity: " +
                testQueue.getCapacity());

        System.out.println("Size unchanged: " +
                (oldSize == testQueue.size()));

        testQueue.displayAll();
    }
}