package com.example;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;

class InventoryTest {

    @Test
    void addsItemAndReadsQuantity() {
        // verify that an item can be added and its quantity retrieved
        Inventory inventory = new Inventory();
        Item item = new Item("Flour", "Dry Goods", true);

        inventory.addToInventory(item, 10);

        assertEquals(1, inventory.size());
        assertEquals(10, inventory.getQuantity(item));
        assertEquals(10, inventory.getQuantityByName("flour"));
    }

    @Test
    void addingExistingItemIncreasesQuantity() {
        // adding an existing item should increase its stock
        Inventory inventory = new Inventory();
        inventory.addToInventory(new Item("Flour", "Dry Goods", true), 10);
        inventory.addToInventory(new Item("flour", "Dry Goods", true), 5);

        assertEquals(1, inventory.size());
        assertEquals(15, inventory.getQuantityByName("FLOUR"));
    }

    @Test
    void rejectsNullItemAndNegativeQuantity() {
        // invalid inventory entries should be rejected
        Inventory inventory = new Inventory();

        assertThrows(IllegalArgumentException.class,
                () -> inventory.addToInventory(null, 1));

        assertThrows(IllegalArgumentException.class,
                () -> inventory.addToInventory(
                        new Item("Flour", "Dry Goods", true), -1));
    }

    @Test
    void adjustsStockAndPreventsNegativeQuantity() {
        // stock should not become negative after an adjustment
        Inventory inventory = new Inventory();
        inventory.addToInventory(new Item("Milk", "Dairy", true), 8);

        assertTrue(inventory.adjustStock("Milk", -3));
        assertEquals(5, inventory.getQuantityByName("Milk"));

        assertFalse(inventory.adjustStock("Milk", -6));
        assertEquals(5, inventory.getQuantityByName("Milk"));

        assertFalse(inventory.adjustStock("Unknown", 2));
    }

    @Test
    void changesQuantityForExistingItem() {
        // verify that the quantity can be replaced directly
        Inventory inventory = new Inventory();
        Item item = new Item("Rice", "Dry Goods", true);
        inventory.addToInventory(item, 4);

        inventory.changeQuantity(item, 12);

        assertEquals(12, inventory.getQuantity(item));

        assertThrows(IllegalArgumentException.class,
                () -> inventory.changeQuantity(item, -1));
    }

    @Test
    void searchesByNameAndTypeWithoutCaseSensitivity() {
        // searches should work regardless of capitalization
        Inventory inventory = new Inventory();
        Item flour = new Item("Flour", "Dry Goods", true);
        Item milk = new Item("Milk", "Dairy", true);

        inventory.addToInventory(flour, 10);
        inventory.addToInventory(milk, 5);

        assertEquals(flour, inventory.searchByName(" FLOUR "));
        assertEquals(List.of(flour), inventory.searchByType("dry goods"));
        assertNull(inventory.searchByName("unknown"));
    }

    @Test
    void findsLowStockItems() {
        // items at or below the threshold should be returned
        Inventory inventory = new Inventory();
        Item flour = new Item("Flour", "Dry Goods", true);
        Item milk = new Item("Milk", "Dairy", true);

        inventory.addToInventory(flour, 10);
        inventory.addToInventory(milk, 2);

        assertEquals(List.of(milk), inventory.getLowStockItems(2));

        assertThrows(IllegalArgumentException.class,
                () -> inventory.getLowStockItems(-1));
    }

    @Test
    void observableItemQuantityStaysSynchronized() {
        // the displayed quantity should update when stock changes
        Inventory inventory = new Inventory();
        Item item = new Item("Sugar", "Dry Goods", true);
        inventory.addToInventory(item, 3);

        inventory.adjustStock("Sugar", 4);

        assertEquals(7,
                inventory.getObservableItems().get(0).getQuantity());
    }

    @Test
    void inventorySizeChangesWhenItemsAreAdded() {
        // verify inventory size follows the number of unique items
        Inventory inventory = new Inventory();

        assertEquals(0, inventory.size());
        inventory.addToInventory(new Item("Flour", "Dry Goods", true), 2);
        assertEquals(1, inventory.size());
        inventory.addToInventory(new Item("Milk", "Dairy", true), 3);
        assertEquals(2, inventory.size());
    }

    @Test
    void inventoryItemStoresPropertiesAndUpdatesQuantity() {
        // verify the inventory item wrapper exposes item properties
        Item item = new Item("Milk", "Dairy", true);
        InventoryItem inventoryItem = new InventoryItem(item, 4);

        assertSame(item, inventoryItem.getItem());
        assertEquals("Milk", inventoryItem.getName());
        assertEquals("Dairy", inventoryItem.getType());
        assertTrue(inventoryItem.isAvailable());
        assertEquals(4, inventoryItem.getQuantity());

        inventoryItem.setQuantity(9);
        assertEquals(9, inventoryItem.getQuantity());
        assertThrows(IllegalArgumentException.class,
                () -> inventoryItem.setQuantity(-1));
    }

    @Test
    void inventoryReturnsReadOnlyItemList() {
        // verify returned inventory items cannot be changed
        Inventory inventory = new Inventory();
        Item item = new Item("Flour", "Dry Goods", true);
        inventory.addToInventory(item, 2);

        assertEquals(List.of(item), inventory.getItems());
        assertThrows(UnsupportedOperationException.class,
                () -> inventory.getItems().clear());
        assertThrows(UnsupportedOperationException.class,
                () -> inventory.getObservableItems().clear());
    }

    @Test
    void inventoryImplementsInventoryOperations() {
        // verify inventory methods are available through the interface
        InventoryOperations operations = new Inventory();
        Item item = new Item("Rice", "Dry Goods", true);

        operations.addToInventory(item, 6);

        assertEquals(6, operations.getQuantity(item));
        assertEquals(6, operations.getQuantityByName("Rice"));
        assertSame(item, operations.searchByName("Rice"));
        assertEquals(List.of(item), operations.searchByType("Dry Goods"));
        assertEquals(List.of(item), operations.getLowStockItems(6));
        assertEquals(List.of(item), operations.getItems());
        assertEquals(1, operations.size());
    }
    
    @Test
	void removesItemFromInventory() {
		// verify removing an item updates inventory
		Inventory inventory = new Inventory();
		Item item = new Item("Flour", "Dry Goods", true);

		inventory.addToInventory(item, 10);

		assertTrue(inventory.removeFromInventory("Flour"));
		assertEquals(0, inventory.size());
		assertEquals(0, inventory.getQuantityByName("Flour"));
		assertTrue(inventory.getItems().isEmpty());
		assertTrue(inventory.getObservableItems().isEmpty());
	}

	@Test
	void removingMissingOrInvalidItemReturnsFalse() {
		// verify invalid removal requests are rejected
		Inventory inventory = new Inventory();
		inventory.addToInventory(new Item("Flour", "Dry Goods", true), 10);

		assertFalse(inventory.removeFromInventory("Unknown"));
		assertFalse(inventory.removeFromInventory(null));
		assertFalse(inventory.removeFromInventory(""));

		assertEquals(1, inventory.size());
	}
}
