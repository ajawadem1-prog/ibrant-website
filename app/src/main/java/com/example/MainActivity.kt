package com.example

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.data.*
import com.example.ui.CartItemWithProduct
import com.example.ui.MainViewModel
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.AccentGold
import com.example.ui.theme.IceBlue
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.LightAccentBlue
import com.example.ui.theme.SoftNavy

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val viewModel: MainViewModel = viewModel(
                    factory = MainViewModel.Factory(application)
                )
                EcommerceApp(viewModel)
            }
        }
    }
}

// Global Localization helper
object Translation {
    private val en = mapOf(
        "app_title" to "Amina Bonda",
        "app_subtitle" to "አሚና ቦንዳ | Moyale Luxury Import",
        "slogan" to "Quality Fashion at Affordable Prices with Fast Delivery",
        "slogan_am" to "ጥራት ያለው ፋሽን በተመጣጣኝ ዋጋ እና ፈጣን ዴሊቨሪ",
        "home" to "Home",
        "shop" to "Shop",
        "cart" to "Cart",
        "history" to "Orders",
        "about" to "About Us",
        "search_hint" to "Search clothes, shoes, bags...",
        "categories_title" to "Categories",
        "featured_products" to "Featured Products",
        "add_to_cart" to "Add to Cart",
        "order_now" to "Order Request",
        "buy_now" to "Instantly Buy",
        "currency" to "ETB",
        "empty_cart" to "Your cart is empty!",
        "item_added" to "Added to Cart!",
        "order_details" to "Order Details",
        "cart_summary" to "Cart Summary",
        "total" to "Total Amount",
        "subtotal" to "Subtotal",
        "fill_form" to "Customer Delivery Form",
        "customer_name" to "Full Name",
        "phone_number" to "Phone Number (e.g., 0970696267)",
        "city" to "City",
        "specific_address" to "Specific Address (e.g. Bole Subcity, Woreda 3)",
        "notes" to "Additional Notes (Size/Colors)",
        "payment_method" to "Payment Method",
        "place_order" to "Submit & Confirm Order",
        "order_on_whatsapp" to "Place Order via WhatsApp",
        "order_on_telegram" to "Place Order via Telegram",
        "delivery_info_title" to "Delivery Service Information",
        "delivery_info_body" to "We offer exceptionally fast and reliable delivery to Addis Ababa and all major Ethiopian cities. Direct imports via Moyale terminal ensure premium luxury quality.",
        "addis_ababa_delivery" to "Addis Ababa: Fast Delivery (1 - 2 Days) - Cash on Delivery supported",
        "regional_delivery" to "Major Cities: Speed Delivery (2 - 3 Days via transport/post)",
        "how_to_order_title" to "How Our Direct Ordering Works",
        "how_to_order_1" to "1. Select your favorite imported clothes, shoes, or bags.",
        "how_to_order_2" to "2. Click 'Add to Cart' or fill the interactive form.",
        "how_to_order_3" to "3. Instantly submit to save locally and chat direct on WhatsApp/Telegram!",
        "contact_us" to "Contact & Support",
        "call_direct" to "Call Phone Support",
        "about_story" to "Amina Bonda (አሚና ቦንዳ) is a premium fashion importer specializing in high-quality clothing, elegant footwear, and top-tier handbags transported directly through the Moyale border. We bridge the gap between world-class apparel hubs and style-conscious buyers across Addis Ababa and other major Ethiopian communities by ensuring quality first.",
        "slogan_foot" to "Quality Fashion at Affordable Prices with Fast Delivery",
        "address_label" to "Import Center: Moyale Transit, Ethiopia / Addis Ababa Hub",
        "success_order" to "Order submitted successfully! Let's complete on chat.",
        "no_orders_yet" to "No orders submitted yet. Start shopping!",
        "all" to "All Items",
        "size" to "Size",
        "material" to "Material",
        "whatsapp_button" to "WhatsApp Support",
        "telegram_button" to "Telegram Support"
    )

