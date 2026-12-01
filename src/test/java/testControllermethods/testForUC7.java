package testControllermethods;

import java.util.List;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import dto.ProductStatsDTO;
public class testForUC7 {
    private controller.ControllerImplementation c;

    @Before
    public void setUp() throws Exception {
        c = new controller.ControllerImplementation();
        String iniPath = "src/main/resources/config/config.ini";
        c.initializeFromIni(iniPath, "\t");
    }

    @Test
    public void testForUC7_HappyDay() {
        List<ProductStatsDTO> statsList = c.computeProductStats();
        assertNotNull(statsList);
        assertFalse(statsList.isEmpty());

        for (ProductStatsDTO product : statsList) {
            assertNotNull(product.getProduct());
            assertFalse(product.getProduct().trim().isEmpty());

            double min = product.getMin();
            double max = product.getMax();
            double avg = product.getAverage();
            double last = product.getLastValue();

            // The average and last value must lie within the observed range.
            assertTrue(min <= max);
            assertTrue(avg >= min && avg <= max);
            assertTrue(last >= min && last <= max);
        }
    }

    @Test
    public void testForUC7_RainyDay() throws Exception {
        // Use a fresh controller without loading the dataset.
        controller.ControllerImplementation emptyController = new controller.ControllerImplementation();
        List<ProductStatsDTO> emptyStatsList = emptyController.computeProductStats();
        assertNotNull(emptyStatsList);
        assertTrue(emptyStatsList.isEmpty());
    }

}
