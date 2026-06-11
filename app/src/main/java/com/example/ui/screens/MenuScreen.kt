package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalBar
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.SeroGoldDivider
import com.example.ui.theme.*

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun MenuScreen() {
  var topTab by remember { mutableStateOf(MenuTab.FOOD) }
  var foodSubTab by remember { mutableStateOf(FoodSubTab.VEG) }
  
  val scrollState = rememberScrollState()

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(SeroBackground)
      .verticalScroll(scrollState)
  ) {
    // Spacer for edge to edge
    Spacer(modifier = Modifier.statusBarsPadding())

    // SHORT HERO
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .height(180.dp)
        .drawBehind {
          drawRect(
            brush = Brush.verticalGradient(
              colors = listOf(Color(0xFF261D15), Color(0xFF0A0A0A))
            )
          )
          
          // Draw a soft cocktail glass glowing silhouette in gold
          drawCircle(
            brush = Brush.radialGradient(
              colors = listOf(SeroAccent.copy(alpha = 0.2f), Color.Transparent),
              radius = size.width * 0.5f
            ),
            center = Offset(size.width * 0.8f, size.height * 0.5f)
          )
        },
      contentAlignment = Alignment.Center
    ) {
      Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
          text = "SERO MENUS",
          style = MaterialTheme.typography.labelLarge,
          color = SeroAccent
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = "Something for Every Palate",
          style = MaterialTheme.typography.displayMedium,
          color = SeroNeutral,
          textAlign = TextAlign.Center
        )
      }
    }

    SeroGoldDivider()

    // STICKY BAR: MAIN TABS
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .background(SeroSurface)
        .padding(top = 4.dp, bottom = 4.dp),
      horizontalArrangement = Arrangement.Center
    ) {
      Row(
        modifier = Modifier
          .widthIn(max = 400.dp)
          .fillMaxWidth()
          .padding(horizontal = 24.dp, vertical = 8.dp)
          .clip(RoundedCornerShape(100.dp))
          .background(SeroBackground)
          .border(0.5.dp, SeroAccent.copy(alpha = 0.3f), RoundedCornerShape(100.dp)),
        verticalAlignment = Alignment.CenterVertically
      ) {
        val tabList = listOf(
          Pair(MenuTab.FOOD, "🍽️ Food"),
          Pair(MenuTab.BEVERAGES, "🍹 Beverages")
        )
        
        tabList.forEach { (tab, label) ->
          val isActive = topTab == tab
          Box(
            modifier = Modifier
              .weight(1f)
              .height(40.dp)
              .clip(RoundedCornerShape(100.dp))
              .background(if (isActive) SeroAccent else Color.Transparent)
              .clickable { topTab = tab }
              .testTag("menu_tab_${tab.name.lowercase()}"),
            contentAlignment = Alignment.Center
          ) {
            Text(
              text = label,
              style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal
              ),
              color = if (isActive) SeroBackground else SeroNeutral
            )
          }
        }
      }
    }

    // MAIN SUB-SECTIONS BASED ON ACTIVE TAB
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 24.dp, vertical = 16.dp)
    ) {
      if (topTab == MenuTab.FOOD) {
        // FOOD MODE: SUB TAB (Veg / Non-veg)
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
          horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          // Veg switch button
          Button(
            onClick = { foodSubTab = FoodSubTab.VEG },
            colors = ButtonDefaults.buttonColors(
              containerColor = if (foodSubTab == FoodSubTab.VEG) Color(0xFF132A15) else SeroSurface
            ),
            border = BorderStroke(1.dp, if (foodSubTab == FoodSubTab.VEG) Color(0xFF4AC968) else SeroMuted.copy(alpha = 0.3f)),
            modifier = Modifier
              .weight(1f)
              .height(44.dp)
              .testTag("food_subtab_veg")
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
              Box(
                modifier = Modifier
                  .size(12.dp)
                  .border(1.5.dp, Color(0xFF4AC968), RoundedCornerShape(2.dp))
                  .padding(2.dp),
                contentAlignment = Alignment.Center
              ) {
                Box(
                  modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(1.dp))
                    .background(Color(0xFF4AC968))
                )
              }
              Text(
                "Vegetarian",
                color = if (foodSubTab == FoodSubTab.VEG) Color(0xFF4AC968) else SeroNeutral,
                fontWeight = if (foodSubTab == FoodSubTab.VEG) FontWeight.Bold else FontWeight.Normal
              )
            }
          }

          // Non-veg switch button
          Button(
            onClick = { foodSubTab = FoodSubTab.NON_VEG },
            colors = ButtonDefaults.buttonColors(
              containerColor = if (foodSubTab == FoodSubTab.NON_VEG) Color(0xFF2A1313) else SeroSurface
            ),
            border = BorderStroke(1.dp, if (foodSubTab == FoodSubTab.NON_VEG) Color(0xFFC94A4A) else SeroMuted.copy(alpha = 0.3f)),
            modifier = Modifier
              .weight(1f)
              .height(44.dp)
              .testTag("food_subtab_nonveg")
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
              Box(
                modifier = Modifier
                  .size(12.dp)
                  .border(1.5.dp, Color(0xFFC94A4A), RoundedCornerShape(2.dp))
                  .padding(2.dp),
                contentAlignment = Alignment.Center
              ) {
                Box(
                  modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(100.dp))
                    .background(Color(0xFFC94A4A))
                )
              }
              Text(
                "Non-Vegetarian",
                color = if (foodSubTab == FoodSubTab.NON_VEG) Color(0xFFC94A4A) else SeroNeutral,
                fontWeight = if (foodSubTab == FoodSubTab.NON_VEG) FontWeight.Bold else FontWeight.Normal
              )
            }
          }
        }

        // Render food components
        if (foodSubTab == FoodSubTab.VEG) {
          VegMenuSection()
        } else {
          NonVegMenuSection()
        }

      } else {
        // BEVERAGES MODE
        BeveragesMenuSection()
      }
    }

    // MANDATORY PRICING TAX NOTICE as requested:
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 24.dp, vertical = 12.dp)
        .clip(RoundedCornerShape(8.dp))
        .background(Color(0xFF13100A))
        .border(0.5.dp, SeroAccent.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
        .padding(16.dp)
    ) {
      Text(
        text = "⚠️ All prices are subject to local government taxes (including 18% GST on all liquor).\nMenu items are subject to seasonal availability. Please inform your server or mixer of any specific dietary requirements or ingredient allergies immediately before ordering.",
        style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 18.sp),
        color = SeroGoldLight.copy(alpha = 0.85f),
        textAlign = TextAlign.Start
      )
    }

    Spacer(modifier = Modifier.height(100.dp)) // Floating Bottom tab room
  }
}

