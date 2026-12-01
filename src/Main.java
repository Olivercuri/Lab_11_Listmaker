import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // Create an ArrayList to store Strings
        ArrayList<String> myArrList = new ArrayList<>();

        boolean quit = false;

        // Menu-driven loop
        while (!quit) {

            displayListAndMenu(myArrList);

            String choice = SafeInput.getRegExString(
                    "Enter your choice: ",
                    "[AaDdIiPpQq]"
            ).toUpperCase();

            switch (choice) {

                case "A":
                    addItem(myArrList);
                    break;

                case "D":
                    deleteItem(myArrList);
                    break;

                case "I":
                    insertItem(myArrList);
                    break;

                case "P":
                    printList(myArrList);
                    break;

                case "Q":
                    quit = quitProgram();
                    break;
            }
        }

        System.out.println("Thank you for using ListMaker!");
    }

    // Display the current list and menu
    private static void displayListAndMenu(ArrayList<String> list) {

        System.out.println("\n===== LISTMAKER =====");

        printList(list);

        System.out.println("\nA - Add an item");
        System.out.println("D - Delete an item");
        System.out.println("I - Insert an item");
        System.out.println("P - Print the list");
        System.out.println("Q - Quit");

        System.out.println("=====================");
    }

    // Add an item to the end of the list
    private static void addItem(ArrayList<String> list) {

        System.out.println("\nADD ITEM");

        String item = SafeInput.getNonZeroLenString(
                "Enter the item to add: "
        );

        list.add(item);

        System.out.println("Item added successfully!");
    }

    // Delete an item from the list
    private static void deleteItem(ArrayList<String> list) {

        System.out.println("\nDELETE ITEM");

        if (list.isEmpty()) {
            System.out.println("The list is empty. Nothing to delete.");
            return;
        }

        printList(list);

        int itemNumber = SafeInput.getRangedInt(
                "Enter the item number to delete: ",
                1,
                list.size()
        );

        String removedItem = list.remove(itemNumber - 1);

        System.out.println("Removed item: " + removedItem);
    }

    // Insert an item at a specific position
    private static void insertItem(ArrayList<String> list) {

        System.out.println("\nINSERT ITEM");

        printList(list);

        int position = SafeInput.getRangedInt(
                "Enter the position to insert the item: ",
                1,
                list.size() + 1
        );

        String item = SafeInput.getNonZeroLenString(
                "Enter the item to insert: "
        );

        list.add(position - 1, item);

        System.out.println("Item inserted successfully!");
    }

    // Print the current list
    private static void printList(ArrayList<String> list) {

        System.out.println("\nCURRENT LIST:");

        if (list.isEmpty()) {
            System.out.println("The list is currently empty.");
        } else {

            for (int i = 0; i < list.size(); i++) {

                System.out.println(
                        (i + 1) + ". " + list.get(i)
                );
            }
        }
    }

    // Ask the user if they are sure they want to quit
    private static boolean quitProgram() {

        System.out.println("\nQUIT PROGRAM");

        boolean confirm = SafeInput.getYNConfirm(
                "Are you sure you want to quit?"
        );

        if (confirm) {
            System.out.println("Exiting ListMaker...");
            return true;
        } else {
            System.out.println("Returning to the menu...");
            return false;
        }
    }
}