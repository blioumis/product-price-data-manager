package testControllermethods;

import java.util.List;
import dto.YearDTO;
import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class testForUC2 {
    private controller.ControllerImplementation c;

    @Before
    public void setUp() throws Exception {
        c = new controller.ControllerImplementation();
        String iniPath = "src/main/resources/config/config.ini";
        c.initializeFromIni(iniPath, "\t");
    }

    @Test
    public void testForUC2_HappyDay() throws Exception {
        List<YearDTO> allYears = c.reportAllYearsAllProductPrices();
        assertNotNull(allYears);
        assertFalse(allYears.isEmpty());
        YearDTO firstYear = allYears.get(0);
        assertNotNull(firstYear.getMeasurements());
        assertFalse(firstYear.getMeasurements().isEmpty());
    }

    @Test
    public void testForUC2_RainyDay() {
        // Use a fresh controller without loading the dataset.
        controller.ControllerImplementation c = new controller.ControllerImplementation();
        List<YearDTO> allYears = c.reportAllYearsAllProductPrices();
        assertNotNull(allYears);
        assertTrue(allYears.isEmpty());
    }

}
