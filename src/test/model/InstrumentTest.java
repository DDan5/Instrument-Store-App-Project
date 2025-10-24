package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class InstrumentTest {
    private Instrument testInstrument;

    @BeforeEach
    void runBefore() {
        testInstrument = new Instrument("Fender CD", "Guitar", 1200.00);
    }

    @Test
    void testConstructor() {
        assertEquals("Fender CD", testInstrument.getName());
        assertEquals("Guitar", testInstrument.getType());
        assertEquals(1200.00, testInstrument.getPrice(), 0.001);
        assertFalse(testInstrument.isDiscounted());
        assertFalse(testInstrument.isSold());
    }

    @Test
    void testApplyDiscount() {
        testInstrument.applyDiscount(10);
        assertTrue(testInstrument.isDiscounted());
        assertEquals(1080.00, testInstrument.getPrice(), 0.001);
    }

    @Test
    public void testApplyDiscountInvalid() {
        // Test zero discount
        testInstrument.applyDiscount(0);
        assertFalse(testInstrument.isDiscounted());
        assertEquals(1200.00, testInstrument.getPrice(), 0.001);

        // Test negative discount
        testInstrument.applyDiscount(-10);
        assertFalse(testInstrument.isDiscounted());
        assertEquals(1200.00, testInstrument.getPrice(), 0.001);

        // Test discount over 100%
        testInstrument.applyDiscount(150);
        assertEquals(1200.00, testInstrument.getPrice(), 0.001);
    }

    @Test
    public void testApplyDiscountToSoldInstrument() {
        testInstrument.setSold(true);
        testInstrument.applyDiscount(10);
        assertFalse(testInstrument.isDiscounted());
        assertEquals(1200.00, testInstrument.getPrice(), 0.001);
    }

    @Test
    public void testSetSold() {
        testInstrument.setSold(true);
        assertTrue(testInstrument.isSold());

        testInstrument.setSold(false);
        assertFalse(testInstrument.isSold());
    }

    @Test
    public void testSetDiscounted() {
        testInstrument.setDiscounted(true);
        assertTrue(testInstrument.isDiscounted());

        testInstrument.setDiscounted(false);
        assertFalse(testInstrument.isDiscounted());
    }

    @Test
    public void testToString() {
        String result = testInstrument.toString();
        assertTrue(result.contains("Fender CD"));
        assertTrue(result.contains("Guitar"));
        assertTrue(result.contains("1200.00"));
        assertTrue(result.contains("Available"));

        // Test with discount
        testInstrument.applyDiscount(10);
        result = testInstrument.toString();
        assertTrue(result.contains("DISCOUNTED"));

        // Test when sold
        testInstrument.setSold(true);
        result = testInstrument.toString();
        assertTrue(result.contains("SOLD"));
    }

    @Test
    public void testEquals() {
        Instrument sameInstrument = new Instrument("Fender CD", "Guitar", 1200.00);
        Instrument differentName = new Instrument("Gibson Les Paul", "Guitar", 1200.00);
        Instrument differentType = new Instrument("Fender CD", "Electric Guitar", 1200.00);
        Instrument differentPrice = new Instrument("Fender CD", "Guitar", 1000.00);

        // Test equality with same name and type
        assertTrue(testInstrument.equals(sameInstrument));
        assertTrue(sameInstrument.equals(testInstrument));

        // Test inequality with different name
        assertFalse(testInstrument.equals(differentName));

        // Test inequality with different type
        assertFalse(testInstrument.equals(differentType));

        // Test equality ignores price
        assertTrue(testInstrument.equals(differentPrice));

        // Test null
        assertFalse(testInstrument.equals(null));
        
        // Test same object reference
        assertTrue(testInstrument.equals(testInstrument));

        // Test different class
        assertFalse(testInstrument.equals("Not an instrument"));
    }

    @Test
    public void testMultipleDiscounts() {
        testInstrument.applyDiscount(10);
        assertEquals(1080.00, testInstrument.getPrice(), 0.001);

        // Apply another discount - should work
        testInstrument.applyDiscount(10);
        assertEquals(972.00, testInstrument.getPrice(), 0.001);
        assertTrue(testInstrument.isDiscounted());
    }
}
