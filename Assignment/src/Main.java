import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Series seriesManager = new Series();
        Scanner sc = new Scanner(System.in);

        System.out.println("LATEST SERIES - 2025");
        System.out.println("**************************************");
        System.out.println("Enter (1) to launch menu or any other key to exit");
        System.out.println();

        while (true) {
            System.out.println("**********************************************");
            System.out.println("Please select one of the following menu items: ");
            System.out.println("1. Capture a new series");
            System.out.println("2. Search for a series");
            System.out.println("3. Update a series age restriction.");
            System.out.println("4. Delete a series.");
            System.out.println("5. Print Series Report - 2025.");
            System.out.println("6. Exit Application.");
            System.out.println("**********************************************");

            System.out.println();
            System.out.print("Choose an option: ");

            String choice = sc.nextLine();
            switch (choice) {
                case "1": seriesManager.CaptureSeries(); break;
                case "2": seriesManager.SearchSeries(); break;
                case "3": seriesManager.UpdateSeries(); break;
                case "4": seriesManager.DeleteSeries(); break;
                case "5": seriesManager.SeriesReport(); break;
                case "6": seriesManager.ExitSeriesApplication(); break;
                default: System.out.println("Invalid choice. Please try again.");
                System.out.println();
            }
        }
    }
}
