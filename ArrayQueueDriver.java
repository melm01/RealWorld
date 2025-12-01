// ArrayQueueDriver.java
// Completed version implementing Q1–Q9 queue scenarios.
// DO NOT change the class name or the signature of main().

public class ArrayQueueDriver {

    public static void main(String[] args) {
        // Uncomment ONE of the following lines at a time to run that scenario.

        runQ1_PrintQueue();
        //runQ2_CallCenterQueue();
        //runQ3_ThemeParkRideLine();
        //runQ4_CustomerServiceTickets();
        //runQ5_TaskSchedulingQueue();
        //runQ6_CheckoutLineStore();
        //runQ7_MessageQueueChatApp();
        //runQ8_PrintSpoolingBurst();
        //runQ9_RoundRobinService();
    }

    // Helper to print a queue from front to rear.
    private static <E> void printQueue(String label, ArrayQueue<E> queue) {
        System.out.print(label + " ");
        System.out.print("[front -> ");
        boolean first = true;
        for (E item : queue) {
            if (!first) {
                System.out.print(" | ");
            }
            System.out.print(item);
            first = false;
        }
        System.out.println(" <- rear]");
    }

    // Q1 – Print Queue
    private static void runQ1_PrintQueue() {
        System.out.println("=== Q1 – Print Queue ===");

        ArrayQueue<String> printJobs = new ArrayQueue<>();

        printJobs.offer("Essay.docx");
        printJobs.offer("Slides.pptx");
        printJobs.offer("Schedule.pdf");
        printJobs.offer("Photo.png");

        printQueue("Jobs waiting:", printJobs);

        System.out.println("\nPrinting jobs in order:");
        while (!printJobs.isEmpty()) {
            String job = printJobs.poll();
            System.out.println("Printing: " + job);
        }
    }

    // Q2 – Call Center Queue
    private static void runQ2_CallCenterQueue() {
        System.out.println("=== Q2 – Call Center Queue ===");

        ArrayQueue<String> calls = new ArrayQueue<>();

        calls.offer("Alice");
        calls.offer("Bob");
        calls.offer("Carol");
        calls.offer("Dave");

        printQueue("Callers waiting:", calls);

        while (!calls.isEmpty()) {
            String caller = calls.poll();
            System.out.println("Answering call from: " + caller);
        }
    }

    // Q3 – Theme Park Ride Line
    private static void runQ3_ThemeParkRideLine() {
        System.out.println("=== Q3 – Theme Park Ride Line ===");

        ArrayQueue<String> riders = new ArrayQueue<>();

        riders.offer("Kid 1");
        riders.offer("Kid 2");
        riders.offer("Kid 3");
        riders.offer("Kid 4");

        printQueue("Line for the ride:", riders);

        while (!riders.isEmpty()) {
            String rider = riders.poll();
            System.out.println("Boarding: " + rider);
        }
    }

    // Q4 – Customer Service Tickets
    private static void runQ4_CustomerServiceTickets() {
        System.out.println("=== Q4 – Customer Service Tickets ===");

        ArrayQueue<Integer> tickets = new ArrayQueue<>();

        tickets.offer(1001);
        tickets.offer(1002);
        tickets.offer(1003);
        tickets.offer(1004);

        printQueue("Tickets waiting:", tickets);

        while (!tickets.isEmpty()) {
            int ticketId = tickets.poll();
            System.out.println("Handling ticket: " + ticketId);
        }
    }

    // Q5 – Task Scheduling Queue
    private static void runQ5_TaskSchedulingQueue() {
        System.out.println("=== Q5 – Task Scheduling Queue ===");

        ArrayQueue<String> tasks = new ArrayQueue<>();

        tasks.offer("Update OS");
        tasks.offer("Run virus scan");
        tasks.offer("Backup files");
        tasks.offer("Install new software");

        printQueue("Tasks waiting:", tasks);

        while (!tasks.isEmpty()) {
            String task = tasks.poll();
            System.out.println("Running task: " + task);
        }
    }

    // Q6 – Checkout Line at a Store
    private static void runQ6_CheckoutLineStore() {
        System.out.println("=== Q6 – Checkout Line at a Store ===");

        ArrayQueue<String> customers = new ArrayQueue<>();

        customers.offer("Customer A");
        customers.offer("Customer B");
        customers.offer("Customer C");

        printQueue("Customers in line:", customers);

        while (!customers.isEmpty()) {
            String name = customers.poll();
            System.out.println("Checking out: " + name);
        }
    }

    // Q7 – Message Queue in a Chat App
    private static void runQ7_MessageQueueChatApp() {
        System.out.println("=== Q7 – Message Queue in a Chat App ===");

        ArrayQueue<String> messages = new ArrayQueue<>();

        messages.offer("Hi!");
        messages.offer("Are you free to study?");
        messages.offer("Don't forget the homework.");
        messages.offer("See you tomorrow!");

        printQueue("Messages waiting to send:", messages);

        while (!messages.isEmpty()) {
            String msg = messages.poll();
            System.out.println("Delivering message: " + msg);
        }
    }

    // Q8 – Print Spooling with Burst of Jobs
    private static void runQ8_PrintSpoolingBurst() {
        System.out.println("=== Q8 – Print Spooling with Burst of Jobs ===");

        ArrayQueue<String> jobs = new ArrayQueue<>();

        System.out.println("Burst of jobs arrives...");
        jobs.offer("Job A");
        jobs.offer("Job B");
        jobs.offer("Job C");
        jobs.offer("Job D");
        jobs.offer("Job E");

        printQueue("Jobs in spooler:", jobs);

        System.out.println("\nPrinting a few jobs now:");
        for (int i = 0; i < 3 && !jobs.isEmpty(); i++) {
            System.out.println("Printing: " + jobs.poll());
        }

        printQueue("Jobs still waiting:", jobs);
    }

    // Q9 – Round-Robin Service (Single Queue Version)
    private static void runQ9_RoundRobinService() {
        System.out.println("=== Q9 – Round-Robin Service (Single Queue) ===");

        ArrayQueue<String> people = new ArrayQueue<>();

        people.offer("Alice");
        people.offer("Bob");
        people.offer("Carol");

        int rounds = 5;
        int currentRound = 1;

        while (currentRound <= rounds && !people.isEmpty()) {
            String person = people.poll();
            System.out.println("Round " + currentRound + ": Serving " + person);

            // After being served, they go to the back of the line
            people.offer(person);
            currentRound++;
        }

        printQueue("Final order in queue:", people);
    }
}
