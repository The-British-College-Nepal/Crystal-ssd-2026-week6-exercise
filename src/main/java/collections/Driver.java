
package collections;

/**
 * Simple Driver to test the NameManager and NumberSorter classes.
 *
 * @author mdixon (adapted for SSD 2026 by Sudan Pudasaini)
 */
public class Driver {

    public static void main(String[] args) {

        // Test the Name Manager
        NameManager manager = new NameManager();

        manager.addName("M.Mickleson");
        manager.addName("Johnua Taylor Biggs");
        manager.addName("P.Smith");
        manager.addName("Peter Jonathan Smythton");
        manager.addName("P.Thompson");

        // Print all 5 names
        manager.printNames();

        // Remove names longer than 15 characters
        manager.removeLongNames();

        // Print the remaining 3 names
        manager.printNames();

        // Test the Number Sorter
        NumberSorter sorter = new NumberSorter();

        // Test ascending order
        sorter.sort(new int[]{1, 9, 2, 3, 10, 8, 12, 1, 99, 2, 43, 68, 109, 0}, true);
        sorter.sort(new int[]{1, 2, 3, 4}, true);
        sorter.sort(new int[]{4, 3, 2, 1}, true);

        // Test descending order
        sorter.sort(new int[]{1, 9, 2, 3, 10, 8, 12, 1, 99, 2, 43, 68, 109, 0}, false);
        sorter.sort(new int[]{1, 2, 3, 4}, false);
        sorter.sort(new int[]{4, 3, 2, 1}, false);
    }
}
