/**
 * Team Class
 * Author: Amashki Samarasinghe
 * Curtin ID: 22187972
 * Created: 08/05/2024
 * Modified: 15/05/2024
 */
public class Team {
    private String teamName;
    private String carCode;
    private String driverName;
    private String grandPrix;
    private int position;
    private double fastestTime;

    public Team(String teamName, String carCode, String driverName, String grandPrix, int position,
            double fastestTime) {
        this.teamName = teamName;
        this.carCode = carCode;
        this.driverName = driverName;
        this.grandPrix = grandPrix;
        this.position = position;
        this.fastestTime = fastestTime;
    }

    public Team() {
        teamName = "Ferrari";
        carCode = "RB21";
        driverName = "Max Verstappen";
        grandPrix = "Australia";
        position = 12;
        fastestTime = 205.50;
    }

    // copy constructor
    public Team(Team team) {
        this.teamName = team.getTeamName();
        this.carCode = team.getCarCode();
        this.driverName = team.getDriverName();
        this.grandPrix = team.getGrandPrix();
        this.position = team.getPosition();
        this.fastestTime = team.getFastestTime();
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public String getCarCode() {
        return carCode;
    }

    public void setCarCode(String carCode) {
        this.carCode = carCode;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public String getGrandPrix() {
        return grandPrix;
    }

    public void setGrandPrix(String grandPrix) {
        this.grandPrix = grandPrix;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public double getFastestTime() {
        return fastestTime;
    }

    public void setFastestTime(double fastestTime) {
        this.fastestTime = fastestTime;
    }

}