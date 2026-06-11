package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.*
import com.example.ui.theme.*

@Composable
fun HomeScreen(
  onNavigateTo: (Screen) -> Unit
) {
  val context = LocalContext.current
  val scrollState = rememberScrollState()

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(SeroBackground)
      .verticalScroll(scrollState)
  ) {
    // Spacer for status bar padding (edge-to-edge support)
    Spacer(modifier = Modifier.statusBarsPadding())

    // 1. HERO SECTION & CUSTOM ATMOSPHERIC BRAND CANVAS
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .heightIn(min = 520.dp)
        .drawBehind {
          // Draw the premium bar visual directly using gradients (Violet, blue, orange ambient)
          drawRect(
            brush = Brush.verticalGradient(
              colors = listOf(
                Color(0xFF0F0B18), // Deep purple night top
                Color(0xFF0A0A0A)  // Black bottom
              )
            )
          )
          
          // Draw a glowing bar backlight panel
          drawCircle(
            brush = Brush.radialGradient(
              colors = listOf(Color(0xFF311A66).copy(alpha = 0.5f), Color.Transparent),
              radius = size.width * 0.7f,
              center = Offset(size.width * 0.4f, size.height * 0.3f)
            )
          )

          // Glowing neon cocktail bar shelf shapes
          drawRect(
            color = Color(0xFFC9A14A).copy(alpha = 0.15f),
            topLeft = Offset(size.width * 0.1f, size.height * 0.2f),
            size = Size(size.width * 0.8f, size.height * 0.05f)
          )
          
          // Draw some decorative hanging linear bar light stems
          drawLine(
            color = Color(0x7FC9A14A),
            start = Offset(size.width * 0.3f, 0f),
            end = Offset(size.width * 0.3f, size.height * 0.2f),
            strokeWidth = 2f
          )
          drawLine(
            color = Color(0x7FC9A14A),
            start = Offset(size.width * 0.7f, 0f),
            end = Offset(size.width * 0.7f, size.height * 0.22f),
            strokeWidth = 2f
          )

          // Glowing light bulb halos
          drawCircle(
            brush = Brush.radialGradient(
              colors = listOf(Color(0xFFE5C583).copy(alpha = 0.8f), Color.Transparent),
              radius = 24f
            ),
            center = Offset(size.width * 0.3f, size.height * 0.2f)
          )
          drawCircle(
            brush = Brush.radialGradient(
              colors = listOf(Color(0xFFE5C583).copy(alpha = 0.8f), Color.Transparent),
              radius = 24f
            ),
            center = Offset(size.width * 0.7f, size.height * 0.22f)
          )
        }
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        Spacer(modifier = Modifier.height(24.dp))
        
        // Brand Shield centered
        SeroLionLogo(badgeSize = 1.3f)
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
          text = "SERO",
          style = MaterialTheme.typography.displayMedium,
          color = SeroAccent,
          fontWeight = FontWeight.Bold,
          letterSpacing = 4.sp
        )

        Text(
          text = "BAR & RESTAURANT",
          style = MaterialTheme.typography.labelLarge,
          color = SeroNeutral.copy(alpha = 0.6f)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Headline
        Text(
          text = buildAnnotatedString {
            append("Where Every Evening\n")
            withStyle(
              style = SpanStyle(
                fontStyle = FontStyle.Italic,
                color = SeroAccent
              )
            ) {
              append("Becomes a Story")
            }
          },
          style = MaterialTheme.typography.displayLarge,
          textAlign = TextAlign.Center,
          lineHeight = 44.sp,
          modifier = Modifier.padding(horizontal = 8.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Subheadline
        Text(
          text = "Premium spirits. Handcrafted cocktails.\nFlavours worth remembering.",
          style = MaterialTheme.typography.bodyLarge,
          color = SeroNeutral.copy(alpha = 0.8f),
          textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(36.dp))

        // CTAs side-by-side
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
          Button(
            onClick = { onNavigateTo(Screen.MENU) },
            modifier = Modifier
              .weight(1f)
              .height(48.dp)
              .testTag("explore_menu_btn"),
            colors = ButtonDefaults.buttonColors(containerColor = SeroAccent)
          ) {
            Text("Explore Menu", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold))
          }

          OutlinedButton(
            onClick = { onNavigateTo(Screen.VISIT_US) },
            modifier = Modifier
              .weight(1f)
              .height(48.dp)
              .testTag("find_us_btn"),
            border = BorderStroke(1.dp, SeroAccent),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = SeroAccent)
          ) {
            Text("Find Us", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold))
          }
        }

        Spacer(modifier = Modifier.height(40.dp))

        // Frosted Glass Pill Badge
        Box(
          modifier = Modifier
            .background(Color(0x3BFFFFFF), RoundedCornerShape(100.dp))
            .border(1.dp, Color(0x33C9A14A), RoundedCornerShape(100.dp))
            .padding(horizontal = 20.dp, vertical = 8.dp)
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Text("⭐ 4.2 / 5", style = MaterialTheme.typography.labelLarge, color = SeroNeutral)
            Box(modifier = Modifier.size(4.dp).background(SeroAccent, CircleShape))
            Text("373 Reviews", style = MaterialTheme.typography.bodyMedium, color = SeroNeutral.copy(alpha = 0.9f))
            Box(modifier = Modifier.size(4.dp).background(SeroAccent, CircleShape))
            Text("Google Maps", style = MaterialTheme.typography.bodyMedium, color = SeroAccent)
          }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
      }
    }

    SeroGoldDivider()

    // 2. INTRO / BRAND STATEMENT SECTION
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(24.dp)
    ) {
      Text(
        text = "BRAND PROMISE",
        style = MaterialTheme.typography.labelLarge,
        color = SeroAccent
      )
      
      Spacer(modifier = Modifier.height(8.dp))
      
      Text(
        text = "Crafted for Connoisseurs",
        style = MaterialTheme.typography.displayMedium,
        color = SeroNeutral
      )

      Spacer(modifier = Modifier.height(16.dp))

      Text(
        text = "Sero Bar & Restaurant is Indore's premier destination for those who appreciate the finer things. Perched on the first floor of Kalani Nagar with panoramic street-side views, we combine a curated spirits collection with an extensive culinary menu — spanning everything from fiery classic Indian mains to globally inspired gourmet bar bites. Whether it's an intimate weekend with friends or a celebration worth remembering, Sero sets the ultimate stage.",
        style = MaterialTheme.typography.bodyLarge,
        lineHeight = 24.sp,
        color = SeroNeutral.copy(alpha = 0.85f)
      )

      Spacer(modifier = Modifier.height(28.dp))

      // 3 Icon stats table
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        val statsList = listOf(
          StatItem("🥂", "4.2★", "Google Rating"),
          StatItem("👥", "373+", "Happy Guests"),
          StatItem("🍽️", "₹400–1.4k", "Per Person")
        )
        
        statsList.forEach { item ->
          Column(
            modifier = Modifier
              .weight(1f)
              .background(SeroSurface, RoundedCornerShape(12.dp))
              .border(0.5.dp, SeroAccent.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
              .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
          ) {
            Text(item.icon, fontSize = 24.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(item.stat, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = SeroAccent)
            Spacer(modifier = Modifier.height(2.dp))
            Text(item.label, style = MaterialTheme.typography.labelSmall, color = SeroMuted, textAlign = TextAlign.Center)
          }
        }
      }
    }

    Spacer(modifier = Modifier.height(16.dp))
    SeroGoldDivider()

    // 3. FEATURED MENU PREVIEW
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(24.dp)
    ) {
      Text(
        text = "A Taste of What Awaits",
        style = MaterialTheme.typography.displayMedium,
        color = SeroNeutral
      )
      
      Text(
        text = "A sneak peek of the gourmet options crafted by Sero's culinary masters",
        style = MaterialTheme.typography.bodyMedium,
        color = SeroMuted
      )

      Spacer(modifier = Modifier.height(24.dp))

      // 4 featured cards grid (2x2 on mobile)
      val previewCategories = listOf(
        MenuPreviewCategory("🍹 Cocktails & Spirits", "Handcrafted premium mixology", listOf("• Colorful Cocktails", "• Single Malt Whisky", "• Premium Shots")),
        MenuPreviewCategory("🥗 Veg Starters", "Crisp local and exotic favorites", listOf("• Crunchy Veg Bites", "• Roasted Paneer Tikka", "• Fresh House Salads")),
        MenuPreviewCategory("🍗 Non-Veg Mains", "Perfect grills and signature roasts", listOf("• Juicy Tandoori Chicken", "• Fragrant Chicken Tikka", "• Chef's Special Grills")),
        MenuPreviewCategory("🍛 Indian Mains", "Rich slow-cooked traditional recipes", listOf("• Butter Paneer Masala", "• Smokey Dal Tadka/Fry", "• Aromatics Kadai Paneer"))
      )

      Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
      ) {
        previewCategories.forEach { cat ->
          Card(
            modifier = Modifier
              .fillMaxWidth()
              .clickable { onNavigateTo(Screen.MENU) }
              .testTag("preview_card_${cat.title.filter { it.isLetter() }}"),
            colors = CardDefaults.cardColors(containerColor = SeroSurface),
            border = BorderStroke(1.dp, SeroAccent.copy(alpha = 0.25f))
          ) {
            Box(
              modifier = Modifier
                .fillMaxWidth()
                .drawBehind {
                  // Drawing a matte gold short top border (3px) as requested
                  drawRect(
                    color = SeroAccent,
                    topLeft = Offset.Zero,
                    size = Size(size.width, 6f)
                  )
                }
                .padding(18.dp)
            ) {
              Column {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                  text = cat.title,
                  style = MaterialTheme.typography.titleMedium,
                  color = SeroAccent,
                  fontWeight = FontWeight.Bold
                )
                Text(
                  text = cat.subtitle,
                  style = MaterialTheme.typography.labelSmall,
                  color = SeroMuted
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                cat.items.forEach { sample ->
                  Text(
                    text = sample,
                    style = MaterialTheme.typography.bodyMedium,
                    color = SeroNeutral.copy(alpha = 0.9f),
                    modifier = Modifier.padding(vertical = 2.dp)
                  )
                }
                
                Spacer(modifier = Modifier.height(12.dp))
                
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                  Text(
                    text = "View Full Menu",
                    style = MaterialTheme.typography.labelLarge,
                    color = SeroAccent
                  )
                  Icon(
                    imageVector = Icons.Filled.ArrowForward,
                    contentDescription = null,
                    tint = SeroAccent,
                    modifier = Modifier.size(14.dp)
                  )
                }
              }
            }
          }
        }
      }
    }

    SeroGoldDivider()

    // 4. AMBIENCE GALLERY
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = 24.dp)
    ) {
      Text(
        text = "Step Inside Sero",
        style = MaterialTheme.typography.displayMedium,
        color = SeroNeutral,
        modifier = Modifier.padding(horizontal = 24.dp)
      )
      Text(
        text = "Mood lighting. Plush seating. A bar that means business.",
        style = MaterialTheme.typography.bodyMedium,
        color = SeroMuted,
        modifier = Modifier.padding(horizontal = 24.dp, vertical = 2.dp)
      )

      Spacer(modifier = Modifier.height(18.dp))

      // Cozy Ambience Slides with simulated premium illustrations
      LazyRow(
        contentPadding = PaddingValues(horizontal = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
      ) {
        val galleryData = listOf(
          GalleryItem("Cocktail Bar Counter", "Mosaicked bar lit in calming violet and warm amber glow with modern round bar stools.", Color(0xFF160E2A)),
          GalleryItem("Premium Dining Hall", "Cozy brick-orange leather booths set alongside premium dark stone tops for perfect group meetings.", Color(0xFF2A160E)),
          GalleryItem("The Window Panoramic Vista", "Floor-to-ceiling panoramic glass facade looking out over Airport Road, letting sunset rays bathe the lounge.", Color(0xFF0F1E2A)),
          GalleryItem("Perfect Cocktail Shots", "Handicrafted shots perfectly styled on textured service trays underneath premium task spots.", Color(0xFF1E2812))
        )

        items(galleryData) { item ->
          Card(
            modifier = Modifier
              .width(280.dp)
              .height(310.dp),
            colors = CardDefaults.cardColors(containerColor = SeroSurface),
            border = BorderStroke(1.dp, SeroAccent.copy(alpha = 0.2f))
          ) {
            Column {
              // Simulated high fidelity visual placeholder in Compose Canvas
              Canvas(modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
                .background(item.placeholderColor)) {
                
                val w = size.width
                val h = size.height

                // Draw abstract architectural details to represent Sero interior structure
                drawRect(
                  brush = Brush.verticalGradient(
                    listOf(Color.Black.copy(alpha = 0.7f), Color.Transparent),
                    startY = 0f,
                    endY = h
                  )
                )

                // Render beautiful lighting outlines:
                drawCircle(
                  brush = Brush.radialGradient(
                    colors = listOf(SeroAccent.copy(alpha = 0.3f), Color.Transparent),
                    radius = w * 0.4f
                  ),
                  center = Offset(w * 0.5f, h * 0.5f)
                )

                // Architectural glass facade grid mock
                for (x in 20..w.toInt() step 50) {
                  drawLine(
                    color = SeroAccent.copy(alpha = 0.15f),
                    start = Offset(x.toFloat(), 0f),
                    end = Offset(x.toFloat(), h),
                    strokeWidth = 1f
                  )
                }
                
                // Overlay title card
                drawCircle(
                  color = SeroAccent,
                  radius = 8f,
                  center = Offset(w * 0.5f, h * 0.8f),
                  style = Stroke(width = 2f)
                )
              }
              
              Column(modifier = Modifier.padding(16.dp)) {
                Text(
                  text = item.title,
                  style = MaterialTheme.typography.titleMedium,
                  color = SeroAccent,
                  fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                  text = item.desc,
                  style = MaterialTheme.typography.bodyMedium,
                  color = SeroNeutral.copy(alpha = 0.85f),
                  maxLines = 4
                )
              }
            }
          }
        }
      }
    }

    SeroGoldDivider()

    // 5. INSTAGRAM EMBED BLOCK
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(24.dp)
    ) {
      Text(
        text = "@serobarindore on Instagram",
        style = MaterialTheme.typography.displayMedium,
        color = SeroNeutral
      )
      Text(
        text = "Follow us for the latest vibes, special nights, and cocktail inspiration.",
        style = MaterialTheme.typography.bodyMedium,
        color = SeroMuted
      )

      Spacer(modifier = Modifier.height(18.dp))

      // 6 image mockup (3x2 grid)
      Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        val instaItems = listOf(
          listOf("🍹 Special Mixology Vibe", "🍻 Thursday Night Beat", "🥩 Slow Grills Setup"),
          listOf("🍷 Panoramic Sunset Rays", "🍟 Chef's Bar Bites", "⚜️ Golden shield emblem")
        )

        instaItems.forEach { row ->
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            row.forEach { prompt ->
              Box(
                modifier = Modifier
                  .weight(1f)
                  .aspectRatio(1f)
                  .background(SeroSurface, RoundedCornerShape(8.dp))
                  .border(0.5.dp, SeroAccent.copy(alpha = 0.25f), RoundedCornerShape(8.dp))
                  .clickable { openInstagram(context) }
                  .padding(8.dp)
              ) {
                // Instgram post icon
                Icon(
                  imageVector = Icons.Filled.PhotoCamera,
                  contentDescription = null,
                  tint = SeroAccent.copy(alpha = 0.25f),
                  modifier = Modifier
                    .size(28.dp)
                    .align(Alignment.Center)
                )
                
                Text(
                  text = prompt,
                  fontSize = 10.sp,
                  color = SeroAccent,
                  fontWeight = FontWeight.SemiBold,
                  modifier = Modifier.align(Alignment.BottomCenter),
                  textAlign = TextAlign.Center
                )
              }
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(16.dp))

      Button(
        onClick = { openInstagram(context) },
        colors = ButtonDefaults.buttonColors(containerColor = SeroSurface),
        border = BorderStroke(1.dp, SeroAccent),
        modifier = Modifier.fillMaxWidth()
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Icon(Icons.Filled.Camera, contentDescription = null, tint = SeroAccent)
          Text("Follow on Instagram", style = MaterialTheme.typography.bodyMedium, color = SeroAccent)
        }
      }
    }

    SeroGoldDivider()

    // 6. GUEST REVIEWS
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(24.dp)
    ) {
      Text(
        text = "What Our Guests Say",
        style = MaterialTheme.typography.displayMedium,
        color = SeroNeutral
      )
      Spacer(modifier = Modifier.height(18.dp))

      val reviews = listOf(
        Review(
          "YV",
          "Yadvendra Yadav",
          "A great place to unwind with friends. The atmosphere is fantastic, the mosaic lights are top-tier, and the staff make you feel genuinely welcome at every turn."
        ),
        Review(
          "HK",
          "Harish Kadwane",
          "Nice attentive staff, very good prompt service — and the primary location in Kalani Nagar is easy to find. Great premium experience overall!"
        ),
        Review(
          "RM",
          "Rahhul Malviya",
          "Good place for occasional drinks and casual get-togethers with family or colleagues. Perfect for a laid-back evening out."
        )
      )

      Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
      ) {
        reviews.forEach { r ->
          Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = SeroSurface),
            border = BorderStroke(1.dp, SeroAccent.copy(alpha = 0.15f))
          ) {
            Column(
              modifier = Modifier.padding(18.dp)
            ) {
              // 4.2 Stars visual rating row
              SeroStarRating(r.rating)

              Spacer(modifier = Modifier.height(10.dp))

              Text(
                text = "\"${r.text}\"",
                style = MaterialTheme.typography.bodyLarge,
                color = SeroNeutral.copy(alpha = 0.9f)
              )

              Spacer(modifier = Modifier.height(16.dp))

              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
              ) {
                // Initial circle
                Box(
                  modifier = Modifier
                    .size(40.dp)
                    .background(Color(0xFF262013), CircleShape)
                    .border(1.dp, SeroAccent, CircleShape),
                  contentAlignment = Alignment.Center
                ) {
                  Text(
                    text = r.initials,
                    color = SeroAccent,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                  )
                }

                Column {
                  Text(
                    text = r.name,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = SeroNeutral
                  )
                  Text(
                    text = "Local Guide · Google Reviews",
                    style = MaterialTheme.typography.labelSmall,
                    color = SeroMuted
                  )
                }
              }
            }
          }
        }
      }
    }

    // 7. CALL TO ACTION BANNER (Call & Directions)
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .background(SeroSurface)
        .border(width = 1.dp, color = SeroAccent.copy(alpha = 0.5f))
        .padding(32.dp),
      contentAlignment = Alignment.Center
    ) {
      Column(
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        Text(
          text = "Ready for a Night to Remember?",
          style = MaterialTheme.typography.displayMedium,
          textAlign = TextAlign.Center,
          color = SeroAccent
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Text(
          text = "Walk in, or call ahead — we'll make sure your table is waiting.",
          style = MaterialTheme.typography.bodyLarge,
          color = SeroNeutral.copy(alpha = 0.8f),
          textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
          Button(
            onClick = { dialPhone(context) },
            modifier = Modifier.weight(1f),
            colors = ButtonDefaults.buttonColors(containerColor = SeroAccent)
          ) {
            Icon(Icons.Filled.Phone, contentDescription = null, tint = SeroBackground)
            Spacer(modifier = Modifier.width(6.dp))
            Text("Call Us Now", color = SeroBackground, fontWeight = FontWeight.Bold)
          }

          OutlinedButton(
            onClick = { openMaps(context) },
            modifier = Modifier.weight(1f),
            border = BorderStroke(1.dp, SeroAccent),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = SeroAccent)
          ) {
            Icon(Icons.Filled.Directions, contentDescription = null, tint = SeroAccent)
            Spacer(modifier = Modifier.width(6.dp))
            Text("Get Directions", color = SeroAccent, fontWeight = FontWeight.Bold)
          }
        }
      }
    }

    // FOOTER
    FooterSection(onNavigateTo = onNavigateTo)
  }
}

