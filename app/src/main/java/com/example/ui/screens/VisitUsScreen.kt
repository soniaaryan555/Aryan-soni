package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.*
import com.example.ui.theme.*

@Composable
fun VisitUsScreen() {
  val context = LocalContext.current
  val scrollState = rememberScrollState()

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(SeroBackground)
      .verticalScroll(scrollState)
  ) {
    // Edge to edge spacer
    Spacer(modifier = Modifier.statusBarsPadding())

    // HERO
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .height(140.dp)
        .drawBehind {
          drawRect(
            brush = Brush.verticalGradient(
              colors = listOf(Color(0xFF131A1C), Color(0xFF0A0A0A))
            )
          )
        },
      contentAlignment = Alignment.Center
    ) {
      Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
          text = "FIND US",
          style = MaterialTheme.typography.labelLarge,
          color = SeroAccent
        )
        Text(
          text = "Visit Us in Kalani Nagar",
          style = MaterialTheme.typography.displayMedium,
          color = SeroNeutral
        )
      }
    }

    SeroGoldDivider()

    // CONTACT & HOURS (Two column simulation on scroll)
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(24.dp),
      verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
      
      // LEFT - INFO CARD
      Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = SeroSurface),
        border = BorderStroke(1.dp, SeroAccent.copy(alpha = 0.25f))
      ) {
        Column(modifier = Modifier.padding(20.dp)) {
          Text(
            text = "Location Information",
            style = MaterialTheme.typography.titleLarge,
            color = SeroAccent,
            fontWeight = FontWeight.Bold
          )
          
          Spacer(modifier = Modifier.height(16.dp))

          val infoRowList = listOf(
            InfoItem(Icons.Filled.Place, "📍 Address", "1st Floor, 622, Airport Rd, Mahavir Kripa Avenue, Kalani Nagar, Indore, MP 452005"),
            InfoItem(Icons.Filled.Call, "📞 Phone", "+91 93992 45620"),
            InfoItem(Icons.Filled.Schedule, "🕐 Hours", "Open Daily · Closes 11:30 PM"),
            InfoItem(Icons.Filled.Payment, "💳 Price Range", "₹400 – ₹1,400 per person"),
            InfoItem(Icons.Filled.DinnerDining, "🪑 Options", "Dine-in · Takeaway · Delivery available")
          )

          infoRowList.forEachIndexed { i, item ->
            Row(
              modifier = Modifier.padding(vertical = 8.dp),
              verticalAlignment = Alignment.Top,
              horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
              Icon(
                imageVector = item.icon,
                contentDescription = null,
                tint = SeroAccent,
                modifier = Modifier.size(20.dp)
              )
              Column {
                Text(
                  text = item.label,
                  style = MaterialTheme.typography.labelSmall,
                  color = SeroMuted
                )
                Text(
                  text = item.value,
                  style = MaterialTheme.typography.bodyMedium,
                  color = SeroNeutral.copy(alpha = 0.9f),
                  lineHeight = 18.sp
                )
              }
            }
            if (i < infoRowList.lastIndex) {
              Divider(color = SeroAccent.copy(alpha = 0.1f), thickness = 0.5.dp)
            }
          }

          Spacer(modifier = Modifier.height(20.dp))

          // 3 reservation/delivery buttons
          Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Button(
              onClick = { dialPhone(context) },
              modifier = Modifier
                .fillMaxWidth()
                .height(44.dp)
                .testTag("visit_call_btn"),
              colors = ButtonDefaults.buttonColors(containerColor = SeroAccent)
            ) {
              Icon(Icons.Filled.Call, contentDescription = null, tint = SeroBackground, modifier = Modifier.size(16.dp))
              Spacer(modifier = Modifier.width(8.dp))
              Text("Call Now (+91 93992 45620)", color = SeroBackground, fontWeight = FontWeight.Bold)
            }

            OutlinedButton(
              onClick = { openMaps(context) },
              modifier = Modifier
                .fillMaxWidth()
                .height(44.dp)
                .testTag("visit_maps_btn"),
              border = BorderStroke(1.dp, SeroAccent),
              colors = ButtonDefaults.outlinedButtonColors(contentColor = SeroAccent)
            ) {
              Icon(Icons.Filled.Directions, contentDescription = null, tint = SeroAccent, modifier = Modifier.size(16.dp))
              Spacer(modifier = Modifier.width(8.dp))
              Text("Get Directions (Google Maps)", color = SeroAccent)
            }

            Button(
              onClick = { openSwiggy(context) },
              modifier = Modifier
                .fillMaxWidth()
                .height(44.dp)
                .testTag("visit_swiggy_btn"),
              colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF5200)) // Swiggy Orange
            ) {
              Text("🛵 Order on Swiggy", color = Color.White, fontWeight = FontWeight.Bold)
            }
          }
        }
      }

      // RIGHT - INTERACTIVE VECTOR MOCK MAP DRAWING
      // Renders the exact location details in physical, high-contrast, beautiful styling!
      Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = SeroSurface),
        border = BorderStroke(1.dp, SeroAccent.copy(alpha = 0.25f))
      ) {
        Column(modifier = Modifier.padding(18.dp)) {
          Text(
            text = "Sero Vector Locator",
            style = MaterialTheme.typography.titleMedium,
            color = SeroAccent,
            fontWeight = FontWeight.Bold
          )
          Text(
            text = "Located above Airport Road, opposite Mahavir Kripa",
            style = MaterialTheme.typography.labelSmall,
            color = SeroMuted
          )
          
          Spacer(modifier = Modifier.height(12.dp))

          // Draw the custom vector map inside Compose Canvas
          Box(
            modifier = Modifier
              .fillMaxWidth()
              .height(260.dp)
              .clip(RoundedCornerShape(8.dp))
              .background(Color(0xFF070707))
              .border(0.5.dp, SeroAccent.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
          ) {
            val infiniteTransition = rememberInfiniteTransition()
            val pulseAlpha by infiniteTransition.animateFloat(
              initialValue = 0.4f,
              targetValue = 1f,
              animationSpec = infiniteRepeatable(
                animation = tween(1200, easing = LinearEasing),
                repeatMode = RepeatMode.Reverse
              )
            )

            Canvas(modifier = Modifier.fillMaxSize()) {
              val w = size.width
              val h = size.height

              // Draw Grid Lines (Map grid design)
              for (i in 0..w.toInt() step 40) {
                drawLine(
                  color = Color(0xFF161513),
                  start = Offset(i.toFloat(), 0f),
                  end = Offset(i.toFloat(), h),
                  strokeWidth = 1f
                )
              }
              for (j in 0..h.toInt() step 40) {
                drawLine(
                  color = Color(0xFF161513),
                  start = Offset(0f, j.toFloat()),
                  end = Offset(w, j.toFloat()),
                  strokeWidth = 1f
                )
              }

              // Draw Main Street "Airport Road" diagonal thick axis
              val roadColor = Color(0xFF1A1A1A)
              drawLine(
                color = roadColor,
                start = Offset(0f, h * 0.7f),
                end = Offset(w, h * 0.3f),
                strokeWidth = 56f
              )
              // Road Center line
              drawLine(
                color = Color(0xFF423B2D),
                start = Offset(0f, h * 0.7f),
                end = Offset(w, h * 0.3f),
                strokeWidth = 2f
              )

              // Draw "Kalani Nagar" side cross road
              drawLine(
                color = roadColor,
                start = Offset(w * 0.45f, 0f),
                end = Offset(w * 0.55f, h),
                strokeWidth = 44f
              )

              // Draw "Mahavir Kripa Ave" building outline blocks
              drawRoundRect(
                color = Color(0xFF262524),
                topLeft = Offset(w * 0.1f, h * 0.15f),
                size = Size(w * 0.25f, h * 0.22f),
                cornerRadius = CornerRadius(8f)
              )
              
              // Draw "Sero Bar & Restaurant" Building block
              drawRoundRect(
                color = SeroSurface,
                topLeft = Offset(w * 0.6f, h * 0.45f),
                size = Size(w * 0.3f, h * 0.25f),
                cornerRadius = CornerRadius(8f)
              )
              drawRoundRect(
                color = SeroAccent,
                topLeft = Offset(w * 0.6f, h * 0.45f),
                size = Size(w * 0.3f, h * 0.25f),
                cornerRadius = CornerRadius(8f),
                style = Stroke(width = 2f)
              )

              // Text markers (Airport Road label)
              // Just draw lines representing labels since we can use Canvas Text if needed, or simply let shapes guide us

              // Red restaurant pinpoint indicator + gold glowing pulse!
              val PinOffset = Offset(w * 0.75f, h * 0.55f)
              
              // Pulsating radar beacon concentric circles
              drawCircle(
                color = SeroAccent.copy(alpha = 0.2f * pulseAlpha),
                radius = 48f,
                center = PinOffset
              )
              drawCircle(
                color = SeroAccent.copy(alpha = 0.4f * pulseAlpha),
                radius = 28f,
                center = PinOffset
              )
              
              // Core pinpoint
              drawCircle(
                color = Color.Red,
                radius = 12f,
                center = PinOffset
              )
              drawCircle(
                color = SeroAccent,
                radius = 6f,
                center = PinOffset
              )
            }

            // Labels placed direct as absolute Composables in Box
            Text(
              "AIRPORT ROAD",
              fontSize = 11.sp,
              color = SeroMuted,
              fontWeight = FontWeight.Bold,
              modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 32.dp, bottom = 44.dp)
            )

            Text(
              "KALANI NAGAR",
              fontSize = 10.sp,
              color = SeroMuted,
              fontWeight = FontWeight.Bold,
              modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 12.dp)
            )

            // Building label
            Box(
              modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 56.dp, bottom = 24.dp)
                .background(SeroBackground, RoundedCornerShape(4.dp))
                .border(0.5.dp, SeroAccent, RoundedCornerShape(4.dp))
                .padding(horizontal = 6.dp, vertical = 2.dp)
            ) {
              Text("SERO (1st Floor)", fontSize = 11.sp, color = SeroAccent, fontWeight = FontWeight.Bold)
            }
          }
        }
      }

      // POPULAR TIMES HINT
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .clip(RoundedCornerShape(8.dp))
          .background(Color(0xFF0F1E2A))
          .border(0.5.dp, Color(0xFF4AB0C9).copy(alpha = 0.4f), RoundedCornerShape(8.dp))
          .padding(18.dp)
      ) {
        Row(
          horizontalArrangement = Arrangement.spacedBy(12.dp),
          verticalAlignment = Alignment.Top
        ) {
          Text("📊", fontSize = 24.sp)
          Column {
            Text(
              "Popular Times Advice",
              style = MaterialTheme.typography.titleMedium,
              color = Color(0xFF4AC0C9),
              fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
              "Thursdays, Saturdays, and Sundays are completely buzzing! Arrive by 8:00 PM for the optimal seating experience. We are generally quieter in the late afternoon if you prefer a relaxed private lounge setting.",
              style = MaterialTheme.typography.bodyMedium,
              color = SeroNeutral.copy(alpha = 0.85f),
              lineHeight = 18.sp
            )
          }
        }
      }

      // FINAL CTA
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .background(Color(0xFF0A0A0A))
          .border(width = 1.dp, color = SeroAccent, shape = RoundedCornerShape(12.dp))
          .padding(24.dp),
        contentAlignment = Alignment.Center
      ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
          Text(
            text = "Your Table is Waiting.",
            style = MaterialTheme.typography.displayMedium,
            color = SeroNeutral,
            textAlign = TextAlign.Center
          )
          Spacer(modifier = Modifier.height(8.dp))
          Text(
            text = "Walk in tonight or book ahead securely via phone booking.",
            style = MaterialTheme.typography.bodyMedium,
            color = SeroMuted
          )
          Spacer(modifier = Modifier.height(18.dp))
          Button(
            onClick = { dialPhone(context) },
            colors = ButtonDefaults.buttonColors(containerColor = SeroAccent),
            modifier = Modifier.height(48.dp)
          ) {
            Icon(Icons.Filled.Phone, contentDescription = null, tint = SeroBackground)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Reserve via Phone", color = SeroBackground, fontWeight = FontWeight.Bold)
          }
        }
      }
    }

    Spacer(modifier = Modifier.height(100.dp))
  }
}

// Data holder
data class InfoItem(val icon: androidx.compose.ui.graphics.vector.ImageVector, val label: String, val value: String)
