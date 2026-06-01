package com.example.data

import kotlinx.coroutines.flow.Flow

class ProductRepository(private val appDao: AppDao) {
    
    val allProducts: List<Product> = ProductCatalog.products

    fun getCartItems(): Flow<List<CartItemEntity>> = appDao.getCartItems()

    suspend fun addToCart(productId: String, quantity: Int, size: String = "M") {
        appDao.insertCartItem(CartItemEntity(productId, quantity, size))
    }

    suspend fun removeFromCart(productId: String) {
        appDao.deleteCartItem(productId)
    }

    suspend fun updateCartQuantity(productId: String, quantity: Int) {
        if (quantity <= 0) {
            appDao.deleteCartItem(productId)
        } else {
            appDao.updateCartItemQuantity(productId, quantity)
        }
    }

    suspend fun clearCart() = appDao.clearCart()

    fun getOrders(): Flow<List<OrderEntity>> = appDao.getOrders()

    suspend fun createOrder(order: OrderEntity): Long {
        return appDao.insertOrder(order)
    }
}