    private val am = mapOf(
        "app_title" to "አሚና ቦንዳ",
        "app_subtitle" to "አሚና ቦንዳ | ከሞያሌ የገቡ ምርጥ አልባሳት",
        "slogan" to "ጥራት ያለው ፋሽን በተመጣጣኝ ዋጋ እና ፈጣን ዴሊቨሪ",
        "slogan_am" to "ጥራት ያለው ፋሽን በተመጣጣኝ ዋጋ እና ፈጣን ዴሊቨሪ",
        "home" to "ዋና ገጽ",
        "shop" to "ማከማቻ",
        "cart" to "ካርት",
        "history" to "ትዕዛዞች",
        "about" to "ስለ እኛ",
        "search_hint" to "ልብሶች ፣ ጫማዎች ፣ ቦርሳዎች ይፈልጉ...",
        "categories_title" to "ምድቦች",
        "featured_products" to "ተለይተው የቀረቡ ምርቶች",
        "add_to_cart" to "ወደ ካርት አስገባ",
        "order_now" to "አሁኑኑ ይዘዙ",
        "buy_now" to "በቀጥታ ይግዙ",
        "currency" to "ብር",
        "empty_cart" to "የእርስዎ ካርት ባዶ ነው!",
        "item_added" to "ወደ ካርት ገብቷል!",
        "order_details" to "የትዕዛዝ ዝርዝሮች",
        "cart_summary" to "የካርት ማጠቃለያ",
        "total" to "አጠቃላይ ክፍያ",
        "subtotal" to "ንዑስ ድምር",
        "fill_form" to "የደንበኛ ማድረሻ ቅጽ",
        "customer_name" to "ሙሉ ስም",
        "phone_number" to "የስልክ ቁጥር (ለምሳሌ 0970696267)",
        "city" to "ከተማ",
        "specific_address" to "የመኖሪያ አድራሻ (ለምሳሌ ቦሌ ክፍለ ከተማ ፣ ወረዳ 3)",
        "notes" to "ተጨማሪ ዝርዝር ማስታወሻዎች (መጠን / ቀለሞች)",
        "payment_method" to "የክፍያ አማራጭ",
        "place_order" to "ትዕዛዙን አረጋግጥ",
        "order_on_whatsapp" to "በዋትስአፕ (WhatsApp) እዘዝ",
        "order_on_telegram" to "በቴሌግራም (Telegram) እዘዝ",
        "delivery_info_title" to "የዴሊቨሪ አገልግሎት መረጃ",
        "delivery_info_body" to "ለአዲስ አበባ እና ለሁሉም ዋና ዋና የኢትዮጵያ ከተሞች ፈጣን እና አስተማማኝ የትራንስፖርት ዴሊቨሪ እናቀርባለን። በሞያሌ መስመር በኩል የሚገቡ ብራንድ አልባሳት ጥራቱን የጠበቀ ውበት ያረጋግጣሉ።",
        "addis_ababa_delivery" to "አዲስ አበባ፦ ፈጣን ዴሊቨሪ (1 - 2 ቀናት) - እጅ በእጅ ክፍያ ይቻላል",
        "regional_delivery" to "ዋና ከተሞች፦ የፍጥነት ዴሊቨሪ (ከ 2 - 3 ቀናት በፓስታ ወይም በትራንስፖርት)",
        "how_to_order_title" to "የቀጥታ ማዘዣ ዘዴዎች",
        "how_to_order_1" to "1. የሚወዱትን የሞያሌ ልብስ፣ ጫማ ወይም ቦርሳ ይምረጡ።",
        "how_to_order_2" to "2. 'ወደ ካርት አስገባ' የሚለውን ይጫኑ ወይም ቅጹን ይሙሉ::",
        "how_to_order_3" to "3. ትዕዛዝዎን በመጫን በዋትስአፕ ወይም በቴሌግራም በቀጥታ ያጠናቁ!",
        "contact_us" to "ግንኙነት እና እገዛ",
        "call_direct" to "በቀጥታ በስልክ ይደውሉ",
        "about_story" to "አሚና ቦንዳ (Amina Bonda) በሞያሌ ድንበር በኩል የሚገቡ ከፍተኛ ጥራት ያላቸውን አልባሳት፣ ጫማዎች እና ዘመናዊ የእጅ ቦርሳዎችን የሚያስመጣ ታማኝ ድርጅት ነው። በአዲስ አበባ እና በሌሎች ዋና ዋና የሀገሪቱ ከተሞች ላሉ ተፈላጊዎች ተስማሚ ዋጋና ፈጣን ማድረሻን በማጠናከር ጥራት ያለው ፋሽንን ተደራሽ እናደርጋለን።",
        "slogan_foot" to "ጥራት ያለው ፋሽን በተመጣጣኝ ዋጋ እና ፈጣን ዴሊቨሪ",
        "address_label" to "ዋና ማዕከል፦ የሞያሌ ትራንዚት፣ ኢትዮጵያ / አዲስ አበባ ቅርንጫፍ",
        "success_order" to "ትዕዛዝዎ በተሳካ ሁኔታ ተመዝግቧል! በቻት ያጠናቁ።",
        "no_orders_yet" to "እስካሁን ምንም ትዕዛዝ አልተመዘገበም። መግዛት ይጀምሩ!",
        "all" to "ሁሉንም",
        "size" to "መጠን",
        "material" to "ቁሳቁስ",
        "whatsapp_button" to "የዋትስአፕ እርዳታ",
        "telegram_button" to "የቴሌግራም እርዳታ"
    )

    fun get(key: String, isAmharic: Boolean): String {
        return if (isAmharic) {
            am[key] ?: en[key] ?: key
        } else {
            en[key] ?: key
        }
    }
}

// Launches external messaging or support intent
fun launchIntent(context: Context, url: String) {
    try {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    } catch (e: Exception) {
        Toast.makeText(context, "Could not open target application. URL: $url", Toast.LENGTH_LONG).show()
    }
}

fun launchCallIntent(context: Context, phoneNumber: String) {
    try {
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phoneNumber")).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    } catch (e: Exception) {
        Toast.makeText(context, "Could not open dialer.", Toast.LENGTH_SHORT).show()
    }
}

