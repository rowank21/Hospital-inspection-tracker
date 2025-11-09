package q2;

/**
 * Simple data holder for a hospital inspection record.
 */
public class HospitalData {
    private String name;
    private String location;
    private int yearsSinceInspection;

    public HospitalData(String name, String location, int yearsSinceInspection) {
        this.name = name;
        this.location = location;
        this.yearsSinceInspection = yearsSinceInspection;
    }

    public String getName() { return name; }
    public String getLocation() { return location; }
    public int getYearsSinceInspection() { return yearsSinceInspection; }

    @Override
    public String toString() {
        return String.format("Hospital: %s | Location: %s | Years since inspection: %d",
                name, location, yearsSinceInspection);
    }
}
