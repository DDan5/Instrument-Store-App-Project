package persistence;

import model.Instrument;

import static org.junit.jupiter.api.Assertions.*;

public class JsonTest {
    protected void checkInstrument(String expectedName, String expectedType, double expectedPrice,
                                  boolean expectedDiscounted, boolean expectedSold, Instrument instrument) {
        assertEquals(expectedName, instrument.getName());
        assertEquals(expectedType, instrument.getType());
        assertEquals(expectedPrice, instrument.getPrice(), 0.001);
        assertEquals(expectedDiscounted, instrument.isDiscounted());
        assertEquals(expectedSold, instrument.isSold());
    }
}