@Composable
fun EcommerceApp(viewModel: MainViewModel) {
    val isAmharic by viewModel.isAmharic.collectAsStateWithLifecycle()
    val currentTab by viewModel.currentTab.collectAsStateWithLifecycle()
    val selectedProduct by viewModel.selectedProduct.collectAsStateWithLifecycle()

    Scaffold(
        bottomBar = {
            if (selectedProduct == null) {
                AppBottomNavigationBar(
                    currentTab = currentTab,
                    onTabSelected = { viewModel.setCurrentTab(it) },
                    isAmharic = isAmharic
                )
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Animate tab switches
            AnimatedContent(
                targetState = currentTab,
                transitionSpec = {
                    fadeIn(animationSpec = tween(220)) togetherWith fadeOut(animationSpec = tween(180))
                },
                label = "tabTransition"
            ) { tab ->
                when (tab) {
                    "home" -> HomeScreen(viewModel, isAmharic)
                    "shop" -> ShopScreen(viewModel, isAmharic)
                    "cart" -> CartScreen(viewModel, isAmharic)
                    "history" -> OrderHistoryScreen(viewModel, isAmharic)
                    "about" -> AboutScreen(viewModel, isAmharic)
                }
            }

            // High-fidelity absolute Product Details Overlay
            AnimatedVisibility(
                visible = selectedProduct != null,
                enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
                exit = slideOutVertically(targetOffsetY = { it }) + fadeOut(),
                modifier = Modifier.fillMaxSize()
            ) {
                selectedProduct?.let { product ->
                    ProductDetailsScreen(
                        product = product,
                        isAmharic = isAmharic,
                        onBack = { viewModel.selectProduct(null) },
                        onAddToCart = { size ->
                            viewModel.addToCart(product, size = size)
                            Toast.makeText(
                                viewModel.getApplication(),
                                Translation.get("item_added", isAmharic),
                                Toast.LENGTH_SHORT
                            ).show()
                        },
                        onOrderInstantly = { size ->
                            viewModel.addToCart(product, size = size)
                            viewModel.setCurrentTab("cart")
                            viewModel.selectProduct(null)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun AppBottomNavigationBar(
    currentTab: String,
    onTabSelected: (String) -> Unit,
    isAmharic: Boolean
) {
    NavigationBar(
        containerColor = SoftNavy,
        tonalElevation = 8.dp,
        modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)
    ) {
        NavigationBarItem(
            selected = currentTab == "home",
            onClick = { onTabSelected("home") },
            icon = { Icon(Icons.Filled.Home, contentDescription = "Home") },
            label = { Text(Translation.get("home", isAmharic), fontSize = 11.sp, fontWeight = FontWeight.Bold) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = AccentGold,
                selectedTextColor = AccentGold,
                indicatorColor = DeepNavy,
                unselectedIconColor = Color.White.copy(alpha = 0.6f),
                unselectedTextColor = Color.White.copy(alpha = 0.6f)
            ),
            modifier = Modifier.testTag("nav_home_tab")
        )
        NavigationBarItem(
            selected = currentTab == "shop",
            onClick = { onTabSelected("shop") },
            icon = { Icon(Icons.Filled.Storefront, contentDescription = "Shop") },
            label = { Text(Translation.get("shop", isAmharic), fontSize = 11.sp, fontWeight = FontWeight.Bold) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = AccentGold,
                selectedTextColor = AccentGold,
                indicatorColor = DeepNavy,
                unselectedIconColor = Color.White.copy(alpha = 0.6f),
                unselectedTextColor = Color.White.copy(alpha = 0.6f)
            ),
            modifier = Modifier.testTag("nav_shop_tab")
        )
        NavigationBarItem(
            selected = currentTab == "cart",
            onClick = { onTabSelected("cart") },
            icon = { Icon(Icons.Filled.ShoppingCart, contentDescription = "Cart") },
            label = { Text(Translation.get("cart", isAmharic), fontSize = 11.sp, fontWeight = FontWeight.Bold) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = AccentGold,
                selectedTextColor = AccentGold,
                indicatorColor = DeepNavy,
                unselectedIconColor = Color.White.copy(alpha = 0.6f),
                unselectedTextColor = Color.White.copy(alpha = 0.6f)
            ),
            modifier = Modifier.testTag("nav_cart_tab")
        )
        NavigationBarItem(
            selected = currentTab == "history",
            onClick = { onTabSelected("history") },
            icon = { Icon(Icons.Filled.ListAlt, contentDescription = "Orders") },
            label = { Text(Translation.get("history", isAmharic), fontSize = 11.sp, fontWeight = FontWeight.Bold) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = AccentGold,
                selectedTextColor = AccentGold,
                indicatorColor = DeepNavy,
                unselectedIconColor = Color.White.copy(alpha = 0.6f),
                unselectedTextColor = Color.White.copy(alpha = 0.6f)
            ),
            modifier = Modifier.testTag("nav_history_tab")
        )
        NavigationBarItem(
            selected = currentTab == "about",
            onClick = { onTabSelected("about") },
            icon = { Icon(Icons.Filled.Info, contentDescription = "About") },
            label = { Text(Translation.get("about", isAmharic), fontSize = 11.sp, fontWeight = FontWeight.Bold) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = AccentGold,
                selectedTextColor = AccentGold,
                indicatorColor = DeepNavy,
                unselectedIconColor = Color.White.copy(alpha = 0.6f),
                unselectedTextColor = Color.White.copy(alpha = 0.6f)
            ),
            modifier = Modifier.testTag("nav_about_tab")
        )
    }
}

@Composable
fun HeaderMainSection(
    title: String,
    subtitle: String,
    slogan: String,
    isAmharic: Boolean,
    onLanguageToggle: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = SoftNavy),
        elevation = CardDefaults.cardElevation(10.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .drawBehind {
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(AccentGold.copy(alpha = 0.15f), Color.Transparent),
                            center = Offset(size.width * 0.8f, size.height * 0.2f),
                            radius = size.minDimension * 0.5f
                        )
                    )
                }
                .padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = AccentGold,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.8f),
                        fontWeight = FontWeight.Bold
                    )
                }
                // Interactive Language Switch Button
                Button(
                    onClick = onLanguageToggle,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AccentGold,
                        contentColor = DeepNavy
                    ),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                    modifier = Modifier.testTag("lang_toggle_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Language,
                        contentDescription = "Language",
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isAmharic) "English" else "አማርኛ",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(color = Color.White.copy(alpha = 0.15f))
            Spacer(modifier = Modifier.height(12.dp))

            // Traditional gold Ethiopian line icon / design
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Card(
                    shape = CircleShape,
                    colors = CardDefaults.cardColors(containerColor = AccentGold),
                    modifier = Modifier.size(8.dp)
                ) {}
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = slogan,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold,
                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                )
            }
        }
    }
}

