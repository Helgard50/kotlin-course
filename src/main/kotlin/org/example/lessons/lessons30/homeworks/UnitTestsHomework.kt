package org.example.lessons.lessons30.homeworks


class InventoryManager(private val capacity: Int) {

    private val items = mutableMapOf<String, Int>()

    fun getItemCount(itemName: String): Int {
        return items.getOrDefault(itemName, 0)
    }

    fun addItem(itemName: String, quantity: Int) {
        require(quantity > 0) {
            "Количество должно быть больше 0"
        }

        checkCapacity(quantity)

        items[itemName] = getItemCount(itemName) + quantity
    }

    fun removeItem(itemName: String, quantity: Int): Boolean {
        require(quantity > 0) {
            "Количество должно быть больше 0"
        }

        val currentQuantity = getItemCount(itemName)

        if (currentQuantity < quantity) {
            return false
        }

        items[itemName] = currentQuantity - quantity

        return true
    }

    private fun checkCapacity(itemsForAdding: Int) {
        check(capacity - items.values.sum() >= itemsForAdding) {
            "Количество инвентаря не должно превышать $capacity единиц"
        }
    }
}
