package testControllermethods;

import java.util.List;
import dto.CategoryHighlightDTO;
import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

/**
 * Tests UC6: Category highlights and associated product headlines.
 */
public class testForUC6 {

    private controller.ControllerImplementation c;

    @Before
    public void setUp() throws Exception {

        c = new controller.ControllerImplementation();

        String iniPath = "src/main/resources/config/config.ini";

        c.initializeFromIni(iniPath, "\t");
    }

    /**
     * Verifies that highlights are returned for an existing category.
     */
    @Test
    public void testForUC6_HappyDay() throws Exception {

        String energyCategory = "Energy";

        List<CategoryHighlightDTO> highlights =
                c.reportCategoryHighlights(energyCategory);

        assertNotNull(highlights);
        assertFalse(highlights.isEmpty());

        for (CategoryHighlightDTO highlight : highlights) {

            assertTrue(highlight.getYear() > 0);

            assertNotNull(highlight.getProduct());
            assertFalse(highlight.getProduct().trim().isEmpty());

            assertNotNull(highlight.getHeadline());
            assertFalse(highlight.getHeadline().trim().isEmpty());
        }
    }

    /**
     * Verifies that an unknown category returns an empty highlights list.
     */
    @Test
    public void testForUC6_RainyDay() throws Exception {

        String unknownCategory = "nonexistentCategory";

        List<CategoryHighlightDTO> highlights =
                c.reportCategoryHighlights(unknownCategory);

        assertNotNull(highlights);
        assertTrue(highlights.isEmpty());
    }
}
