// CSLinkedListDriver.java
// Completed version implementing LL1–LL10 scenarios from the assignment.
// DO NOT change the class name or the signature of main().

import java.util.Comparator;

public class CSLinkedListDriver {

    public static void main(String[] args) {
        // Uncomment ONE of the following lines at a time to run that scenario.

        //runLL1_Playlist();
        //runLL2_TodoList();
        //runLL3_CourseWaitlist();
        //runLL4_TextEditorLines();
        //runLL5_RecentlyContacted();
        //runLL6_ShoppingListAddAfter();
        //runLL7_BusRouteStops();
        //runLL8_EventScheduleSorted();
        //runLL9_BugTrackerRemoveById();
        //runLL10_PlaylistShuffleCopy();
    }

    // Small helper to print a list on one line.
    private static <E> void printList(String label, CSLinkedList<E> list) {
        System.out.print(label + " ");
        System.out.print("[");
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i));
            if (i < list.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    // LL1 – Music Playlist Manager
    private static void runLL1_Playlist() {
        System.out.println("=== LL1 – Music Playlist Manager ===");

        CSLinkedList<String> playlist = new CSLinkedList<>();

        // Add songs to the end
        playlist.add("Flowers");
        playlist.add("Viva La Vida");
        playlist.add("Perfect");
        playlist.add("Blinding Lights");
        printList("Initial playlist:", playlist);

        // Insert a new song at the top (index 0)
        playlist.add(0, "Cruel Summer");
        printList("After adding song at the top:", playlist);

        // Remove a song from the middle
        int middleIndex = playlist.size() / 2;
        System.out.println("Removing middle song: " + playlist.get(middleIndex));
        playlist.remove(middleIndex);
        printList("Playlist after removal:", playlist);
    }

    // LL2 – To-Do List with Priorities
    private static void runLL2_TodoList() {
        System.out.println("=== LL2 – To-Do List with Priorities ===");

        CSLinkedList<String> todo = new CSLinkedList<>();

        // Regular tasks go to the end
        todo.add("Finish CS homework");
        todo.add("Do laundry");
        todo.add("Call grandma");
        printList("After adding regular tasks:", todo);

        // Urgent tasks go to the front (index 0)
        todo.add(0, "Pay phone bill (due today)");
        todo.add(0, "Submit scholarship application");
        printList("After adding urgent tasks to the front:", todo);

        // Remove a completed task by index
        int completedIndex = 2; // pretend we finished this item
        System.out.println("Completed: " + todo.get(completedIndex));
        todo.remove(completedIndex);
        printList("To-do list after removing a completed task:", todo);
    }

    // LL3 – Course Waitlist (No Duplicates)
    private static void runLL3_CourseWaitlist() {
        System.out.println("=== LL3 – Course Waitlist (No Duplicates) ===");

        CSLinkedList<String> waitlist = new CSLinkedList<>();

        System.out.println("Adding students to the waitlist (duplicates should be ignored)...");
        System.out.println("Add Alice: " + waitlist.addIfAbsent("Alice"));
        System.out.println("Add Bob:   " + waitlist.addIfAbsent("Bob"));
        System.out.println("Add Carol: " + waitlist.addIfAbsent("Carol"));
        System.out.println("Add Alice again: " + waitlist.addIfAbsent("Alice"));
        System.out.println("Add Bob again:   " + waitlist.addIfAbsent("Bob"));

        printList("Final waitlist:", waitlist);
    }

    // LL4 – Text Editor Line Manager
    private static void runLL4_TextEditorLines() {
        System.out.println("=== LL4 – Text Editor Line Manager ===");

        CSLinkedList<String> lines = new CSLinkedList<>();
        lines.add("int x = 0;");
        lines.add("x = x + 1;");
        lines.add("System.out.println(x);");
        lines.add("// end of program");

        System.out.println("Original lines:");
        printLinesWithNumbers(lines);

        // Insert a new line in the middle (like pressing Enter)
        int insertIndex = 2;
        System.out.println("\nInserting a new line at index " + insertIndex + "...");
        lines.add(insertIndex, "x = x * 2;  // new line");
        printLinesWithNumbers(lines);

        // Delete a line
        int deleteIndex = 1;
        System.out.println("\nDeleting the line at index " + deleteIndex + "...");
        lines.remove(deleteIndex);
        printLinesWithNumbers(lines);
    }

    private static void printLinesWithNumbers(CSLinkedList<String> lines) {
        for (int i = 0; i < lines.size(); i++) {
            System.out.println((i) + ": " + lines.get(i));
        }
    }

    // LL5 – Recently Contacted Friends (Move to Front)
    private static void runLL5_RecentlyContacted() {
        System.out.println("=== LL5 – Recently Contacted Friends ===");

        CSLinkedList<String> friends = new CSLinkedList<>();
        friends.add("Mia");
        friends.add("Noah");
        friends.add("Liam");
        friends.add("Olivia");
        friends.add("Emma");

        printList("Initial list:", friends);

        // Suppose we message Liam, then Mia, then Emma again.
        System.out.println("\nMessaging Liam...");
        friends.moveToFront("Liam");
        printList("After messaging Liam:", friends);

        System.out.println("\nMessaging Mia...");
        friends.moveToFront("Mia");
        printList("After messaging Mia:", friends);

        System.out.println("\nMessaging Emma again...");
        friends.moveToFront("Emma");
        printList("After messaging Emma:", friends);
    }

    // LL6 – Shopping List: Insert After Item
    private static void runLL6_ShoppingListAddAfter() {
        System.out.println("=== LL6 – Shopping List: Insert After Item ===");

        CSLinkedList<String> shopping = new CSLinkedList<>();
        shopping.add("Milk");
        shopping.add("Coffee");
        shopping.add("Bread");

        printList("Original shopping list:", shopping);

        System.out.println("\nInserting 'Sugar' after 'Coffee'...");
        boolean inserted = shopping.addAfter("Coffee", "Sugar");
        System.out.println("Was insert successful? " + inserted);
        printList("Shopping list now:", shopping);

        System.out.println("\nTrying to insert 'Tea' after 'Eggs' (which is not in the list)...");
        boolean inserted2 = shopping.addAfter("Eggs", "Tea");
        System.out.println("Was insert successful? " + inserted2);
        printList("Shopping list after second attempt:", shopping);
    }

    // LL7 – Bus Route Stops
    private static void runLL7_BusRouteStops() {
        System.out.println("=== LL7 – Bus Route Stops ===");

        CSLinkedList<String> stops = new CSLinkedList<>();
        stops.add("Downtown");
        stops.add("Library");
        stops.add("College");
        stops.add("Mall");

        printRoute("Original route:", stops);

        // Add a new stop in the middle
        System.out.println("\nAdding 'Stadium' between Library and College...");
        stops.add(2, "Stadium");
        printRoute("Route after adding Stadium:", stops);

        // Remove a stop that is closed
        System.out.println("\nRemoving 'Mall' (stop closed)...");
        int indexOfMall = stops.indexOf("Mall");
        if (indexOfMall != -1) {
            stops.remove(indexOfMall);
        }
        printRoute("Final route:", stops);
    }

    private static void printRoute(String label, CSLinkedList<String> stops) {
        System.out.print(label + " ");
        for (int i = 0; i < stops.size(); i++) {
            System.out.print(stops.get(i));
            if (i < stops.size() - 1) {
                System.out.print(" -> ");
            }
        }
        System.out.println();
    }

    // LL8 – Event Schedule (Insert by Time)
    private static void runLL8_EventScheduleSorted() {
        System.out.println("=== LL8 – Event Schedule (Insert by Time) ===");

        CSLinkedList<String> events = new CSLinkedList<>();

        Comparator<String> timeComparator = new Comparator<String>() {
            @Override
            public int compare(String a, String b) {
                // Our strings start with HH:MM so normal String compare works.
                return a.compareTo(b);
            }
        };

        System.out.println("Adding events out of order...\n");
        events.addInOrder("13:00 Lunch with team", timeComparator);
        events.addInOrder("09:00 Breakfast", timeComparator);
        events.addInOrder("18:30 Gym", timeComparator);
        events.addInOrder("15:15 Office hours", timeComparator);
        events.addInOrder("11:30 Study session", timeComparator);

        printList("Events in time order:", events);
    }

    // LL9 – Bug Tracker List (Remove by ID)
    private static void runLL9_BugTrackerRemoveById() {
        System.out.println("=== LL9 – Bug Tracker (Remove by ID) ===");

        CSLinkedList<String> bugIds = new CSLinkedList<>();
        bugIds.add("BUG-101");
        bugIds.add("BUG-205");
        bugIds.add("BUG-101"); // duplicate
        bugIds.add("BUG-309");
        bugIds.add("BUG-205"); // duplicate

        printList("Initial bug list:", bugIds);

        System.out.println("\nRemoving first occurrence of BUG-205...");
        boolean removed = bugIds.removeFirstOccurrence("BUG-205");
        System.out.println("Was anything removed? " + removed);
        printList("Bug list after remove:", bugIds);
    }

    // LL10 – Playlist Shuffle Copy
    private static void runLL10_PlaylistShuffleCopy() {
        System.out.println("=== LL10 – Playlist Shuffle Copy ===");

        CSLinkedList<String> original = new CSLinkedList<>();
        original.add("Song A");
        original.add("Song B");
        original.add("Song C");
        original.add("Song D");
        original.add("Song E");

        printList("Original playlist:", original);

        // Make a copy using our helper method in CSLinkedList
        CSLinkedList<String> copy = original.copy();
        printList("Copied playlist:", copy);

        // Change the copy: swap first and last songs, and add a new one
        if (copy.size() >= 2) {
            String first = copy.get(0);
            String last = copy.get(copy.size() - 1);
            copy.set(0, last);
            copy.set(copy.size() - 1, first);
        }
        copy.add("New Bonus Track");

        System.out.println("\nAfter modifying the COPY only:");
        printList("Original playlist (should be unchanged):", original);
        printList("Modified copy:", copy);
    }
}
