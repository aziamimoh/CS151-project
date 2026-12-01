package com.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ItemTest {

    @Test
    void createsItemWithGivenAttributes() {
        // verify item information is stored
        Item item = new Item("Tomato", "Vegetable", true);

        assertEquals("Tomato", item.getName());
        assertEquals("Vegetable", item.getType());
        assertTrue(item.isAvailable());
    }

    @Test
    void updatesItemTypeAndAvailability() {
        // verify editable item information can be updated
        Item item = new Item("Tomato", "Vegetable", true);

        item.setType("Produce");
        item.setAvailable(false);

        assertEquals("Produce", item.getType());
        assertFalse(item.isAvailable());
        assertEquals("Tomato", item.getName());
    }

    @Test
    void comparesItemsByName() {
        // item equality is based on the name
        Item first = new Item("Tomato", "Vegetable", true);
        Item sameName = new Item("tomato", "Produce", false);
        Item differentName = new Item("Potato", "Vegetable", true);

        assertEquals(first, sameName);
        assertNotEquals(first, differentName);
        assertEquals(first.hashCode(), sameName.hashCode());
    }

    @Test
    void getsItemName() {
        // verify the item name is returned
        Item item = new Item("Tomato", "Vegetable", true);

        assertEquals("Tomato", item.getName());
    }

    @Test
    void returnsItemStringRepresentation() {
        // verify the string includes the item information
        Item item = new Item("Tomato", "Vegetable", true);

        assertEquals(item.getItem(), item.toString());
        assertTrue(item.toString().contains("Tomato"));
        assertTrue(item.toString().contains("Vegetable"));
        assertTrue(item.toString().contains("true"));
    }

    @Test
    void implementsItemTypeInterface() {
        // verify item can be used through its interface
        Item item = new Item("Tomato", "Vegetable", true);
        ItemType itemType = item;

        assertEquals("Tomato", itemType.getName());
        assertEquals("Vegetable", itemType.getType());
        assertTrue(itemType.isAvailable());

        itemType.setType("Produce");
        itemType.setAvailable(false);

        assertEquals("Produce", itemType.getType());
        assertFalse(itemType.isAvailable());
    }

    @Test
    void rejectsBlankItemNameAndUsesDefaultType() {
        // verify invalid names and default types
        assertThrows(IllegalArgumentException.class,
                () -> new Item(" ", "Vegetable", true));

        Item item = new Item("Tomato", " ", true);
        assertEquals("General", item.getType());
    }
}
