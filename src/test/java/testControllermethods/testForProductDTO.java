package testControllermethods;

import static org.junit.Assert.*;
import dto.MeasurementDTO;
import dto.ProductDTO;

import java.util.Arrays;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

public class testForProductDTO {
    private ProductDTO product;
    private List<MeasurementDTO> measurements;

    @Before
    public void setUp() throws Exception {
        MeasurementDTO firstMeasurement = new MeasurementDTO(2020, "oil", 1.23);
        MeasurementDTO secondMeasurement = new MeasurementDTO(2021, "oil", 1.50);

        measurements = Arrays.asList(firstMeasurement, secondMeasurement);

        product = new ProductDTO("oil", measurements);
    }

    @Test
    public void testMeasurementsSize() {
        assertEquals(2, product.getMeasurements().size());
    }

    @Test
    public void testMeasurementsGetName() {
        assertEquals("oil", product.getName());
    }

}
