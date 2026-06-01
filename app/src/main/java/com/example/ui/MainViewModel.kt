package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class CartItemWithProduct(
    val product: Product,
    val quantity: Int,
    val size: String
)

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    private val repository = ProductRepository(db.appDao())

    // Language State: true for Amharic, false for English
    private val _isAmharic = MutableStateFlow(false)
    val isAmharic: StateFlow<Boolean> = _isAmharic.asStateFlow()

    // Search and Filter States
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow<String?>(null) // null means 'All'
    val selectedCategory: StateFlow<String?> = _selectedCategory.asStateFlow()

    // Selected product for detailed modal or overlay
    private val _selectedProduct = MutableStateFlow<Product?>(null)
    val selectedProduct: StateFlow<Product?> = _selectedProduct.asStateFlow()

    // Favorite/Wishlist state
    private val _favorites = MutableStateFlow<Set<String>>(emptySet())
    val favorites: StateFlow<Set<String>> = _favorites.asStateFlow()

    // UI state for showing Cart or Placing Order
    private val _showCartOnly = MutableStateFlow(false)
    val showCartOnly: StateFlow<Boolean> = _showCartOnly.asStateFlow()

    // Navigation/Tab state: "home", "shop", "history", "about"
    private val _currentTab = MutableStateFlow("home")
    val currentTab: StateFlow<String> = _currentTab.asStateFlow()

    // Filtered Products List
    val filteredProducts: StateFlow<List<Product>> = combine(
        _searchQuery,
        _selectedCategory,
        _isAmharic
    ) { query, category, isAmharic ->
        var list = repository.allProducts
        if (category != null) {
            list = list.filter { it.category.equals(category, ignoreCase = true) }
        }
        if (query.isNotBlank()) {
            list = list.filter {
                it.nameEn.contains(query, ignoreCase = true) ||
                it.nameAm.contains(query, ignoreCase = true) ||
                it.descriptionEn.contains(query, ignoreCase = true) ||
                it.descriptionAm.contains(query, ignoreCase = true) ||
                it.materialEn.contains(query, ignoreCase = true) ||
                it.materialAm.contains(query, ignoreCase = true)
            }
        }
        list
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = repository.allProducts
    )

    // Reactive Cart Items mapped to original product data
    val cartItems: StateFlow<List<CartItemWithProduct>> = repository.getCartItems()
        .map { list ->
            list.mapNotNull { cartItem ->
                val prod = repository.allProducts.find { it.id == cartItem.productId }
                if (prod != null) {
                    CartItemWithProduct(prod, cartItem.quantity, cartItem.size)
                } else null
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Total Price of items in Cart
    val cartTotal: StateFlow<Double> = cartItems.map { list ->
        list.sumOf { it.product.price * it.quantity }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = 0.0
    )

    // Reactive Submitted Orders list
    val orderHistory: StateFlow<List<OrderEntity>> = repository.getOrders()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun toggleLanguage() {
        _isAmharic.value = !_isAmharic.value
    }

    fun setLanguage(amharic: Boolean) {
        _isAmharic.value = amharic
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun selectCategory(category: String?) {
        _selectedCategory.value = category
    }

    fun selectProduct(product: Product?) {
        _selectedProduct.value = product
    }

    fun toggleFavorite(productId: String) {
        val current = _favorites.value.toMutableSet()
        if (current.contains(productId)) {
            current.remove(productId)
        } else {
            current.add(productId)
        }
        _favorites.value = current
    }

    fun setCurrentTab(tab: String) {
        _currentTab.value = tab
        // Reset sub pages
        _selectedProduct.value = null
    }

    fun addToCart(product: Product, quantity: Int = 1, size: String = "M") {
        viewModelScope.launch {
            repository.addToCart(product.id, quantity, size)
        }
    }

    fun removeFromCart(productId: String) {
        viewModelScope.launch {
            repository.removeFromCart(productId)
        }
    }

    fun updateCartQuantity(productId: String, quantity: Int) {
        viewModelScope.launch {
            repository.updateCartQuantity(productId, quantity)
        }
    }

    fun clearCart() {
        viewModelScope.launch {
            repository.clearCart()
        }
    }

    // Interactive order fulfillment logic
    fun submitOrder(
        customerName: String,
        phoneNumber: String,
        deliveryCity: String,
        specificAddress: String,
        notes: String,
        paymentMethod: String,
        onSuccess: (OrderEntity) -> Unit
    ) {
        val currentCart = cartItems.value
        if (currentCart.isEmpty()) return

        val summary = currentCart.joinToString(", ") {
            "${it.product.nameEn} (${it.size}) x${it.quantity}"
        }
        val total = cartTotal.value

        val newOrder = OrderEntity(
            customerName = customerName,
            phoneNumber = phoneNumber,
            deliveryCity = deliveryCity,
            specificAddress = specificAddress,
            notes = notes,
            paymentMethod = paymentMethod,
            orderSummary = summary,
            totalAmount = total
        )

        viewModelScope.launch {
            repository.createOrder(newOrder)
            repository.clearCart()
            onSuccess(newOrder)
        }
    }

    class Factory(private val application: Application) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return MainViewModel(application) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
