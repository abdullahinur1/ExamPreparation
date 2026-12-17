package Array_Queue;

import java.util.Scanner;

public class Main {

    static int jobCounter = 101;

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        CircularArrayQueue<PrintJob> queue =
                new CircularArrayQueue<>();

        String choice;

        do {
            System.out.println("\n===== PRINT JOB SYSTEM =====");

            System.out.print("Enter Student Name: ");
            String studentName = input.nextLine().trim();

            while (studentName.isEmpty()) {
                System.out.print("Name cannot be empty. Enter again: ");
                studentName = input.nextLine().trim();
            }

            System.out.print("Enter Document Name: ");
            String documentName = input.nextLine().trim();

            while (documentName.isEmpty()) {
                System.out.print("Document name cannot be empty. Enter again: ");
                documentName = input.nextLine().trim();
            }

            int pages;

            while (true) {
                System.out.print("Enter Number of Pages: ");
                String pageInput = input.nextLine();

                try {
                    pages = Integer.parseInt(pageInput);

                    if (pages > 0) {
                        break;
                    }

                    System.out.println("Pages must be greater than zero!");

                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid whole number!");
                }
            }

            // Automatically generate Job ID
            String jobId = "J" + jobCounter++;

            // Create PrintJob object
            PrintJob job = new PrintJob(
                    jobId,
                    studentName,
                    documentName,
                    pages
            );

            // Add job to Circular Queue
            queue.enqueue(job);

            System.out.println("\nJob successfully submitted!");
            System.out.println("Job ID: " + jobId);

            System.out.print("\nDo you want to add another job? (yes/no): ");
            choice = input.nextLine().trim();

        } while (choice.equalsIgnoreCase("yes"));

        System.out.println("\n===== ALL PRINT JOBS =====");
        queue.displayAll();

        System.out.println("\nTotal Jobs: " + queue.size());

        input.close();
    }
}


