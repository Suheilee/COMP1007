import java.util.*;
import java.io.*;

public class EnterData {
    /**
     * EnterData Program
     * Author: Amashki Samarasinghe
     * Curtin ID: 22187972
     * Created: 05/05/2024
     * Modified: 15/05/2024
     */
    public static void main(String[] args) {
        //Declaring Variables
        Scanner input = new Scanner(System.in);
        int teamNo, position;
        double fastestTime;
        String teamName, carCode, driverName, grandPrix, fileName;
        fileName = "default";
        char moreData = 'Y';

        System.out.println("Welcome to the FIA F1 Data Entry Program \n \n");

        System.out.println("What would you like to name your csv file?");
        fileName = input.nextLine();

        writeHeader(fileName, "TeamName, CarCode, DriverName, GrandPrix, PositionFinished, FastestLap");

        while (moreData == 'Y') {
            System.out.println(" How many F1 teams are there?");
            teamNo = input.nextInt();

            for (int i = 1; i <= teamNo; i++) {
                input.nextLine();
                System.out.println("Enter the data: \n");

                teamName = getString(input, "Team name: ");

                carCode = getString(input, "Car Code: ");

                driverName = getString(input, "Driver Name: ");

                grandPrix = getString(input, "Grand Prix: ");

                System.out.println("Position Finished (Did not finish = -1): ");
                do {
                    while (!input.hasNextInt()) {
                        System.out.println("Position Finished must be an integer. Enter again: ");
                        input.next();
                    }
                    position = input.nextInt();
                    if (position < -1) {
                        System.out.println("Error: Position finished cannot be 0. Enter again: ");
                    } else if (position == 0) {
                        System.out.println("Error: Position finished cannot be less than -1. Enter again: ");
                    }
                } while (position == 0 || position < -1);

                System.out.println("Fastest Lap in seconds: ");
                do {
                    while (!input.hasNextDouble()) {
                        System.out.println("Fastest Lap must be a double. Enter again: ");
                        input.next();
                    }
                    fastestTime = input.nextDouble();
                    if (fastestTime < 0) {
                        System.out.println("Error: Fastest Lap must be a non-negative double. Enter again: ");
                    }
                } while (fastestTime < 0);

                writeToCSV(fileName, teamName, carCode, driverName, grandPrix, position, fastestTime);
            }

            System.out.println("Would you like to enter more data (Y or N)?");
            moreData = input.next().charAt(0);
            moreData = Character.toUpperCase(moreData);
        }

        System.out.println("The current data looks like this: ");

        readFile(fileName + ".csv");

        input.close();

    }

    private static String getString(Scanner input, String prompt) {
        String[] parts = prompt.split(": ");
        String variableName = parts[0];
        String name;
        while (true) {
            System.out.println(prompt);
            name = input.nextLine().toUpperCase();
            if (!name.isEmpty()) {
                return name;
            }
            System.out.println("Error: " + variableName + " cannot be empty. Try again: ");
        }
    }

    public static void readFile(String pFileName) {
        FileInputStream fileStream = null;
        InputStreamReader isr;
        BufferedReader bufRdr;
        String line;
        try {
            fileStream = new FileInputStream(pFileName);
            isr = new InputStreamReader(fileStream);
            bufRdr = new BufferedReader(isr);
            line = bufRdr.readLine();
            while (line != null) {
                System.out.println(line);
                line = bufRdr.readLine();
            }
            fileStream.close();
        } catch (IOException errorDetails) {
            if (fileStream != null) {
                try {
                    fileStream.close();
                } catch (IOException ex2) {
                }
            }
            System.out.println("Error in fileProcessing: " + errorDetails.getMessage());
        }

    }

    private static void writeHeader(String fileName, String header) {
        FileOutputStream fileStrm = null;
        PrintWriter pw;
        try {
            fileStrm = new FileOutputStream(fileName + ".csv", true);
            pw = new PrintWriter(fileStrm);
            pw.println(header);
            pw.close();
        } catch (IOException error) {
            System.out.println("Error in writing to file: " + error.getMessage());
        }
    }

    private static void writeToCSV(String fileName, String teamName, String carCode, String driverName,
            String grandPrix, int position, double fastestTime) {
        FileOutputStream fileStrm = null;
        PrintWriter pw;
        try {
            fileStrm = new FileOutputStream(fileName + ".csv", true);
            pw = new PrintWriter(fileStrm);
            pw.println(
                    teamName + ", " + carCode + ", " + driverName + ", " + grandPrix + ", " + position + ", "
                            + fastestTime);
            pw.close();
        } catch (IOException error) {
            System.out.println("Error in writing to file: " + error.getMessage());
        }

    }
}