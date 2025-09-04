/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tvseriesmanagement;

import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Series series = new Series();

        while (true) {
            System.out.println("Enter (1) to launch menu or any other key to exit");
            String input = scanner.nextLine();
            if (!input.equals("1")) {
                series.exitSeriesApplication();
            }

            System.out.println("***********");
            System.out.println("LATEST SERIES 2025");
            System.out.println("********************");
            System.out.println("Please select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit Application.");

            input = scanner.nextLine();

            switch (input) {
                case "1":
                    series.captureSeries(scanner);
                    break;
                case "2":
                    System.out.println("*************************");
                    System.out.print("Enter the series id to search: ");
                    String searchId = scanner.nextLine();
                    System.out.println(series.searchSeries(searchId));
                    break;
                case "3":
                    System.out.print("Enter the series id to update: ");
                    String updateId = scanner.nextLine();
                    series.updateSeries(updateId, scanner);
                    break;
                case "4":
                    System.out.print("Enter the series id to delete: ");
                    String deleteId = scanner.nextLine();
                    series.deleteSeries(deleteId, scanner);
                    break;
                case "5":
                    series.seriesReport();
                    break;
                case "6":
                    series.exitSeriesApplication();
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

            System.out.println("Enter (1) to launch menu or any other key to exit");
            input = scanner.nextLine();
            if (!input.equals("1")) {
                series.exitSeriesApplication();
            }
        }
    }
}