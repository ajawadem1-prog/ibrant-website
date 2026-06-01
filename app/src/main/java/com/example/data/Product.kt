package com.example.data

data class Product(
    val id: String,
    val nameEn: String,
    val nameAm: String,
    val price: Double,
    val category: String, // "Women", "Men", "Children", "Shoes", "Bags"
    val descriptionEn: String,
    val descriptionAm: String,
    val imageUrl: String,
    val materialEn: String,
    val materialAm: String
)

object ProductCatalog {
    val categories = listOf("Women", "Men", "Children", "Shoes", "Bags")
    val categoriesAm = listOf("የሴቶች", "የወንዶች", "የልጆች", "ጫማዎች", "ቦርሳዎች")

    val products = listOf(
        Product(
            id = "w1",
            nameEn = "Moyale Chiffon Elegant Dress",
            nameAm = "የሞያሌ ሺፎን ያማረ ቀሚስ",
            price = 4500.0,
            category = "Women",
            descriptionEn = "Beautiful, lightweight chiffon dress, double-lined, imported directly via Moyale. Features elegant embroidery and a comfortable flowing fit.",
            descriptionAm = "በቀጥታ በሞያሌ በኩል የገባ ውብ እና ቀላል የሺፎን ቀሚስ። ያማረ ጥልፍ እና ምቹ አቀማመጥ አለው።",
            imageUrl = "https://images.unsplash.com/photo-1595777457583-95e059d581b8?w=800&auto=format&fit=crop",
            materialEn = "Chiffon & Silk Cotton Blend",
            materialAm = "ሺፎን እና የሀር የጥጥ ድብልቅ"
        ),
        Product(
            id = "w2",
            nameEn = "Luxury Silk Abaya",
            nameAm = "የላቀ የሀር አባያ",
            price = 5200.0,
            category = "Women",
            descriptionEn = "Premium Abaya made with high-grade imported silk. Floor-length, features a beautiful drape and subtle gold stitching.",
            descriptionAm = "ከከፍተኛ ደረጃ አስመጪ ሀር የተሰራ ምርጥ አባያ። ሙሉ ርዝመት ያለው፣ ያማረ አቆራረጥ እና ለስላሳ የወርቅ ክር ስፌት ያለው።",
            imageUrl = "https://images.unsplash.com/photo-1561414927-6d86591d0c4f?w=800&auto=format&fit=crop",
            materialEn = "100% Imported Saudi Silk",
            materialAm = "100% የገባ የሳዑዲ ሀር"
        ),
        Product(
            id = "w3",
            nameEn = "Boho Summer Dress",
            nameAm = "የበጋ ክት ቀሚስ",
            price = 3900.0,
            category = "Women",
            descriptionEn = "Vibrant multi-pattern bohemian style summer dress. Breathable, comfortable, perfect for sunny days and casual meetups.",
            descriptionAm = "ማራኪ ህብረ-ቀለም ያለው ቦሄሚያን እስታይል የበጋ ቀሚስ። አየር የሚያስገባ፣ ምቹ እና ለፀሀያማ ቀናት ተስማሚ።",
            imageUrl = "https://images.unsplash.com/photo-1612336307429-8a898d10e223?w=800&auto=format&fit=crop",
            materialEn = "Linen-Viscose Blend",
            materialAm = "ሊነን እና ቪስኮስ ድብልቅ"
        ),
        Product(
            id = "m1",
            nameEn = "Classic Moyale Denim Jacket",
            nameAm = "የሞያሌ ክላሲክ ጂንስ ጃኬት",
            price = 3500.0,
            category = "Men",
            descriptionEn = "Durable, high-quality washed denim jacket with gold buttons. Double chest pockets, classic fit for all seasons.",
            descriptionAm = "ጠንካራ እና ከፍተኛ ጥራት ያለው በዘመናዊ መልኩ የተሰራ የጂንስ ጃኬት። ድርብ ደረት ኪስ እና ለሁሉም ወቅቶች የሚስማማ ስታይል።",
            imageUrl = "https://images.unsplash.com/photo-1576995853123-5a10305d93c0?w=800&auto=format&fit=crop",
            materialEn = "100% Heavy-Duty Cotton Denim",
            materialAm = "100% ጠንካራ የጥጥ ጂንስ"
        ),
        Product(
            id = "m2",
            nameEn = "Premium Moyale Linen Shirt",
            nameAm = "ምርጥ የሞያሌ ሊነን ሸሚዝ",
            price = 2800.0,
            category = "Men",
            descriptionEn = "Lightweight and breathable imported linen shirt. Long sleeves with roll-up buttons, perfect for both hot weather and smart-casual wear.",
            descriptionAm = "ቀላል እና አየር የሚያስገባ ከውጪ የመጣ የሊነን ሸሚዝ። ረጅም እጅጌ ያለው እና እጅጌው የሚጠቀለል፣ ለሞቃት አየር ተመራጭ።",
            imageUrl = "https://images.unsplash.com/photo-1596755094514-f87e34085b2c?w=800&auto=format&fit=crop",
            materialEn = "Organic Import Linen",
            materialAm = "ተፈጥሯዊ የሊነን ጨርቅ"
        ),
        Product(
            id = "c1",
            nameEn = "Kids Cotton Summer Set",
            nameAm = "የልጆች የጥጥ ክረምት ስብስብ (ቲሸርት እና አጭር ሱሪ)",
            price = 1800.0,
            category = "Children",
            descriptionEn = "Ultra-soft cotton t-shirt and shorts matching set. Gentle on children's skin, highly washable, and adorable designs.",
            descriptionAm = "ለስላሳ የጥጥ ቲሸርት እና አጫጭር ሱሪ ተዛማጅ ስብስብ። ለልጆች ቆዳ ለስላሳ፣ በቀላሉ የሚታጠብ እና ማራኪ ዲዛይን።",
            imageUrl = "https://images.unsplash.com/photo-1519457431-44ccd64a579b?w=800&auto=format&fit=crop",
            materialEn = "100% Organic Breathable Cotton",
            materialAm = "100% ተፈጥሯዊ የጥጥ ጨርቅ"
        ),
        Product(
            id = "c2",
            nameEn = "Kids Hooded Fleece Jacket",
            nameAm = "የልጆች ሆዲ ጃኬት",
            price = 2200.0,
            category = "Children",
            descriptionEn = "Warm fleeced hoodie with cute ears on the hood. Features front pockets and easy zipper for active play.",
            descriptionAm = "ሞቅ ያለ ባለሆፕ የልጆች ጃኬት በሆዱ ላይ ቆንጆ ጆሮዎች አሉት። የፊት ኪሶች እና ቀላል ዚፕ የተገጠመለት።",
            imageUrl = "https://images.unsplash.com/photo-1622290319146-7b63df48a635?w=800&auto=format&fit=crop",
            materialEn = "Soft Fleece Cotton Blend",
            materialAm = "ለስላሳ ፍሊስ እና ጥጥ ድብልቅ"
        ),
        Product(
            id = "s1",
            nameEn = "Soft Premium Leather Loafers",
            nameAm = "ለምለም የቆዳ ጫማ (ሎፈርስ)",
            price = 4800.0,
            category = "Shoes",
            descriptionEn = "Handstitched soft premium leather loafers. Extremely flexible sole, comfortable insoles for long walking, great for casual elegance.",
            descriptionAm = "በእጅ የተሰፉ ለስላሳ ምርጥ የቆዳ ጫማዎች። እጅግ ተለዋዋጭ ጫማ፣ ለረጅም የእግር ጉዞ ምቹ የውስጥ ድጋፍ።",
            imageUrl = "https://images.unsplash.com/photo-1533867617858-e7b97e060509?w=800&auto=format&fit=crop",
            materialEn = "Glove-Grade Natural Leather",
            materialAm = "ከፍተኛ ጥራት ያለው እውነተኛ ሌዘር"
        ),
        Product(
            id = "s2",
            nameEn = "Moyale Casual Sport Sneakers",
            nameAm = "የሞያሌ ስፖርት ጫማ (ስኒከር)",
            price = 3600.0,
            category = "Shoes",
            descriptionEn = "Multi-terrain running and walking sneakers. Lightweight knit mesh top with air cushioning technology.",
            descriptionAm = "ለሩጫ እና ለእግር ጉዞ የሚሆን የስፖርት ጫማ። ቀላል የሹራብ ማሰሪያ ያለው እና በአየር ዝውውር ቴክኖሎጂ የተሰራ።",
            imageUrl = "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=800&auto=format&fit=crop",
            materialEn = "Knit Mesh & Polyurethane Sole",
            materialAm = "ነጣ ያለ መረብ ጨርቅ እና ተለዋዋጭ ላስቲክ"
        ),
        Product(
            id = "b1",
            nameEn = "Luxury Leather Handbag",
            nameAm = "የቅንጦት ሌዘር የእጅ ቦርሳ",
            price = 5500.0,
            category = "Bags",
            descriptionEn = "Elegant structured leather handbag with golden zipper locks and shoulder strap. Classy business-casual imported accessory.",
            descriptionAm = "ያማረ የቆዳ የእጅ ቦርሳ ከወርቃማ ዚፖች እና የትከሻ ማሰሪያ ጋር። ከውጪ የመጣ የአስመጪዎች ምርጥ ምርት።",
            imageUrl = "https://images.unsplash.com/photo-1584917865442-de89df76afd3?w=800&auto=format&fit=crop",
            materialEn = "Genuine Saffiano Leather",
            materialAm = "እውነተኛ ሳፊያኖ ሌዘር"
        ),
        Product(
            id = "b2",
            nameEn = "Trendy Moyale Canvas Tote",
            nameAm = "የሞያሌ ዘመናዊ የሸራ ቦርሳ",
            price = 2500.0,
            category = "Bags",
            descriptionEn = "Heavy-canvas multipurpose tote bag with leather straps and secure zipper. Spacious, perfect for daily wear.",
            descriptionAm = "ጠንካራ የሸራ ቦርሳ ከቆዳ ማሰሪያ እና ጠንካራ ዚፕ ጋር። ለዕለት ተዕለት አገልግሎት ሰፊ እና ተመራጭ።",
            imageUrl = "https://images.unsplash.com/photo-1544816155-12df9643f363?w=800&auto=format&fit=crop",
            materialEn = "Heavy Canvas & Genuine Leather Accent",
            materialAm = "ጠንካራ ካንቫስ እና እውነተኛ ሌዘር"
        )
    )
}