@Composable
fun FooterSection(
  onNavigateTo: (Screen) -> Unit
) {
  val context = LocalContext.current

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .background(Color(0xFF070707))
      .padding(24.dp)
  ) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
      SeroLionLogo(badgeSize = 0.8f)
      Column {
        Text(
          text = "SERO BAR & RESTAURANT",
          style = MaterialTheme.typography.labelLarge,
          color = SeroAccent,
          fontWeight = FontWeight.Bold
        )
        Text(
          text = "Indore's finest destination.",
          style = MaterialTheme.typography.labelSmall,
          color = SeroMuted
        )
      }
    }

    Spacer(modifier = Modifier.height(20.dp))
    SeroGoldDivider()
    Spacer(modifier = Modifier.height(20.dp))

    // Contact Column Info
    Text(
      text = "Location & Hours",
      style = MaterialTheme.typography.titleMedium,
      color = SeroAccent
    )
    Spacer(modifier = Modifier.height(6.dp))
    Text(
      text = "1st Floor, 622, Airport Rd,\nMahavir Kripa Avenue, Kalani Nagar,\nIndore, MP 452005",
      style = MaterialTheme.typography.bodyMedium,
      color = SeroNeutral.copy(alpha = 0.7f),
      lineHeight = 20.sp
    )
    Spacer(modifier = Modifier.height(8.dp))
    Text(
      text = "Phone: +91 93992 45620",
      style = MaterialTheme.typography.bodyMedium,
      color = SeroAccent
    )
    Text(
      text = "Hours: Open Daily, Closes 11:30 PM",
      style = MaterialTheme.typography.bodyMedium,
      color = SeroMuted
    )

    Spacer(modifier = Modifier.height(24.dp))
    SeroGoldDivider()
    Spacer(modifier = Modifier.height(16.dp))

    Text(
      text = "© 2026 Sero Bar & Restaurant. All rights reserved.",
      style = MaterialTheme.typography.labelSmall,
      color = SeroMuted,
      modifier = Modifier.fillMaxWidth(),
      textAlign = TextAlign.Center
    )
    
    Spacer(modifier = Modifier.height(56.dp)) // Extra pad for bottom navbar
  }
}

// Data models
data class StatItem(val icon: String, val stat: String, val label: String)
data class MenuPreviewCategory(val title: String, val subtitle: String, val items: List<String>)
data class GalleryItem(val title: String, val desc: String, val placeholderColor: Color)
data class Review(val initials: String, val name: String, val text: String, val rating: Double = 4.2)