/**
 * Vegetarian Food Option render
 */
@Composable
fun VegMenuSection() {
  Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
    // 1. Curd & Raita list
    MenuSectionCard(
      title = "Curd & Raita",
      items = listOf(
        MenuItem("Plain Curd", 39),
        MenuItem("Veg Boondi Raita", 79),
        MenuItem("Fruit Raita", 99)
      ),
      iconSymbol = "🥦"
    )

    // 2. Indian Main Course Veg
    MenuSectionCard(
      title = "Indian Main Course — Veg",
      items = listOf(
        MenuItem("Aloo Gobhi Dry", 149),
        MenuItem("Veg Handi", 149),
        MenuItem("Aloo Jeera", 149),
        MenuItem("Dal Fry / Dal Tadka", 149, "149 / 159"),
        MenuItem("Sev Tamater", 149),
        MenuItem("Mix Veg", 149),
        MenuItem("Veg Kolhapuri", 149),
        MenuItem("Butter Paneer Masala", 239),
        MenuItem("Kadai Paneer", 239),
        MenuItem("Paneer Tikka Masala", 239),
        MenuItem("Palak Paneer", 239),
        MenuItem("Paneer Kolhapuri", 239),
        MenuItem("Paneer Handi", 239)
      ),
      iconSymbol = "🥘"
    )
  }
}

/**
 * Non-Vegetarian Food Option render
 */
@Composable
fun NonVegMenuSection() {
  Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
    // 1. Non Veg Starters & Grills
    MenuSectionCard(
      title = "Non-Veg Starters & Grills",
      items = listOf(
        MenuItem("Chicken Tikka Kabab", 249, subtitle = "Spiced roasted boneless chunks"),
        MenuItem("Tandoori Chicken (Half)", 259, subtitle = "Classic slow clay-oven roasted chicken"),
        MenuItem("Chicken Seekh Kabab", 249, subtitle = "Minced skewers with local MP spices"),
        MenuItem("Fish Tikka Special", 299, subtitle = "Tender skewered fish fillets under lime drizzle")
      ),
      iconSymbol = "🍢"
    )

    // 2. Indian Mains - Non Veg
    MenuSectionCard(
      title = "Non-Veg Mains",
      items = listOf(
        MenuItem("Chef's Special Butter Chicken", 329, subtitle = "Smokey chicken in rich sweet-tomato gold butter"),
        MenuItem("Kadai Chicken", 299, subtitle = "Fiery wok-scared local spice masala gravy"),
        MenuItem("Chicken Handi", 299),
        MenuItem("Chicken Masala", 299),
        MenuItem("Dhaba style Egg Curry", 179),
        MenuItem("Mutton Rogan Josh", 389, subtitle = "Aromatic Kashmiri mutton braised with red chilies"),
        MenuItem("Mutton Masala Gravy", 389)
      ),
      iconSymbol = "🥩"
    )
  }
}