@Composable
fun HomeScreen(viewModel: MainViewModel, isAmharic: Boolean) {
    val items by viewModel.filteredProducts.collectAsStateWithLifecycle()
    val favorites by viewModel.favorites.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        // Main Brand Header
        item {
            HeaderMainSection(
                title = Translation.get("app_title", isAmharic),
                subtitle = Translation.get("app_subtitle", isAmharic),
                slogan = if (isAmharic) Translation.get("slogan_am", isAmharic) else Translation.get("slogan", isAmharic),
                isAmharic = isAmharic,
                onLanguageToggle = { viewModel.toggleLanguage() }
            )
        }

        // Beautiful Interactive Fashion Banner Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    AsyncImage(
                        model = "https://images.unsplash.com/photo-1490481651871-ab68de25d43d?w=1000&auto=format&fit=crop",
                        contentDescription = "Fashion imported from Moyale",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    // Gradient overlay for readability
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.85f)),
                                    startY = 50f
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(16.dp)
                    ) {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = AccentGold),
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier.padding(bottom = 6.dp)
                        ) {
                            Text(
                                "MOYALE DIRECT IMPORT",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Black,
                                color = DeepNavy,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                        Text(
                            text = if (isAmharic) "አዲስ የደረሱ ማራኪ የፋሽን ልብሶች" else "New Season Italian & Saudi Imports",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isAmharic) "በቀጥታ ከሞያሌ ድንበር የመጡ ጥራት ያላቸው" else "Premium luxury clothes, bags, and shoes arriving daily",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.75f)
                        )
                    }
                }
            }
        }

        // Slogan and Category quick jump
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 18.dp)
            ) {
                Text(
                    text = Translation.get("categories_title", isAmharic),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(10.dp))
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val categoryKeys = ProductCatalog.categories
                    val categoryNames = if (isAmharic) ProductCatalog.categoriesAm else ProductCatalog.categories
                    items(categoryKeys.size) { index ->
                        val catKey = categoryKeys[index]
                        val catLabel = categoryNames[index]
                        FilterChip(
                            selected = false,
                            onClick = {
                                viewModel.selectCategory(catKey)
                                viewModel.setCurrentTab("shop")
                            },
                            label = { Text(catLabel, fontWeight = FontWeight.Bold, fontSize = 12.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                containerColor = SoftNavy,
                                labelColor = Color.White
                            ),
                            shape = RoundedCornerShape(12.dp)
                        )
                    }
                }
            }
        }

        // Fast Quick Delivery service prompt banner
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = AccentGold.copy(alpha = 0.08f)),
                border = BorderStroke(1.dp, AccentGold.copy(alpha = 0.3f))
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(AccentGold.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.LocalShipping,
                            contentDescription = "Delivery",
                            tint = AccentGold
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isAmharic) "አስቸኳይ ዴሊቨሪ ማድረሻ" else "Super Fast Delivery Active",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = AccentGold
                        )
                        Text(
                            text = if (isAmharic) "አዲስ አበባ እና ዋና የሀገሪቱ ከተሞች ፈጣን ማድረሻ" else "Same-day delivery to Addis Ababa & 2-3 days major cities",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f)
                        )
                    }
                }
            }
        }

        // Featured Products Header
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = Translation.get("featured_products", isAmharic),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                TextButton(
                    onClick = {
                        viewModel.selectCategory(null)
                        viewModel.setCurrentTab("shop")
                    }
                ) {
                    Text(
                        text = if (isAmharic) "ሁሉንም እይ >" else "See All >",
                        color = AccentGold,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // Grid-like listing but inside LazyColumn for smooth nesting
        val featuredList = items.take(4)
        items(featuredList.chunked(2)) { pair ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                pair.forEach { product ->
                    Box(modifier = Modifier.weight(1f)) {
                        ProductCard(
                            product = product,
                            isAmharic = isAmharic,
                            isFavorite = favorites.contains(product.id),
                            onProductClick = { viewModel.selectProduct(product) },
                            onFavoriteClick = { viewModel.toggleFavorite(product.id) }
                        )
                    }
                }
                if (pair.size < 2) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }

        // WhatsApp Ordering & Telegram Info Quick Launch Buttons
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(SoftNavy)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = if (isAmharic) "በቀጥታ ያነጋግሩን" else "Need Immediate Help?",
                    fontWeight = FontWeight.Bold,
                    color = AccentGold,
                    fontSize = 16.sp,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (isAmharic) "በስልክ፣ በዋትስአፕ ወይም በቴሌግራም አሁኑኑ ማዘዝ ይችላሉ" else "Place orders directly through modern social chats",
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 12.sp,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = { launchIntent(context, "https://wa.me/251970696267") },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF25D366)),
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp)
                            .testTag("whatsapp_support_btn"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Filled.Chat, contentDescription = "WhatsApp", tint = Color.White)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("WhatsApp", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                    Button(
                        onClick = { launchIntent(context, "https://t.me/+251970696267") },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0088CC)),
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp)
                            .testTag("telegram_support_btn"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Filled.Send, contentDescription = "Telegram", tint = Color.White)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Telegram", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun ProductCard(
    product: Product,
    isAmharic: Boolean,
    isFavorite: Boolean,
    onProductClick: () -> Unit,
    onFavoriteClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .padding(6.dp)
            .fillMaxWidth()
            .clickable { onProductClick() }
            .testTag("product_card_${product.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = SoftNavy),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
            ) {
                AsyncImage(
                    model = product.imageUrl,
                    contentDescription = product.nameEn,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                // Favorite indicator badge
                IconButton(
                    onClick = onFavoriteClick,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(6.dp)
                        .background(Color.Black.copy(alpha = 0.4f), shape = CircleShape)
                        .size(32.dp)
                ) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                        contentDescription = "Favorite",
                        tint = if (isFavorite) Color.Red else Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                }
                // Category Tag
                Card(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(8.dp),
                    shape = RoundedCornerShape(6.dp),
                    colors = CardDefaults.cardColors(containerColor = DeepNavy.copy(alpha = 0.8f))
                ) {
                    Text(
                        text = if (isAmharic) {
                            val catIdx = ProductCatalog.categories.indexOf(product.category)
                            if (catIdx != -1) ProductCatalog.categoriesAm[catIdx] else product.category
                        } else product.category,
                        color = AccentGold,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }
            Column(modifier = Modifier.padding(10.dp)) {
                Text(
                    text = if (isAmharic) product.nameAm else product.nameEn,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${product.price.toInt()} ${Translation.get("currency", isAmharic)}",
                        style = MaterialTheme.typography.titleMedium,
                        color = AccentGold,
                        fontWeight = FontWeight.Bold
                    )
                    Icon(
                        imageVector = Icons.Filled.ArrowForward,
                        contentDescription = "Details",
                        tint = AccentGold.copy(alpha = 0.8f),
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun ShopScreen(viewModel: MainViewModel, isAmharic: Boolean) {
    val items by viewModel.filteredProducts.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
    val favorites by viewModel.favorites.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()

    Column(modifier = Modifier.fillMaxSize()) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = SoftNavy),
            shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                // Search Field
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { viewModel.updateSearchQuery(it) },
                    placeholder = { Text(Translation.get("search_hint", isAmharic), color = Color.White.copy(alpha = 0.5f)) },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = "Search", tint = Color.White.copy(alpha = 0.6f)) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { viewModel.updateSearchQuery("") }) {
                                Icon(Icons.Filled.Close, contentDescription = "Clear", tint = Color.White)
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("shop_search_field"),
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = AccentGold,
                        unfocusedBorderColor = Color.White.copy(alpha = 0.3f),
                        focusedContainerColor = DeepNavy,
                        unfocusedContainerColor = DeepNavy
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Scrollable category row filters
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        FilterChip(
                            selected = selectedCategory == null,
                            onClick = { viewModel.selectCategory(null) },
                            label = { Text(Translation.get("all", isAmharic), fontWeight = FontWeight.Bold) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = AccentGold,
                                selectedLabelColor = DeepNavy,
                                containerColor = DeepNavy,
                                labelColor = Color.White
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.testTag("category_all_chip")
                        )
                    }
                    val catKeys = ProductCatalog.categories
                    val catLabels = if (isAmharic) ProductCatalog.categoriesAm else ProductCatalog.categories
                    items(catKeys.size) { i ->
                        val catKey = catKeys[i]
                        val catLabel = catLabels[i]
                        FilterChip(
                            selected = selectedCategory == catKey,
                            onClick = { viewModel.selectCategory(catKey) },
                            label = { Text(catLabel, fontWeight = FontWeight.Bold) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = AccentGold,
                                selectedLabelColor = DeepNavy,
                                containerColor = DeepNavy,
                                labelColor = Color.White
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.testTag("category_${catKey}_chip")
                        )
                    }
                }
            }
        }

        // Product Catalog Grid
        if (items.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Filled.SearchOff,
                        contentDescription = "No product",
                        tint = AccentGold,
                        modifier = Modifier.size(54.dp)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        if (isAmharic) "የሚፈልጉት ምርት አልተገኘም!" else "No products match your filters.",
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                    )
                }
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(8.dp)
            ) {
                items(items) { product ->
                    ProductCard(
                        product = product,
                        isAmharic = isAmharic,
                        isFavorite = favorites.contains(product.id),
                        onProductClick = { viewModel.selectProduct(product) },
                        onFavoriteClick = { viewModel.toggleFavorite(product.id) }
                    )
                }
            }
        }
    }
}

