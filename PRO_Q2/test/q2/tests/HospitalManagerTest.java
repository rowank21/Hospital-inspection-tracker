package q2.tests;

import org.junit.Assert;
import org.junit.Test;
import q2.HospitalData;
import q2.HospitalManager;

/**
 * Unit tests for HospitalManager validate and save behavior.
 */
public class HospitalManagerTest {

    @Test
    public void Validate_ValidData_ReturnsTrue() {
        HospitalManager hm = new HospitalManager();
        HospitalData d = new HospitalData("City Hospital", "Pretoria", 2);
        Assert.assertTrue(hm.validate(d));
    }

    @Test
    public void Validate_InvalidData_ReturnsFalse() {
        HospitalManager hm = new HospitalManager();
        HospitalData d1 = new HospitalData("", "Cape Town", 2); // invalid name
        HospitalData d2 = new HospitalData("Clinic", "", 2); // invalid location
        HospitalData d3 = new HospitalData("Clinic", "City", 6); // invalid years
        Assert.assertFalse(hm.validate(d1));
        Assert.assertFalse(hm.validate(d2));
        Assert.assertFalse(hm.validate(d3));
    }

    @Test
    public void SaveInspection_MaxFiveRecords_RejectsSixth() {
        HospitalManager hm = new HospitalManager();
        // add 5 valid records
        for (int i = 0; i < 5; i++) {
            boolean saved = hm.saveInspection(new HospitalData("H" + i, "Loc" + i, 1));
            Assert.assertTrue(saved);
        }
        // sixth should fail
        boolean saved6 = hm.saveInspection(new HospitalData("H6", "Loc6", 2));
        Assert.assertFalse(saved6);
    }
}