/**
 * Beverages Option render
 */
@Composable
fun BeveragesMenuSection() {
  Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
    // 1. Cocktails
    MenuSectionCard(
      title = "Handcrafted Cocktails",
      items = listOf(
        MenuItem("Whiskey Sour", 249, subtitle = "Whiskey, lemon juice, sugar syrup, egg whites"),
        MenuItem("Old Fashioned", 249, subtitle = "Classic bourbon, bitters, fresh orange zest"),
        MenuItem("Sero Classic Mojito", 199, subtitle = "Bacardi, mint sprigs, lime, pure cane soda"),
        MenuItem("Highball Tonic", 219),
        MenuItem("Piña Colada Lounge", 199, subtitle = "Coconut rum, rich pineapple cream")
      ),
      iconSymbol = "🍹"
    )

    // 2. Mocktails
    MenuSectionCard(
      title = "Mocktails (Non-Alcoholic)",
      items = listOf(
        MenuItem("Virgin Mint Mojito", 119),
        MenuItem("Rich Fruit Punch", 129),
        MenuItem("Blue Lagoon Oasis", 119)
      ),
      iconSymbol = "🥤"
    )

    // 3. Spirits & Whisky
    MenuSectionCard(
      title = "Spirits & Premium Whisky",
      items = listOf(
        MenuItem("Seagram's Oaken Glow", 149, subtitle = "Rich smoky premium blend"),
        MenuItem("Blenders Pride Select", 129),
        MenuItem("Royal Stag Deluxe", 99),
        MenuItem("100 Pipers", 229),
        MenuItem("Johnnie Walker Red Label", 249)
      ),
      iconSymbol = "🥃"
    )

    // 4. Beers
    MenuSectionCard(
      title = "Chilled Beers & Pints",
      items = listOf(
        MenuItem("Kingfisher Premium Pint", 149),
        MenuItem("Tuborg Draft Craft", 149),
        MenuItem("Carlsberg Smooth", 179)
      ),
      iconSymbol = "🍺"
    )

    // 5. Shots & Soft Drinks
    MenuSectionCard(
      title = "Kamikaze Shots & Mixes",
      items = listOf(
        MenuItem("Kamikaze Shot", 129),
        MenuItem("Glowing Jägerbomb", 299, subtitle = "Jägermeister mixed under high fuel RedBull"),
        MenuItem("Fresh Seasonal Fruit Juice", 79),
        MenuItem("Premium Soft Drink Cane", 49)
      ),
      iconSymbol = "⚡"
    )
  }
}

/**
 * Elegant Menu Card component reflecting physical dark oaken design
 */
@Composable
fun MenuSectionCard(
  title: String,
  items: List<MenuItem>,
  iconSymbol: String
) {
  Card(
    modifier = Modifier.fillMaxWidth(),
    colors = CardDefaults.cardColors(containerColor = SeroSurface),
    border = BorderStroke(1.dp, SeroAccent.copy(alpha = 0.25f))
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(18.dp)
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        Text(text = iconSymbol, fontSize = 20.sp)
        Text(
          text = title,
          style = MaterialTheme.typography.titleLarge,
          fontWeight = FontWeight.Bold,
          color = SeroAccent
        )
      }
      
      Spacer(modifier = Modifier.height(16.dp))
      
      // Items list with beautiful gold Leader dots!
      items.forEach { item ->
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = item.name,
              style = MaterialTheme.typography.bodyLarge,
              color = SeroNeutral,
              fontWeight = FontWeight.Medium
            )
            if (item.subtitle != null) {
              Text(
                text = item.subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = SeroMuted
              )
            }
          }

          // Dotted leader lines for old school elegant luxury wood look
          Canvas(
            modifier = Modifier
              .weight(1.2f)
              .height(1.dp)
              .padding(horizontal = 12.dp)
          ) {
            drawLine(
              color = SeroAccent.copy(alpha = 0.25f),
              start = Offset.Zero,
              end = Offset(size.width, 0f),
              pathEffect = PathEffect.dashPathEffect(floatArrayOf(4f, 8f), 0f),
              strokeWidth = 2f
            )
          }

          // Price indicator
          val customPriceStr = item.customPriceStr ?: "₹${item.price}"
          Text(
            text = customPriceStr,
            style = MaterialTheme.typography.bodyLarge,
            color = SeroAccent,
            fontWeight = FontWeight.Bold
          )
        }
      }
    }
  }
}

// Structs
data class MenuItem(
  val name: String,
  val price: Int,
  val customPriceStr: String? = null,
  val subtitle: String? = null
)

enum class MenuTab {
  FOOD, BEVERAGES
}

enum class FoodSubTab {
  VEG, NON_VEG
}
