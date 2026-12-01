package testControllermethods;

import static org.junit.Assert.*;
import dto.YearDTO;
import dto.MeasurementDTO;
import java.util.List;
import java.util.Arrays;

import org.junit.Before;
import org.junit.Test;

public class testForYearDTO {
    private YearDTO year;
    private List<MeasurementDTO> measurements;
    private List<String> top10Aliases;
    private List<String> top10Headlines;

    @Before
    public void setUp() throws Exception {
        MeasurementDTO firstMeasurement = new MeasurementDTO(2020, "oli", 1.23);
        MeasurementDTO secondMeasurement = new MeasurementDTO(2020, "Cocoa", 0.80);
        measurements = Arrays.asList(firstMeasurement, secondMeasurement);

        top10Aliases = Arrays.asList("oil", "Cocoa");

        top10Headlines = Arrays.asList("oil price changes", "Cocoa price changes");

        year = new YearDTO(2020, measurements, top10Aliases, top10Headlines);
    }

    @Test
    public void testGetYear() {
        assertEquals(2020, year.getYear());
    }

    @Test
    public void testMeasurementsStored() {
        assertEquals(2, year.getMeasurements().size());
    }

    @Test
    public void testTop10HeadlinesStored() {
        assertEquals(top10Headlines, year.getTop10Headlines());
    }

    @Test
    public void testTop10AliasesStored() {
        assertEquals(top10Aliases, year.getTop10Aliases());
    }

}
