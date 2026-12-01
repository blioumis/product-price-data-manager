package testControllermethods;

import dto.YearDTO;
import java.util.List;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class testForUC3 {
    private controller.ControllerImplementation c;

    @Before
    public void setUp() throws Exception {
        c = new controller.ControllerImplementation();
        String iniPath = "src/main/resources/config/config.ini";
        c.initializeFromIni(iniPath, "\t");
    }

    @Test
    public void testForUC3_HappyDay() throws Exception {
        List<YearDTO> allYears = c.listYears();
        assertNotNull(allYears);
        assertFalse(allYears.isEmpty());
        int firstYear = allYears.get(0).getYear();
        YearDTO selectedYear = c.getYearMeasurements(firstYear);

        assertNotNull(selectedYear);
        assertEquals(firstYear, selectedYear.getYear());
        assertNotNull(selectedYear.getMeasurements());
        assertFalse(selectedYear.getMeasurements().isEmpty());
    }

    @Test
    public void testForUC3_RainyDay() {
        List<YearDTO> allYears = c.listYears();
        assertNotNull(allYears);
        assertFalse(allYears.isEmpty());
        int latestYear = allYears.get(0).getYear();
        for (YearDTO year : allYears) {
            if (year.getYear() > latestYear) {
                latestYear = year.getYear();
            }
        }
        // Choose a year beyond the latest year in the dataset.
        int invalidYear = latestYear + 1;
        YearDTO missingYear = c.getYearMeasurements(invalidYear);

        assertNull(missingYear);
    }
}
