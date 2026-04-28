import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================
 * MAIN CLASS – TrainConsistApp
 * ============================================================
 *
 * Use Case 1: Initialize Train and Display Consist Summary
 *
 * Description:
 * Entry point of the Train Consist Management Application.
 * Initializes an empty train consist using ArrayList and
 * displays initial system state.
 *
 * @author Developer
 * @version 1.0
 */

public class TrainConsistmentManagementApp {

    public static void main(String[] args) {

        // Display welcome banner
        System.out.println("==================================");
        System.out.println("=== Train Consist Management App ===");
        System.out.println("==================================\n");


        // Create dynamic list to store bogies
        List<String> trainConsist = new ArrayList<>();


        // Display initialization confirmation
        System.out.println("Train initialized successfully...\n");


        // Display initial consist information
        System.out.println("Initial Bogie Count : "
                + trainConsist.size());

        System.out.println("Current Train Consist : "
                + trainConsist);


        // System ready message
        System.out.println("\nSystem ready for operations...");
    }
}
