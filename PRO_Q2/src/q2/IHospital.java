package q2;

/**
 * Interface defining operations for hospital inspection data.
 */
public interface IHospital {
    /**
     * Save a new hospital inspection record (returns true if saved).
     */
    boolean saveInspection(HospitalData data);

    /**
     * Return an array (or list) of saved HospitalData for printing.
     */
    HospitalData[] getInspections();

    /**
     * Validate hospital input data (name, location, years).
     */
    boolean validate(HospitalData data);
}

