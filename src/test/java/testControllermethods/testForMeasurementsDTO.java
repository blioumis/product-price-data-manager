package testControllermethods;

import static org.junit.Assert.*;
import dto.MeasurementDTO;

import org.junit.Before;
import org.junit.Test;

public class testForMeasurementsDTO {
    private MeasurementDTO measurement;

    @Before
    public void setUp() throws Exception {
        measurement = new MeasurementDTO(2020, "oli", 1.23);
    }

    @Test
    public void testGetYear() {
        assertEquals(2020, measurement.getYear());
    }

    @Test
    public void testGetProductName() {
        assertEquals("oli", measurement.getProductName());
    }

}
