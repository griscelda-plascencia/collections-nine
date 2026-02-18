package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.*;
import java.util.function.Predicate;

import static org.junit.jupiter.api.Assertions.*;

public class NewPostOfficeTests {
    private NewPostOfficeStorageImpl storage;
    private Box box1, box2, box3;

    @BeforeEach
    void setUp() {
        storage = new NewPostOfficeStorageImpl();
        box1 = new Box("Alice", "Bob", 2.5, 10.0, new BigDecimal("15.00"), "Kyiv", 1);
        box2 = new Box("Carol", "Dave", 5.0, 20.0, new BigDecimal("25.00"), "Lviv", 2);
        box3 = new Box("Eve", "Frank", 7.5, 30.0, new BigDecimal("35.00"), "Odesa", 3);
    }

    @Test
    void testAcceptBox() {
        assertTrue(storage.acceptBox(box1));
    }

    @Test
    void testAcceptAllBoxes() {
        List<Box> boxes = Arrays.asList(box1, box2);
        assertTrue(storage.acceptAllBoxes(boxes));
    }

    @Test
    void testCarryOutBoxesCollection() {
        storage.acceptAllBoxes(Arrays.asList(box1, box2, box3));
        List<Box> toRemove = Arrays.asList(box1, box2);
        assertTrue(storage.carryOutBoxes(toRemove));
    }

    @Test
    void testCarryOutBoxesPredicate() {
        storage.acceptAllBoxes(Arrays.asList(box1, box2, box3));
        Predicate<Box> weightLessThan6 = b -> b.weight < 6.0;
        List<Box> removed = storage.carryOutBoxes(weightLessThan6);
        assertEquals(2, removed.size());
        assertTrue(removed.contains(box1));
        assertTrue(removed.contains(box2));
    }

    @Test
    void testGetAllWeightLessThan() {
        storage.acceptAllBoxes(Arrays.asList(box1, box2, box3));
        List<Box> result = storage.getAllWeightLessThan(6.0);
        assertEquals(2, result.size());
        assertTrue(result.contains(box1));
        assertTrue(result.contains(box2));
    }

    @Test
    void testGetAllCostGreaterThan() {
        storage.acceptAllBoxes(Arrays.asList(box1, box2, box3));
        List<Box> result = storage.getAllCostGreaterThan(new BigDecimal("20.00"));
        assertEquals(2, result.size());
        assertTrue(result.contains(box2));
        assertTrue(result.contains(box3));
    }

    @Test
    void testGetAllVolumeGreaterOrEqual() {
        storage.acceptAllBoxes(Arrays.asList(box1, box2, box3));
        List<Box> result = storage.getAllVolumeGreaterOrEqual(20.0);
        assertEquals(2, result.size());
        assertTrue(result.contains(box2));
        assertTrue(result.contains(box3));
    }

    @Test
    void testSearchBoxes() {
        storage.acceptAllBoxes(Arrays.asList(box1, box2, box3));
        Predicate<Box> cityIsKyiv = b -> "Kyiv".equals(b.city);
        List<Box> result = storage.searchBoxes(cityIsKyiv);
        assertEquals(1, result.size());
        assertTrue(result.contains(box1));
    }

    @Test
    void testUpdateOfficeNumber() {
        storage.acceptAllBoxes(Arrays.asList(box1, box2, box3));
        Predicate<Box> recipientIsFrank = b -> "Frank".equals(b.recipient);
        storage.updateOfficeNumber(recipientIsFrank, 99);
        assertEquals(99, box3.office);
    }
}
