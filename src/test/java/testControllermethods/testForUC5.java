package testControllermethods;

import java.util.List;
import dto.ProductHighlightDTO;
import dto.ProductDTO;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

/**
 * Tests UC5: Product highlights and associated headlines.
 */
public class testForUC5 {

    private controller.ControllerImplementation c;

    @Before
    public void setUp() throws Exception {

        c = new controller.ControllerImplementation();

        String iniPath = "src/main/resources/config/config.ini";

        c.initializeFromIni(iniPath, "\t");
    }

    /**
     * Verifies that highlights can be retrieved for a product
     * that appears in the Top-10.
     */
    @Test
    public void testForUC5_HappyDay() throws Exception {

        List<ProductDTO> allProducts = c.listProducts();

        assertNotNull(allProducts);
        assertFalse(allProducts.isEmpty());

        ProductDTO chosenProduct = null;
        List<ProductHighlightDTO> highlights = null;

        // Find a product with at least one Top-10 appearance.
        for (ProductDTO product : allProducts) {

            List<ProductHighlightDTO> productHighlights = c.reportProductHighlights(product.getName());

            if (productHighlights != null && !productHighlights.isEmpty()) {
                chosenProduct = product;
                highlights = productHighlights;
                break;
            }
        }

        assertNotNull(chosenProduct);
        assertNotNull(highlights);
        assertFalse(highlights.isEmpty());

        for (ProductHighlightDTO highlight : highlights) {

            assertTrue(highlight.getYear() > 0);
            assertNotNull(highlight.getHeadline());
        }
    }

    /**
     * Verifies that an unknown product returns an empty highlights list.
     */
    @Test
    public void testForUC5_RainyDay() throws Exception {

        String unknownProduct = "nonexistentProduct";

        List<ProductHighlightDTO> highlights =
                c.reportProductHighlights(unknownProduct);

        assertNotNull(highlights);
        assertTrue(highlights.isEmpty());
    }
}