@Composable
fun ProductDetailsScreen(
    product: Product,
    isAmharic: Boolean,
    onBack: () -> Unit,
    onAddToCart: (String) -> Unit,
    onOrderInstantly: (String) -> Unit
) {
    var selectedSize by remember { mutableStateOf("M") }
    val sizes = listOf("S", "M", "L", "XL", "XXL")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepNavy)
            .verticalScroll(rememberScrollState())
    ) {
        // Detailed Image Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(350.dp)
        ) {
            AsyncImage(
                model = product.imageUrl,
                contentDescription = product.nameEn,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            // Header actions
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 40.dp, start = 16.dp, end = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .background(Color.Black.copy(alpha = 0.5f), shape = CircleShape)
                        .size(40.dp)
                ) {
                    Icon(Icons.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                }
            }
            // Category Badge
            Card(
                modifier = Modifier
                    .padding(16.dp)
                    .align(Alignment.BottomStart),
                colors = CardDefaults.cardColors(containerColor = AccentGold),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = if (isAmharic) {
                        val idx = ProductCatalog.categories.indexOf(product.category)
                        if (idx != -1) ProductCatalog.categoriesAm[idx] else product.category
                    } else product.category,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = DeepNavy,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }

        // Product text body description and sizes
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isAmharic) product.nameAm else product.nameEn,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${Translation.get("material", isAmharic)}: ${if (isAmharic) product.materialAm else product.materialEn}",
                        style = MaterialTheme.typography.bodySmall,
                        color = IceBlue,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "${product.price.toInt()} ${Translation.get("currency", isAmharic)}",
                        style = MaterialTheme.typography.headlineMedium,
                        color = AccentGold,
                        fontWeight = FontWeight.Black
                    )
                    Text(
                        text = "VAT Inc.",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(0.5f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            HorizontalDivider(color = Color.White.copy(0.12f))
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = if (isAmharic) product.descriptionAm else product.descriptionEn,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(0.85f),
                lineHeight = 22.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Size Selection Row
            Text(
                text = "${Translation.get("size", isAmharic)}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                sizes.forEach { sz ->
                    val isSelected = sz == selectedSize
                    Card(
                        modifier = Modifier
                            .size(46.dp)
                            .clickable { selectedSize = sz },
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) AccentGold else SoftNavy
                        ),
                        border = BorderStroke(1.dp, if (isSelected) AccentGold else Color.White.copy(alpha = 0.2f))
                    ) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = sz,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) DeepNavy else Color.White
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            // CTA action buttons
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = { onAddToCart(selectedSize) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("add_to_cart_detail_btn"),
                    colors = ButtonDefaults.buttonColors(containerColor = LightAccentBlue),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(Icons.Filled.AddShoppingCart, contentDescription = "Cart")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(Translation.get("add_to_cart", isAmharic), fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = { onOrderInstantly(selectedSize) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("buy_now_detail_btn"),
                    colors = ButtonDefaults.buttonColors(containerColor = AccentGold, contentColor = DeepNavy),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(Icons.Filled.FlashOn, contentDescription = "Buy")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(Translation.get("buy_now", isAmharic), fontSize = 16.sp, fontWeight = FontWeight.Black)
                }
            }
        }
    }
}

