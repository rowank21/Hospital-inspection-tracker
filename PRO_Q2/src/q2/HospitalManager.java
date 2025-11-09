package q2;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Manages storage, validation and file saving for hospital inspections.
 * Keeps up to a maximum of 5 records as required.
 */
public class HospitalManager implements IHospital {

    private static final int MAX_RECORDS = 5;
    private final ArrayList<HospitalData> inspections = new ArrayList<>();

    @Override
    public boolean saveInspection(HospitalData data) {
        if (!validate(data)) return false;
        if (inspections.size() >= MAX_RECORDS) return false; // do not exceed 5
        inspections.add(data);
        return true;
    }

    @Override
    public HospitalData[] getInspections() {
        return inspections.toArray(new HospitalData[0]);
    }

    @Override
    public boolean validate(HospitalData data) {
        if (data == null) return false;
        if (data.getName() == null || data.getName().trim().isEmpty()) return false;
        if (data.getLocation() == null || data.getLocation().trim().isEmpty()) return false;
        int y = data.getYearsSinceInspection();
        return y >= 1 && y <= 5;
    }

    /**
     * Save inspections to a sequential text file (inspections.txt).
     * Each record on its own line.
     */
    public boolean saveToFile(String filename) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (HospitalData d : inspections) {
                // CSV-like line: name|location|years
                bw.write(d.getName() + "|" + d.getLocation() + "|" + d.getYearsSinceInspection());
                bw.newLine();
            }
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    /**
     * Clear all stored inspections (used by Clear button).
     */
    public void clearAll() {
        inspections.clear();
    }
}
