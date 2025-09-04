/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tvseriesmanagement;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class Series {
    private static ArrayList<SeriesModel> seriesList = new ArrayList<>();

    public void captureSeries(Scanner scanner) {
        System.out.println("*************************");
        System.out.println("CAPTURE A NEW SERIES");
        System.out.println("*************************");

        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();

        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();

        String age;
        while (true) {
            System.out.print("Enter the series age restriction: ");
            age = scanner.nextLine();
            if (isValidAge(age)) {
                break;
            } else {
                System.out.println("You have entered a incorrect series age!!! Please re-enter the series age");
            }
        }

        System.out.print("Enter the number of episodes for " + name + ": ");
        String episodes = scanner.nextLine();

        SeriesModel series = new SeriesModel();
        series.seriesId = id;
        series.seriesName = name;
        series.seriesAge = age;
        series.seriesNumberOfEpisodes = episodes;
        seriesList.add(series);

        System.out.println("Series processed successfully!!!");
    }

    public String searchSeries(String id) {
        for (SeriesModel series : seriesList) {
            if (series.seriesId.equals(id)) {
                return "*************************\n" +
                       "SERIES ID: " + series.seriesId + "\n" +
                       "SERIES NAME: " + series.seriesName + "\n" +
                       "SERIES AGE RESTRICTION: " + series.seriesAge + "\n" +
                       "SERIES NUMBER OF EPISODES: " + series.seriesNumberOfEpisodes + "\n" +
                       "*************************";
            }
        }
        return "Series with Series Id: " + id + " was not found!\n*************************";
    }

    public void updateSeries(String id, Scanner scanner) {
        for (SeriesModel series : seriesList) {
            if (series.seriesId.equals(id)) {
                System.out.print("Enter the series name: ");
                series.seriesName = scanner.nextLine();

                String age;
                while (true) {
                    System.out.print("Enter the age restriction: ");
                    age = scanner.nextLine();
                    if (isValidAge(age)) {
                        series.seriesAge = age;
                        break;
                    } else {
                        System.out.println("You have entered a incorrect series age!!! Please re-enter the series age");
                    }
                }

                System.out.print("Enter the number of episodes: ");
                series.seriesNumberOfEpisodes = scanner.nextLine();
                return;
            }
        }
        System.out.println("Series with Series Id: " + id + " was not found!");
    }

    public boolean deleteSeries(String id, Scanner scanner) {
        for (int i = 0; i < seriesList.size(); i++) {
            if (seriesList.get(i).seriesId.equals(id)) {
                System.out.print("Are you sure you want to delete series " + id + " from the system? Yes (y) to delete.\n");
                String confirm = scanner.nextLine();
                if (confirm.equalsIgnoreCase("y")) {
                    seriesList.remove(i);
                    System.out.println("Series with Series Id: " + id + " WAS deleted!");
                    return true;
                }
                return false;
            }
        }
        System.out.println("Series with Series Id: " + id + " was not found!");
        return false;
    }

    public void seriesReport() {
        for (int i = 0; i < seriesList.size(); i++) {
            SeriesModel series = seriesList.get(i);
            System.out.println("Series " + (i + 1));
            System.out.println("SERIES ID: " + series.seriesId);
            System.out.println("SERIES NAME: " + series.seriesName);
            System.out.println("SERIES AGE RESTRICTION: " + series.seriesAge);
            System.out.println("NUMBER OF EPISODES: " + series.seriesNumberOfEpisodes);
            System.out.println();
        }
    }

    public void exitSeriesApplication() {
        System.exit(0);
    }

    public boolean isValidAge(String ageStr) {
        try {
            int age = Integer.parseInt(ageStr);
            return age >= 2 && age <= 18;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}