@Composable
fun CartScreen(viewModel: MainViewModel, isAmharic: Boolean) {
    val cartItems by viewModel.cartItems.collectAsStateWithLifecycle()
    val cartTotal by viewModel.cartTotal.collectAsStateWithLifecycle()
    val context = LocalContext.current

    // Form Field States
    var customerName by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }
    var specificAddress by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var paymentMethod by remember { mutableStateOf("Cash on Delivery (እጅ በእጅ ክፍያ)") }
    var isSubmittedSuccess by remember { mutableStateOf(false) }

    // Popular cities in Ethiopia
    val cities = listOf("Addis Ababa (አዲስ አበባ)", "Adama (አዳማ)", "Hawassa (ሀዋሳ)", "Bahir Dar (ባህር ዳር)", "Mekelle (መቀሌ)", "Dire Dawa (ድሬዳዋ)", "Gondar (ጎንደር)", "Dessie (ደሴ)", "Jimma (ጅማ)")
    var selectedCityIdx by remember { mutableStateOf(0) }
    var expandedCityDropdown by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = SoftNavy)
            ) {
                Text(
                    text = Translation.get("cart_summary", isAmharic),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = AccentGold,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }

        if (cartItems.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Filled.ShoppingCart,
                            contentDescription = "Empty",
                            tint = AccentGold.copy(0.4f),
                            modifier = Modifier.size(72.dp)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = Translation.get("empty_cart", isAmharic),
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        } else {
            // Cart Items list
            items(cartItems) { item ->
                CartItemRow(item, isAmharic,
                    onIncrease = { viewModel.updateCartQuantity(item.product.id, item.quantity + 1) },
                    onDecrease = { viewModel.updateCartQuantity(item.product.id, item.quantity - 1) },
                    onDelete = { viewModel.removeFromCart(item.product.id) }
                )
            }

            // Total card
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = SoftNavy)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(Translation.get("subtotal", isAmharic), color = Color.White.copy(0.7f))
                            Text("${cartTotal.toInt()} ${Translation.get("currency", isAmharic)}", color = Color.White)
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(Translation.get("total", isAmharic), color = AccentGold, fontWeight = FontWeight.Black, fontSize = 18.sp)
                            Text("${cartTotal.toInt()} ${Translation.get("currency", isAmharic)}", color = AccentGold, fontWeight = FontWeight.Black, fontSize = 18.sp)
                        }
                    }
                }
            }

            // Interactive delivery request Form
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = SoftNavy),
                    border = BorderStroke(1.dp, AccentGold.copy(0.3f))
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = Translation.get("fill_form", isAmharic),
                            style = MaterialTheme.typography.titleMedium,
                            color = AccentGold,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        // Customer name input
                        OutlinedTextField(
                            value = customerName,
                            onValueChange = { customerName = it },
                            label = { Text(Translation.get("customer_name", isAmharic), color = Color.White.copy(0.6f)) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White,
                                focusedBorderColor = AccentGold,
                                unfocusedBorderColor = Color.White.copy(0.3f)
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .testTag("form_name_input")
                        )

                        // Phone input
                        OutlinedTextField(
                            value = phoneNumber,
                            onValueChange = { phoneNumber = it },
                            label = { Text(Translation.get("phone_number", isAmharic), color = Color.White.copy(0.6f)) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White,
                                focusedBorderColor = AccentGold,
                                unfocusedBorderColor = Color.White.copy(0.3f)
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .testTag("form_phone_input")
                        )

                        // City selector dropdown
                        Box(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                            OutlinedButton(
                                onClick = { expandedCityDropdown = true },
                                modifier = Modifier.fillMaxWidth().height(56.dp),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = Color.White
                                ),
                                border = BorderStroke(1.dp, Color.White.copy(0.3f))
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(horizontalAlignment = Alignment.Start) {
                                        Text(Translation.get("city", isAmharic), fontSize = 10.sp, color = AccentGold)
                                        Text(cities[selectedCityIdx], fontWeight = FontWeight.Bold, color = Color.White)
                                    }
                                    Icon(Icons.Filled.ArrowDropDown, contentDescription = "Dropdown")
                                }
                            }
                            DropdownMenu(
                                expanded = expandedCityDropdown,
                                onDismissRequest = { expandedCityDropdown = false },
                                modifier = Modifier.background(SoftNavy)
                            ) {
                                cities.forEachIndexed { i, city ->
                                    DropdownMenuItem(
                                        text = { Text(city, color = Color.White) },
                                        onClick = {
                                            selectedCityIdx = i
                                            expandedCityDropdown = false
                                        }
                                    )
                                }
                            }
                        }

                        // Specific Address
                        OutlinedTextField(
                            value = specificAddress,
                            onValueChange = { specificAddress = it },
                            label = { Text(Translation.get("specific_address", isAmharic), color = Color.White.copy(0.6f)) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White,
                                focusedBorderColor = AccentGold,
                                unfocusedBorderColor = Color.White.copy(0.3f)
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .testTag("form_address_input")
                        )

                        // Additional Notes (sizes/color)
                        OutlinedTextField(
                            value = notes,
                            onValueChange = { notes = it },
                            label = { Text(Translation.get("notes", isAmharic), color = Color.White.copy(0.6f)) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White,
                                focusedBorderColor = AccentGold,
                                unfocusedBorderColor = Color.White.copy(0.3f)
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .testTag("form_notes_input")
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // Trigger Order Placement
                        val isFormValid = customerName.isNotBlank() && phoneNumber.isNotBlank()
                        Button(
                            onClick = {
                                if (!isFormValid) {
                                    Toast.makeText(context, "Please enter your Name and Phone Number", Toast.LENGTH_SHORT).show()
                                    return@Button
                                }
                                viewModel.submitOrder(
                                    customerName = customerName,
                                    phoneNumber = phoneNumber,
                                    deliveryCity = cities[selectedCityIdx],
                                    specificAddress = specificAddress,
                                    notes = notes,
                                    paymentMethod = paymentMethod,
                                    onSuccess = { order ->
                                        // Auto-generate WhatsApp ordering URL with prefilled summary details as requested!
                                        val formattedText = "Hello Amina Bonda! I would like to order: \n" +
                                                "Order summary: ${order.orderSummary} \n" +
                                                "Customer Name: ${order.customerName} \n" +
                                                "Phone Number: ${order.phoneNumber} \n" +
                                                "Delivery City: ${order.deliveryCity} \n" +
                                                "Address: ${order.specificAddress} \n" +
                                                "Total Price: ${order.totalAmount.toInt()} ETB \n" +
                                                "Quality Fashion Slogan chat confirmation."
                                        val encodedText = Uri.encode(formattedText)
                                        val url = "https://wa.me/251970696267?text=$encodedText"
                                        
                                        Toast.makeText(context, Translation.get("success_order", isAmharic), Toast.LENGTH_LONG).show()
                                        launchIntent(context, url)
                                        
                                        // Reset fields
                                        customerName = ""
                                        phoneNumber = ""
                                        specificAddress = ""
                                        notes = ""
                                    }
                                )
                            },
                            enabled = isFormValid,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("submit_order_btn"),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = AccentGold,
                                disabledContainerColor = AccentGold.copy(0.4f),
                                contentColor = DeepNavy,
                                disabledContentColor = DeepNavy.copy(0.4f)
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Filled.Check, contentDescription = "Submit")
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(Translation.get("place_order", isAmharic), fontWeight = FontWeight.Bold)
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Quick Direct Social Ordering buttons
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Button(
                                onClick = {
                                    val formattedText = "Order request from Amina Bonda Cart item collection."
                                    launchIntent(context, "https://wa.me/251970696267?text=${Uri.encode(formattedText)}")
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF25D366)),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(44.dp),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text("WhatsApp", fontSize = 11.sp, color = Color.White, fontWeight = FontWeight.Bold)
                            }
                            Button(
                                onClick = {
                                    launchIntent(context, "https://t.me/+251970696267")
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0088CC)),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(44.dp),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text("Telegram", fontSize = 11.sp, color = Color.White, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CartItemRow(
    item: CartItemWithProduct,
    isAmharic: Boolean,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        colors = CardDefaults.cardColors(containerColor = SoftNavy),
        shape = RoundedCornerShape(14.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = item.product.imageUrl,
                contentDescription = item.product.nameEn,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(70.dp)
                    .clip(RoundedCornerShape(10.dp))
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (isAmharic) item.product.nameAm else item.product.nameEn,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${Translation.get("size", isAmharic)}: ${item.size}",
                    style = MaterialTheme.typography.bodySmall,
                    color = IceBlue
                )
                Text(
                    text = "${item.product.price.toInt()} ${Translation.get("currency", isAmharic)}",
                    fontWeight = FontWeight.Bold,
                    color = AccentGold,
                    fontSize = 14.sp
                )
            }

            // Quality controls
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onDecrease,
                    modifier = Modifier
                        .size(28.dp)
                        .background(DeepNavy, CircleShape)
                ) {
                    Icon(Icons.Filled.Remove, contentDescription = "Decrease", tint = Color.White, modifier = Modifier.size(16.dp))
                }
                Text(
                    text = item.quantity.toString(),
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 10.dp),
                    fontSize = 15.sp
                )
                IconButton(
                    onClick = onIncrease,
                    modifier = Modifier
                        .size(28.dp)
                        .background(DeepNavy, CircleShape)
                ) {
                    Icon(Icons.Filled.Add, contentDescription = "Increase", tint = Color.White, modifier = Modifier.size(16.dp))
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            IconButton(onClick = onDelete) {
                Icon(Icons.Outlined.Delete, contentDescription = "Delete", tint = Color.Red)
            }
        }
    }
}

