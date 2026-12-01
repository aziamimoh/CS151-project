package com.example;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;

class InventoryIteratorTest {

    @Test
    void iteratesThroughAllItemsInOrder() {
        // verify that the iterator visits each item in order
        InventoryItem first = new InventoryItem(new Item("Flour", "Dry Goods", true), 2);
        InventoryItem second = new InventoryItem(new Item("Milk", "Dairy", true), 3);

        InventoryIterator iterator = new InventoryIteratorImpl(List.of(first, second));

        assertFalse(iterator.isDone());
        assertSame(first, iterator.first());
        assertSame(first, iterator.currentItem());
        assertSame(second, iterator.next());
        assertFalse(iterator.isDone());
        assertNull(iterator.next());
        assertTrue(iterator.isDone());
        assertNull(iterator.currentItem());
    }

    @Test
    void emptyIteratorIsDoneAndReturnsNull() {
        // an empty inventory should not return an item
        InventoryIterator iterator =
                new InventoryIteratorImpl(List.of());

        assertTrue(iterator.isDone());
        assertNull(iterator.first());
        assertNull(iterator.currentItem());
        assertNull(iterator.next());
    }
}
