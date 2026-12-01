package testControllermethods;

import dto.Top10AppearanceDTO;
import java.util.List;
import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class testForUC9 {
    private controller.ControllerImplementation c;

    @Before
    public void setUp() throws Exception {
        c = new controller.ControllerImplementation();
        String iniPath = "src/main/resources/config/config.ini";
        c.initializeFromIni(iniPath, "\t");
    }

    @Test
    public void testForUC9_HappyDay() throws Exception {
        List<Top10AppearanceDTO> top10Categories = c.computeTop10CategoryAppearances();
        assertNotNull(top10Categories);
        assertFalse(top10Categories.isEmpty());

        for (Top10AppearanceDTO category : top10Categories) {
            assertNotNull(category.getName());
            assertFalse(category.getName().trim().isEmpty());
            assertTrue(category.getCount() > 0);
        }
    }

    @Test
    public void testForUC9_RainyDay() throws Exception {
        // Use a fresh controller without loading the dataset.
        controller.ControllerImplementation emptyController = new controller.ControllerImplementation();
        List<Top10AppearanceDTO> emptyTop10 = emptyController.computeTop10CategoryAppearances();
        assertNotNull(emptyTop10);
        assertTrue(emptyTop10.isEmpty());

    }

}
