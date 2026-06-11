package com.example.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.SeroGoldDivider
import com.example.ui.components.SeroLionLogo
import com.example.ui.theme.*

@Composable
fun AboutScreen() {
  val scrollState = rememberScrollState()

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(SeroBackground)
      .verticalScroll(scrollState)
  ) {
    // Spacer for status bar safety
    Spacer(modifier = Modifier.statusBarsPadding())

    // SPLIT DESIGN HERO Block (Tablet/Device split emulation row)
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(24.dp)
    ) {
      Text(
        text = "THE STORY BEHIND SERO",
        style = MaterialTheme.typography.labelLarge,
        color = SeroAccent
      )
      
      Spacer(modifier = Modifier.height(8.dp))
      
      Text(
        text = "Sero Bar & Restaurant",
        style = MaterialTheme.typography.displayMedium,
        color = SeroNeutral
      )

      Spacer(modifier = Modifier.height(16.dp))

      // Simulated Split Layout (Left story text, right decorative mood canvas)
      Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
      ) {
        // Decorative Mood Canvas
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .clip(RoundedCornerShape(12.dp))
            .drawBehind {
              // Draw deep elegant velvet/gold gradient
              drawRect(
                brush = Brush.linearGradient(
                  colors = listOf(Color(0xFF23101E), Color(0xFF131A12)),
                  start = Offset.Zero,
                  end = Offset(size.width, size.height)
                )
              )
              // Draw layered artistic gold shield outlines representing local heritage
              drawCircle(
                color = SeroAccent.copy(alpha = 0.2f),
                radius = size.height * 0.4f,
                center = Offset(size.width * 0.2f, size.height * 0.6f)
              )
              drawCircle(
                color = SeroAccent.copy(alpha = 0.15f),
                radius = size.height * 0.6f,
                center = Offset(size.width * 0.5f, size.height * 0.4f)
              )
            },
          contentAlignment = Alignment.Center
        ) {
          SeroLionLogo(badgeSize = 1.4f)
        }

        // Story narrative paragraphs
        Text(
          text = "Sero Bar & Restaurant was born from a simple belief — that great golden evenings deserve great beautiful spaces. Located in the energetic heart of Kalani Nagar, Indore, we first opened our doors to create a premium, cozy sanctuary for those who value quality mixology, custom local culinary setups, and humble genuine hospitality.",
          style = MaterialTheme.typography.bodyLarge,
          lineHeight = 22.sp,
          color = SeroNeutral.copy(alpha = 0.85f)
        )

        Text(
          text = "Our active cocktail bar is loaded with an impressive range of premium aged spirits, handcrafted local signatures, and clean refreshing dynamic mocktails. Our custom Indore kitchen draws pure inspiration from bold Indian dishes and crowd-pleasing globetrotter bar classics — cooked with meticulous care at every single coordinate.",
          style = MaterialTheme.typography.bodyLarge,
          lineHeight = 22.sp,
          color = SeroNeutral.copy(alpha = 0.85f)
        )

        Text(
          text = "From our violet-toned mosaicked bar island under dim spot bulbs to the sun-bathed brown leather sofa bays hugging our glass facade, every coordinate of Sero was carefully styled by hand to make your weekend visit feel genuinely elite. We're not just another local spot — we're some story in the making.",
          style = MaterialTheme.typography.bodyLarge,
          lineHeight = 22.sp,
          color = SeroNeutral.copy(alpha = 0.85f)
        )
      }
    }

    SeroGoldDivider()

    // VALUES GRID (3 Cards)
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(24.dp)
    ) {
      Text(
        text = "Our Culinary Pillars",
        style = MaterialTheme.typography.displayMedium,
        color = SeroNeutral
      )
      Text(
        text = "Adhering strictly to uncompromised gourmet excellence",
        style = MaterialTheme.typography.bodyMedium,
        color = SeroMuted
      )

      Spacer(modifier = Modifier.height(20.dp))

      val pillars = listOf(
        Pillar(
          "🥃",
          "Premium Craft",
          "Expertly crafted drinks, single malt blends, and fresh, organic garnish ingredients prepared custom per table."
        ),
        Pillar(
          "🌟",
          "Warm Hospitality",
          "Humble, attentive lounge captains and mixers who know your favorite custom mixes and make you feel at home."
        ),
        Pillar(
          "🏙️",
          "Great Ambiance",
          "Custom violet neon arrays, leather dining alcoves, and a panoramic windows facade that keeps the vibe just right."
        )
      )

      Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
      ) {
        pillars.forEach { p ->
          Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = SeroSurface),
            border = BorderStroke(0.5.dp, SeroAccent.copy(alpha = 0.25f))
          ) {
            Row(
              modifier = Modifier.padding(20.dp),
              verticalAlignment = Alignment.Top,
              horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
              Text(text = p.emoji, fontSize = 28.sp)
              Column {
                Text(
                  text = p.title,
                  style = MaterialTheme.typography.titleLarge,
                  color = SeroAccent,
                  fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                  text = p.desc,
                  style = MaterialTheme.typography.bodyMedium,
                  color = SeroNeutral.copy(alpha = 0.8f),
                  lineHeight = 18.sp
                )
              }
            }
          }
        }
      }
    }

    // EXTRA EMBLEM / SIGNATURE PANEL as requested
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .background(Color(0xFF040404))
        .border(width = 0.5.dp, color = SeroAccent.copy(alpha = 0.15f))
        .padding(48.dp),
      contentAlignment = Alignment.Center
    ) {
      Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        // Glowing brand emblem
        Box(
          modifier = Modifier
            .background(Color(0xFF0C0A06), RoundedCornerShape(100.dp))
            .border(1.dp, SeroAccent, RoundedCornerShape(100.dp))
            .padding(16.dp)
        ) {
          SeroLionLogo(badgeSize = 1.2f)
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
          text = "Strength · Style · Service",
          style = MaterialTheme.typography.labelLarge,
          color = SeroAccent,
          letterSpacing = 4.sp
        )
        
        Text(
          text = "The Sero Golden Lion Garantee",
          style = MaterialTheme.typography.labelSmall,
          color = SeroMuted
        )
      }
    }

    Spacer(modifier = Modifier.height(100.dp))
  }
}

data class Pillar(val emoji: String, val title: String, val desc: String)
