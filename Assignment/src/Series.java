import java.util.ArrayList;
import java.util.Scanner;

public class Series {
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void CaptureSeries() {
        System.out.println();
        System.out.println("**************************");
        System.out.println("CAPTURE A NEW SERIES");
        System.out.println("**************************");

        System.out.print("Enter The Series ID: ");
        String id = sc.nextLine();

        System.out.print("Enter The Series Name: ");
        String name = sc.nextLine();

        String ageRestriction;
        while (true) {
            System.out.print("Enter The Series Age Restriction: ");
            ageRestriction = sc.nextLine();
            if (isNumeric(ageRestriction)) {
                int age = Integer.parseInt(ageRestriction);
                if (age >= 2 && age <= 18) break;
                else System.out.println("Invalid age restriction. Must be between 2 and 18.");
            } else {
                System.out.println("Invalid input. Only numbers allowed.");
            }
        }

        System.out.print("Enter The Number of Episodes: ");
        String episodes = sc.nextLine();

        seriesList.add(new SeriesModel(id, name, ageRestriction, episodes));
        System.out.println("Series Processed Successfully!!!");
        System.out.println();
    }

    public void SearchSeries() {
        System.out.println("Search a Series");
        System.out.print("Enter Series ID to search: ");
        String id = sc.nextLine();

        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                displaySeries(s);
                return;
            }
        }
        System.out.println("No series data could be found for ID: " + id);
    }

    public void UpdateSeries() {
        System.out.println("Update a Series");
        System.out.print("Enter Series ID to update: ");
        String id = sc.nextLine();

        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                System.out.print("Enter New Name: ");
                s.SeriesName = sc.nextLine();

                while (true) {
                    System.out.print("Enter New Age Restriction: ");
                    String age = sc.nextLine();
                    if (isNumeric(age)) {
                        int num = Integer.parseInt(age);
                        if (num >= 2 && num <= 18) {
                            s.SeriesAge = age;
                            break;
                        } else System.out.println("Invalid age. Must be between 2 and 18.");
                    } else System.out.println("Invalid input. Numbers only.");
                }

                System.out.print("Enter a New Number of Episodes: ");
                s.SeriesNumberOfEpisodes = sc.nextLine();

                System.out.println("Series updated successfully!");
                return;

            }
            System.out.println();
        }
        System.out.println("No series found with this ID: " + id);
        System.out.println();
    }

    public void DeleteSeries() {
        System.out.println("Delete a Series");
        System.out.print("Enter Series ID to delete: ");
        String id = sc.nextLine();

        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                System.out.print("Are you sure you want to delete this series?: ");
                String confirm = sc.nextLine();
                if (confirm.equalsIgnoreCase("yes")) {
                    seriesList.remove(s);
                    System.out.println("Series deleted successfully.");
                } else {
                    System.out.println("Delete cancelled.");
                }
                return;
            }
        }
        System.out.println("No series found with ID: " + id);
        System.out.println();
    }

    public void SeriesReport() {
        System.out.println("Series Report");
        if (seriesList.isEmpty()) {
            System.out.println("No series available.");
            return;
        }
        for (SeriesModel s : seriesList) {
            displaySeries(s);
        }
    }

    public void ExitSeriesApplication() {
        System.out.println("Exiting the application. Goodbye!");
        System.exit(0);
    }

    private void displaySeries(SeriesModel s) {
        System.out.println("*************************");
        System.out.println("Series ID: " + s.SeriesId);
        System.out.println("Series Name: " + s.SeriesName);
        System.out.println("Age Restriction: " + s.SeriesAge);
        System.out.println("Number of Episodes: " + s.SeriesNumberOfEpisodes);
        System.out.println("*************************");
    }

    private boolean isNumeric(String str) {
        return str.matches("\\d+");
    }
}
