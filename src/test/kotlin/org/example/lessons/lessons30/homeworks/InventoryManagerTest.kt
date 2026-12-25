package org.example.lessons.lessons30.homeworks


import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class InventoryManagerTest {

    @Test
    fun `getItemCount returns zero for missing item`() {
        val manager = InventoryManager(10)

        assertEquals(0, manager.getItemCount("Apple"))
    }

    @Test
    fun `getItemCount returns existing item quantity`() {
        val manager = InventoryManager(10)
        manager.addItem("Apple", 5)

        assertEquals(5, manager.getItemCount("Apple"))
    }

    @Test
    fun `addItem adds new item`() {
        val manager = InventoryManager(10)

        manager.addItem("Apple", 3)

        assertEquals(3, manager.getItemCount("Apple"))
    }

    @Test
    fun `addItem increases existing item quantity`() {
        val manager = InventoryManager(10)

        manager.addItem("Apple", 3)
        manager.addItem("Apple", 2)

        assertEquals(5, manager.getItemCount("Apple"))
    }

    @Test
    fun `addItem adds different items`() {
        val manager = InventoryManager(10)

        manager.addItem("Apple", 3)
        manager.addItem("Orange", 4)

        assertEquals(3, manager.getItemCount("Apple"))
        assertEquals(4, manager.getItemCount("Orange"))
    }

    @Test
    fun `addItem throws exception when capacity exceeded`() {
        val manager = InventoryManager(5)

        manager.addItem("Apple", 3)

        assertThrows(IllegalStateException::class.java) {
            manager.addItem("Orange", 3)
        }
    }

    @Test
    fun `addItem throws exception when adding zero quantity`() {
        val manager = InventoryManager(10)

        assertThrows(IllegalArgumentException::class.java) {
            manager.addItem("Apple", 0)
        }
    }

    @Test
    fun `addItem throws exception when adding negative quantity`() {
        val manager = InventoryManager(10)

        assertThrows(IllegalArgumentException::class.java) {
            manager.addItem("Apple", -2)
        }
    }

    @Test
    fun `removeItem returns true when item removed successfully`() {
        val manager = InventoryManager(10)
        manager.addItem("Apple", 5)

        val result = manager.removeItem("Apple", 2)

        assertTrue(result)
        assertEquals(3, manager.getItemCount("Apple"))
    }

    @Test
    fun `removeItem removes all items when quantity matches`() {
        val manager = InventoryManager(10)
        manager.addItem("Apple", 5)

        val result = manager.removeItem("Apple", 5)

        assertTrue(result)
        assertEquals(0, manager.getItemCount("Apple"))
    }

    @Test
    fun `removeItem returns false when quantity is insufficient`() {
        val manager = InventoryManager(10)
        manager.addItem("Apple", 3)

        val result = manager.removeItem("Apple", 5)

        assertFalse(result)
        assertEquals(3, manager.getItemCount("Apple"))
    }

    @Test
    fun `removeItem returns false when item does not exist`() {
        val manager = InventoryManager(10)

        val result = manager.removeItem("Apple", 2)

        assertFalse(result)
    }

    @Test
    fun `removeItem throws exception when quantity is zero`() {
        val manager = InventoryManager(10)
        manager.addItem("Apple", 5)

        assertThrows(IllegalArgumentException::class.java) {
            manager.removeItem("Apple", 0)
        }
    }

    @Test
    fun `removeItem throws exception when quantity is negative`() {
        val manager = InventoryManager(10)
        manager.addItem("Apple", 5)

        assertThrows(IllegalArgumentException::class.java) {
            manager.removeItem("Apple", -2)
        }
    }
}
