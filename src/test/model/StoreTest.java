package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class StoreTest {
    private Store store;
    private Instrument guitar;
    private Instrument piano;
    private Instrument drums;

    @BeforeEach
    void runBefore() {
        store = new Store();
        guitar = new Instrument("Fender CD", "Guitar", 1200.00);
        piano = new Instrument("Yamaha Grand", "Piano", 5000.00);
        drums = new Instrument("Pearl Export", "Drums", 800.00);
    }

     @Test
    void testConstructor() {
        assertEquals(0, store.getAvailableInstrumentCount());
        assertEquals(0, store.getSoldInstrumentCount());
    }

    @Test
    void testAddInstrument() {
        store.addInstrument(guitar);
        List<Instrument> available = store.getAvailableInstruments();
        
        assertEquals(1, available.size());
        assertEquals(guitar, available.get(0));
        assertEquals(1, store.getAvailableInstrumentCount());
        assertEquals(0, store.getSoldInstrumentCount());
    }

    @Test
    void testAddMultipleInstruments() {
        store.addInstrument(guitar);
        store.addInstrument(piano);
        store.addInstrument(drums);
        
        assertEquals(3, store.getAvailableInstrumentCount());
        List<Instrument> available = store.getAvailableInstruments();
        assertTrue(available.contains(guitar));
        assertTrue(available.contains(piano));
        assertTrue(available.contains(drums));
    }

    @Test
    void testAddDuplicateInstrument() {
        store.addInstrument(guitar);
        Instrument duplicateGuitar = new Instrument("Fender CD", "Guitar", 1300.00);
        store.addInstrument(duplicateGuitar); 
        
        assertEquals(1, store.getAvailableInstrumentCount());
        List<Instrument> available = store.getAvailableInstruments();
        assertEquals(guitar, available.get(0));
        assertEquals(1200.00, available.get(0).getPrice(), 0.001);
    }

    @Test
    void testAddNullInstrument() {
        store.addInstrument(null);
        assertEquals(0, store.getAvailableInstrumentCount());
    }

    @Test
    void testAddSoldInstrument() {
        guitar.setSold(true);
        store.addInstrument(guitar);
        assertEquals(0, store.getAvailableInstrumentCount());
    }

    @Test
    void testRemoveInstrument() {
        store.addInstrument(guitar);
        boolean removed = store.removeInstrument("Fender CD");
        
        assertTrue(removed);
        assertEquals(0, store.getAvailableInstrumentCount());
        assertEquals(1, store.getSoldInstrumentCount());
        assertTrue(guitar.isSold());
        
        List<Instrument> sold = store.getSoldInstruments();
        assertEquals(1, sold.size());
        assertEquals(guitar, sold.get(0));
    }

    @Test
    void testRemoveInstrumentCaseInsensitive() {
        store.addInstrument(guitar);
        boolean removed = store.removeInstrument("fender cd");
        
        assertTrue(removed);
        assertEquals(0, store.getAvailableInstrumentCount());
    }

    @Test
    void testRemoveNonExistentInstrument() {
        boolean removed = store.removeInstrument("Non-existent");
        assertFalse(removed);
        assertEquals(0, store.getAvailableInstrumentCount());
        assertEquals(0, store.getSoldInstrumentCount());
    }

    @Test
    void testRemoveNullInstrument() {
        boolean removed = store.removeInstrument(null);
        assertFalse(removed);
    }

    @Test
    void testRemoveAlreadySoldInstrument() {
        store.addInstrument(guitar);
        store.removeInstrument("Fender CD"); 
        boolean removedAgain = store.removeInstrument("Fender CD"); 
        
        assertFalse(removedAgain);
        assertEquals(0, store.getAvailableInstrumentCount());
        assertEquals(1, store.getSoldInstrumentCount());
    }

    @Test
    void testApplyDiscount() {
        store.addInstrument(guitar);
        boolean discounted = store.applyDiscount("Fender CD", 10);
        
        assertTrue(discounted);
        assertTrue(guitar.isDiscounted());
        assertEquals(1080.00, guitar.getPrice(), 0.001);
    }

    @Test
    void testApplyDiscountToMultipleInstruments() {
        store.addInstrument(guitar);
        store.addInstrument(piano);
        
        boolean guitarDiscounted = store.applyDiscount("Fender CD", 10);
        boolean pianoDiscounted = store.applyDiscount("Yamaha Grand", 20);
        
        assertTrue(guitarDiscounted);
        assertTrue(pianoDiscounted);
        assertEquals(1080.00, guitar.getPrice(), 0.001);
        assertEquals(4000.00, piano.getPrice(), 0.001);
    }

    @Test
    void testApplyDiscountToNonExistentInstrument() {
        boolean discounted = store.applyDiscount("Non-existent", 10);
        assertFalse(discounted);
    }

    @Test
    void testApplyDiscountToSoldInstrument() {
        store.addInstrument(guitar);
        store.removeInstrument("Fender CD"); 
        boolean discounted = store.applyDiscount("Fender CD", 10);
        
        assertFalse(discounted);
        assertEquals(1200.00, guitar.getPrice(), 0.001); 
    }

    @Test
    void testApplyInvalidDiscount() {
        store.addInstrument(guitar);
        
        // Test zero discount
        boolean discounted = store.applyDiscount("Fender CD", 0);
        assertFalse(discounted);
        assertEquals(1200.00, guitar.getPrice(), 0.001);
        
        // Test negative discount
        discounted = store.applyDiscount("Fender CD", -10);
        assertFalse(discounted);
        assertEquals(1200.00, guitar.getPrice(), 0.001);
    }

    @Test
    void testGetAvailableInstruments() {
        store.addInstrument(guitar);
        store.addInstrument(piano);
        
        List<Instrument> available = store.getAvailableInstruments();
        assertEquals(2, available.size());
        assertTrue(available.contains(guitar));
        assertTrue(available.contains(piano));
        
        // Sold instruments should not appear in available list
        store.removeInstrument("Fender CD");
        available = store.getAvailableInstruments();
        assertEquals(1, available.size());
        assertTrue(available.contains(piano));
        assertFalse(available.contains(guitar));
    }

    @Test
    void testGetAvailableInstrumentsEmptyStore() {
        List<Instrument> available = store.getAvailableInstruments();
        assertTrue(available.isEmpty());
    }

    @Test
    void testGetSoldInstruments() {
        store.addInstrument(guitar);
        store.addInstrument(piano);
        store.removeInstrument("Fender CD");
        
        List<Instrument> sold = store.getSoldInstruments();
        assertEquals(1, sold.size());
        assertEquals(guitar, sold.get(0));
        assertTrue(sold.get(0).isSold());
    }

    @Test
    void testGetSoldInstrumentsEmpty() {
        List<Instrument> sold = store.getSoldInstruments();
        assertTrue(sold.isEmpty());
    }

    @Test
    void testGetAllInstruments() {
        store.addInstrument(guitar);
        store.addInstrument(piano);
        store.removeInstrument("Fender CD");
        
        List<Instrument> all = store.getAllInstruments();
        assertEquals(2, all.size());
        assertTrue(all.contains(guitar));
        assertTrue(all.contains(piano));
    }

    @Test
    void testGetAllInstrumentsEmpty() {
        List<Instrument> all = store.getAllInstruments();
        assertTrue(all.isEmpty());
    }

    @Test
    void testFindInstrument() {
        store.addInstrument(guitar);
        store.addInstrument(piano);
        
        Instrument found = store.findInstrument("Fender CD");
        assertEquals(guitar, found);
        
        found = store.findInstrument("Yamaha Grand");
        assertEquals(piano, found);
    }

    @Test
    void testFindNonExistentInstrument() {
        Instrument found = store.findInstrument("Non-existent");
        assertNull(found);
    }

    @Test
    void testFindSoldInstrument() {
        store.addInstrument(guitar);
        store.removeInstrument("Fender CD");
        
        Instrument found = store.findInstrument("Fender CD");
        assertNull(found); // Should not find sold instruments
    }

    @Test
    void testFindInstrumentCaseInsensitive() {
        store.addInstrument(guitar);
        Instrument found = store.findInstrument("fender CD"); 
        assertEquals(guitar, found);
    }

    @Test
    void testInstrumentCounts() {
        // Initial state
        assertEquals(0, store.getAvailableInstrumentCount());
        assertEquals(0, store.getSoldInstrumentCount());
        
        // Add instruments
        store.addInstrument(guitar);
        store.addInstrument(piano);
        
        assertEquals(2, store.getAvailableInstrumentCount());
        assertEquals(0, store.getSoldInstrumentCount());
        
        // Sell one instrument
        store.removeInstrument("Fender CD");
        
        assertEquals(1, store.getAvailableInstrumentCount());
        assertEquals(1, store.getSoldInstrumentCount());
        
        // Sell another instrument
        store.removeInstrument("Yamaha Grand");
        
        assertEquals(0, store.getAvailableInstrumentCount());
        assertEquals(2, store.getSoldInstrumentCount());
    }

    @Test
    void testComplexScenario() {
        // Add multiple instruments
        store.addInstrument(guitar);
        store.addInstrument(piano);
        store.addInstrument(drums);
        
        // Apply discount to one
        store.applyDiscount("Pearl Export", 15);
        assertTrue(drums.isDiscounted());
        assertEquals(680.00, drums.getPrice(), 0.001);
        
        // Sell one instrument
        store.removeInstrument("Fender CD");
        assertTrue(guitar.isSold());
        
        // Verify counts and lists
        assertEquals(2, store.getAvailableInstrumentCount());
        assertEquals(1, store.getSoldInstrumentCount());
        
        List<Instrument> available = store.getAvailableInstruments();
        assertTrue(available.contains(piano));
        assertTrue(available.contains(drums));
        assertFalse(available.contains(guitar));
        
        List<Instrument> sold = store.getSoldInstruments();
        assertTrue(sold.contains(guitar));
        assertFalse(sold.contains(piano));
        assertFalse(sold.contains(drums));
        
        // Try to apply discount to sold instrument
        boolean discounted = store.applyDiscount("Fender CD", 10);
        assertFalse(discounted);
        assertEquals(1200.00, guitar.getPrice(), 0.001);
    }

    @Test
    public void testStoreIsolation() {
        // Test that different store instances don't interfere
        Store store1 = new Store();
        Store store2 = new Store();
        
        store1.addInstrument(guitar);
        store2.addInstrument(piano);
        
        assertEquals(1, store1.getAvailableInstrumentCount());
        assertEquals(1, store2.getAvailableInstrumentCount());
        assertEquals(0, store1.getSoldInstrumentCount());
        assertEquals(0, store2.getSoldInstrumentCount());
    }
}