
/**
* Team Analysis Programme
* Author: Amashki Samarasinghe
* Curtin ID: 22187972
* Created: 05/05/2024
* Modified: 15/05/2024
*/

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class TeamAnalysis {
    public static void main(String[] args) {

        //declare scanner
        Scanner input = new Scanner(System.in);
        //declare variables
        String fileName, carCode, teamName;
        int analysisType;

        //Welcome and prompting for the the fileName
        System.out.println("Welcome to the FIA F1 analysis program \n \n");
        System.out.println("Enter the name of the file containing the data: ");
        fileName = input.nextLine();

        // reads the data from the csv file into the team array
        Team[] teams = readData(fileName + ".csv");

        //Choice between single and all teams analysis
        System.out.println("Select from the following: \n1. An all teams analysis \n2. Single teams analysis \n");

        do {
            while (!input.hasNextInt()) {
                System.out.println("Your choice must be an integer. Enter again: ");
                input.next();
            }
            analysisType = input.nextInt();
            input.nextLine();
            if (!(analysisType == 1 || analysisType == 2)) {
                System.out.println("Invalid input. Please enter either 1 or 2.");
            }
        } while (!(analysisType == 1 || analysisType == 2));

        //prompting for carCode and running all teams analysis
        if (analysisType == 1) {
            System.out.println("Please enter the car code: ");
            carCode = input.nextLine();
            carCode = carCode.toUpperCase();
            AllTeams(teams, carCode);
        }

        //prompting for the name of the team and running a single teams analysis
        if (analysisType == 2) {
            System.out.println("Please enter the name of the Team: ");
            teamName = input.nextLine();
            input.next();
            teamName = teamName.toUpperCase();
            singleTeam(teams, teamName);
        }

        input.close();
    }

    //method to read the data from the csv file into the team array
        public static Team[] readData(String fileName) {
        int teamCount = 0;
        int initialCount = 100;
        Team[] newTeams = new Team[initialCount];

        FileInputStream fileStream = null;
        InputStreamReader isr;
        BufferedReader bufRdr;
        String line;
        try {
            fileStream = new FileInputStream(fileName);
            isr = new InputStreamReader(fileStream);
            bufRdr = new BufferedReader(isr);
            bufRdr.readLine();
            line = bufRdr.readLine();

            while (line != null) {
                //splitting the data in each line of the csv file at the comma, and assigning them to the teams attributes
                String[] data = line.split(",");
                String teamName = data[0].trim();
                String carCode = data[1].trim();
                String driverName = data[2].trim();
                String grandPrix = data[3].trim();
                int position = Integer.parseInt(data[4].trim());
                double fastestTime = Double.parseDouble(data[5].trim());

                if (teamCount >= newTeams.length) {
                    // Resize the array if it's full
                    Team[] resizedTeams = new Team[newTeams.length * 2];
                    System.arraycopy(newTeams, 0, resizedTeams, 0, newTeams.length);
                    newTeams = resizedTeams;
                }

                //new team object for the line
                newTeams[teamCount] = new Team(teamName, carCode, driverName, grandPrix, position, fastestTime);

                teamCount++;

                line = bufRdr.readLine(); // Read the next line

            }
            fileStream.close();
        } catch (IOException errorDetails) {
            if (fileStream != null) {
                try {
                    fileStream.close();
                } catch (IOException ex2) {
                    System.out.println("Error: " + ex2);
                }
            }
            System.out.println("Error in fileProcessing: " + errorDetails.getMessage());
        }
        return Arrays.copyOf(newTeams, teamCount);

    }

    private static void AllTeams(Team[] teams, String carCode) {
        //returns the analysis of all the teams
        checkCompleted(teams);
        checkIncomplete(teams);
        sortSlowest(teams); // sort in ascending order
        printFastest(teams);
        sortFastest(teams); //sort in descending order
        printOrder(teams);
        sortByCarCode(teams, carCode);
    }

    private static void singleTeam(Team[] teams, String teamName) {
        // Sort teams in ascending order based on speed
        sortSlowest(teams);
        //Print out the drivers in the given team based on speed
        System.out.println("Drivers in team" + teamName + "Sorted based on speed in ascending order: ");
        printTeam(teams, teamName);

        // Sort teams in descending order based on speed
        sortFastest(teams);
        System.out.println("Drivers in team" + teamName + "Sorted based on speed in descending order: ");
        printTeam(teams, teamName);
    }

    private static void printTeam(Team[] teams, String teamName) {
        for (int i = 0; i < teams.length; i++) {
            //go through the array and print the driver name within the given team name
            if (teamName.equals(teams[i].getTeamName())) {
                System.out.println(teams[i].getDriverName());
            }
        }
    }

    private static void sortSlowest(Team[] teams) {
        //sorting the teams in ascending order
        for (int i = 0; i < teams.length - 1; i++) {
            for (int j = 0; j < teams.length - 1 - i; j++) {
                if (teams[j].getFastestTime() > teams[j + 1].getFastestTime()) {
                    Team temp = teams[j];
                    teams[j] = teams[j + 1];
                    teams[j + 1] = temp;
                }
            }
        }
    }

    public static void sortFastest(Team[] teams) {
        // Sort teams based on speed from fastest to slowest
        for (int i = 0; i < teams.length - 1; i++) {
            for (int j = 0; j < teams.length - 1 - i; j++) {
                if (teams[j].getFastestTime() < teams[j + 1].getFastestTime()) {
                    Team temp = teams[j];
                    teams[j] = teams[j + 1];
                    teams[j + 1] = temp;
                }
            }
        }
    }

    private static void printFastest(Team[] teams) {
        // Print the fastest team
        System.out.println("Fastest Team: " + teams[0].getTeamName());
    }

    private static void printOrder(Team[] teams) {
        // Print the sorted teams
        System.out.println("Teams sorted by fastest lap:");
        for (int i = 0; i < teams.length; i++) {
            System.out.println(teams[i].getTeamName() + " - Fastest Lap: " + teams[i].getFastestTime());
        }

    }

    private static void sortByCarCode(Team[] teams, String carCode) {
        if (teams == null || teams.length == 0) {
            System.out.println("No teams available.");
            return;
        }

        carCode = carCode.toUpperCase(); //converts user's car code input to upper case
        System.out.println("Driver and Team name based on Car Code: ");
        boolean found = false;
        for (int i = 0; i < teams.length; i++) {
            //prints the team name and driver name for the teams with the given car code
            if (carCode.equals(teams[i].getCarCode())) {
                System.out.println(teams[i].getTeamName() + ": " + teams[i].getDriverName());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No teams found with Car Code: " + carCode);
        }
    }

    private static void checkIncomplete(Team[] teams) {
        // lists out the teams with no driver completing the race
        //sets the speed to 205.5 seconds
        System.out.println("Teams with no driver completing the race: ");
        for (int i = 0; i < teams.length; i++) {
            if (teams[i].getPosition() == -1) {
                teams[i].setFastestTime(205.5);
                System.out.println(teams[i].getTeamName());
            }
        }
    }

    private static void checkCompleted(Team[] teams) {
        //lists the teams with drivers completing the race
        System.out.println("Teams with at least one driver completing the race: ");
        for (int i = 0; i < teams.length; i++) {
            Team team = teams[i];
            if (team.getPosition() != -1) {
                System.out.println(team.getTeamName());
            }
        }
    }

}