@Composable
fun OrderHistoryScreen(viewModel: MainViewModel, isAmharic: Boolean) {
    val orders by viewModel.orderHistory.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
    ) {
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = SoftNavy)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = if (isAmharic) "የእኔ የትዕዛዝ ታሪክ" else "Local Order Request Logger",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = AccentGold
                    )
                    Text(
                        text = if (isAmharic) "የእርስዎ አካባቢያዊ የተመዘገቡ ትዕዛዞች ዝርዝር" else "History of order applications stored on your device database",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(0.6f)
                    )
                }
            }
        }

        if (orders.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = Translation.get("no_orders_yet", isAmharic),
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        } else {
            items(orders) { order ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    colors = CardDefaults.cardColors(containerColor = SoftNavy),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "ORDER #${order.id}",
                                fontWeight = FontWeight.Black,
                                color = AccentGold,
                                fontSize = 14.sp
                            )
                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = when (order.orderStatus) {
                                        "Pending" -> Color(0xFFF2994A).copy(0.15f)
                                        else -> Color(0xFF27AE60).copy(0.15f)
                                    }
                                ),
                                shape = RoundedCornerShape(6.dp)
                            ) {
                                Text(
                                    text = order.orderStatus,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = when (order.orderStatus) {
                                        "Pending" -> Color(0xFFF2994A)
                                        else -> Color(0xFF27AE60)
                                    },
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = order.orderSummary,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold
                        )

                        Spacer(modifier = Modifier.height(10.dp))
                        HorizontalDivider(color = Color.White.copy(0.1f))
                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "Deliver to: ${order.customerName} (${order.phoneNumber})",
                            fontSize = 12.sp,
                            color = Color.White.copy(0.8f)
                        )
                        Text(
                            text = "Location: ${order.deliveryCity}, ${order.specificAddress}",
                            fontSize = 12.sp,
                            color = Color.White.copy(0.8f)
                        )

                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Total: ${order.totalAmount.toInt()} ETB",
                                fontWeight = FontWeight.Black,
                                color = AccentGold,
                                fontSize = 16.sp
                            )
                            Button(
                                onClick = {
                                    val formattedText = "Hello Amina Bonda! Inquiry about Order #${order.id} for ${order.totalAmount.toInt()} ETB"
                                    launchIntent(context, "https://wa.me/251970696267?text=${Uri.encode(formattedText)}")
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = LightAccentBlue),
                                contentPadding = PaddingValues(horizontal = 10.dp),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Icon(Icons.Filled.Chat, contentDescription = "Chat", modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Inquire", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AboutScreen(viewModel: MainViewModel, isAmharic: Boolean) {
    val context = LocalContext.current

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // High fidelity presentation
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = SoftNavy)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = Translation.get("about", isAmharic),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.ExtraBold,
                        color = AccentGold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = Translation.get("about_story", isAmharic),
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.9f),
                        lineHeight = 22.sp
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = "Slogan: \"${Translation.get("slogan_foot", isAmharic)}\"",
                        style = MaterialTheme.typography.bodySmall,
                        color = AccentGold,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // Delivery prompt detailed card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = SoftNavy)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.LocalShipping, contentDescription = "Delivery", tint = AccentGold)
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = Translation.get("delivery_info_title", isAmharic),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = AccentGold
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = Translation.get("delivery_info_body", isAmharic),
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(0.8f)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    HorizontalDivider(color = Color.White.copy(0.1f))
                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "• " + Translation.get("addis_ababa_delivery", isAmharic),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "• " + Translation.get("regional_delivery", isAmharic),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // Contact details and quick action actions
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = SoftNavy),
                border = BorderStroke(1.dp, AccentGold.copy(0.2f))
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = Translation.get("contact_us", isAmharic),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = AccentGold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = Translation.get("address_label", isAmharic),
                        fontSize = 12.sp,
                        color = Color.White.copy(0.7f)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Actionable dialer link
                    ContactActionRow(
                        icon = Icons.Filled.Phone,
                        title = Translation.get("call_direct", isAmharic),
                        displayVal = "+251 970 696 267",
                        onClick = { launchCallIntent(context, "+251970696267") }
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // WhatsApp quick connect
                    ContactActionRow(
                        icon = Icons.Filled.Chat,
                        title = "WhatsApp chat support",
                        displayVal = "+251 970 696 267",
                        onClick = { launchIntent(context, "https://wa.me/251970696267") }
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Telegram quick connect
                    ContactActionRow(
                        icon = Icons.Filled.Send,
                        title = "Telegram channel / chat",
                        displayVal = "@AminaBonda / +251970696267",
                        onClick = { launchIntent(context, "https://t.me/+251970696267") }
                    )
                }
            }
        }
    }
}

@Composable
fun ContactActionRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    displayVal: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = DeepNavy)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .background(AccentGold.copy(0.12f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = title, tint = AccentGold, modifier = Modifier.size(18.dp))
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(title, fontSize = 11.sp, color = Color.White.copy(0.5f))
                Text(displayVal, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = AccentGold)
            }
        }
    }
}
