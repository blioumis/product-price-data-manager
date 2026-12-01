package testControllermethods;

import java.util.List;
import dto.Top10AppearanceDTO;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class testForUC8 {
    private controller.ControllerImplementation c;

    @Before
    public void setUp() throws Exception {
        c = new controller.ControllerImplementation();
        String iniPath = "src/main/resources/config/config.ini";
        c.initializeFromIni(iniPath, "\t");
    }

    @Test
    public void testForUC8_HappyDay() throws Exception {
        List<Top10AppearanceDTO> top10Products = c.computeTop10ProductAppearances();
        assertNotNull(top10Products);
        assertFalse(top10Products.isEmpty());

        for (Top10AppearanceDTO product : top10Products) {
            assertNotNull(product.getName());
            assertFalse(product.getName().trim().isEmpty());
            assertTrue(product.getCount() > 0);
        }
    }

    @Test
    public void testForUC8_RainyDay() throws Exception {
        // Use a fresh controller without loading the dataset.
        controller.ControllerImplementation emptyController = new controller.ControllerImplementation();
        List<Top10AppearanceDTO> emptyTop10 = emptyController.computeTop10ProductAppearances();
        assertNotNull(emptyTop10);
        assertTrue(emptyTop10.isEmpty());
    }
}
