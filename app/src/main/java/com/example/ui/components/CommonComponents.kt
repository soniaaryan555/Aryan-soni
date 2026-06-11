package com.example.ui.components

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarHalf
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

/**
 * Custom Canvas-drawn premium Sero Lion Shield logo.
 * Highly detailed dark gold brand identity.
 */
@Composable
fun SeroLionLogo(
  modifier: Modifier = Modifier,
  badgeSize: Float = 1f
) {
  Canvas(modifier = modifier.size((48 * badgeSize).dp)) {
    val w = size.width
    val h = size.height

    // Draw Gold Shield Outline
    val shieldPath = Path().apply {
      moveTo(w / 2, h * 0.15f)
      lineTo(w * 0.15f, h * 0.32f)
      lineTo(w * 0.15f, h * 0.62f)
      quadraticTo(w * 0.15f, h * 0.82f, w / 2, h * 0.93f)
      quadraticTo(w * 0.85f, h * 0.82f, w * 0.85f, h * 0.62f)
      lineTo(w * 0.85f, h * 0.32f)
      close()
    }
    
    // Draw outer gold stroke
    drawPath(
      path = shieldPath,
      color = SeroAccent,
      style = Stroke(width = 4f * badgeSize, cap = StrokeCap.Round)
    )

    // Inner gold shield glow fill
    drawPath(
      path = shieldPath,
      color = SeroBackground,
    )

    // Draw inside layout crest shapes
    val crownPath = Path().apply {
      moveTo(w * 0.38f, h * 0.12f)
      lineTo(w * 0.42f, h * 0.18f)
      lineTo(w * 0.50f, h * 0.15f)
      lineTo(w * 0.58f, h * 0.18f)
      lineTo(w * 0.62f, h * 0.12f)
      lineTo(w * 0.56f, h * 0.11f)
      lineTo(w * 0.50f, h * 0.13f)
      lineTo(w * 0.44f, h * 0.11f)
      close()
    }
    drawPath(path = crownPath, color = SeroGoldLight)

    // Stylized Mane / Ears
    val manePath = Path().apply {
      moveTo(w * 0.38f, h * 0.42f)
      lineTo(w * 0.50f, h * 0.31f)
      lineTo(w * 0.62f, h * 0.42f)
      lineTo(w * 0.58f, h * 0.48f)
      lineTo(w * 0.50f, h * 0.44f)
      lineTo(w * 0.42f, h * 0.48f)
      close()
    }
    drawPath(path = manePath, color = SeroAccent)

    // Nose
    val nosePath = Path().apply {
      moveTo(w * 0.50f, h * 0.46f)
      lineTo(w * 0.45f, h * 0.56f)
      lineTo(w * 0.55f, h * 0.56f)
      close()
    }
    drawPath(path = nosePath, color = SeroGoldLight)

    // Snout
    val snoutPath = Path().apply {
      moveTo(w * 0.47f, h * 0.56f)
      lineTo(w * 0.45f, h * 0.65f)
      lineTo(w * 0.50f, h * 0.62f)
      lineTo(w * 0.55f, h * 0.65f)
      lineTo(w * 0.53f, h * 0.56f)
      close()
    }
    drawPath(path = snoutPath, color = SeroAccent)

    // Eyes
    drawCircle(color = SeroNeutral, radius = 2.5f * badgeSize, center = Offset(w * 0.44f, h * 0.49f))
    drawCircle(color = SeroNeutral, radius = 2.5f * badgeSize, center = Offset(w * 0.56f, h * 0.49f))
  }
}

/**
 * Beautiful Glassmorphic Translucent Card reflecting Sero's luxury design theme.
 */
@Composable
fun SeroGlassCard(
  modifier: Modifier = Modifier,
  borderThickness: Float = 1f,
  content: @Composable ColumnScope.() -> Unit
) {
  Box(
    modifier = modifier
      .clip(RoundedCornerShape(12.dp))
      .background(SeroSurface.copy(alpha = 0.85f))
      .border(
        width = borderThickness.dp,
        color = SeroAccent.copy(alpha = 0.32f),
        shape = RoundedCornerShape(12.dp)
      )
      .padding(16.dp)
  ) {
    Column {
      content()
    }
  }
}

/**
 * Rating star row showing gold stars precisely up to 5 stars.
 */
@Composable
fun SeroStarRating(rating: Double) {
  Row {
    val fullStars = rating.toInt()
    val hasHalf = rating - fullStars >= 0.2

    for (i in 1..5) {
      if (i <= fullStars) {
        Icon(
          imageVector = Icons.Filled.Star,
          contentDescription = "Star $i",
          tint = SeroAccent,
          modifier = Modifier.size(16.dp)
        )
      } else if (i == fullStars + 1 && hasHalf) {
        Icon(
          imageVector = Icons.Filled.StarHalf,
          contentDescription = "Half Star",
          tint = SeroAccent,
          modifier = Modifier.size(16.dp)
        )
      } else {
        Icon(
          imageVector = Icons.Filled.Star,
          contentDescription = "Empty Star",
          tint = SeroMuted.copy(alpha = 0.4f),
          modifier = Modifier.size(16.dp)
        )
      }
    }
  }
}

/**
 * Subtle Shimmer outline underline for transitions
 */
@Composable
fun SeroGoldDivider(modifier: Modifier = Modifier) {
  Box(
    modifier = modifier
      .fillMaxWidth()
      .height(1.dp)
      .background(
        brush = Brush.horizontalGradient(
          colors = listOf(
            Color.Transparent,
            SeroAccent,
            SeroGoldLight,
            SeroAccent,
            Color.Transparent
          )
        )
      )
  )
}

/**
 * Launch phone intent to dial Sero Bar & Restaurant
 */
fun dialPhone(context: Context, number: String = "+919399245620") {
  try {
    val intent = Intent(Intent.ACTION_DIAL).apply {
      data = Uri.parse("tel:$number")
    }
    context.startActivity(intent)
  } catch (e: Exception) {
    Toast.makeText(context, "Could not launch dialer: ${e.message}", Toast.LENGTH_SHORT).show()
  }
}

/**
 * Launch Maps intent to Sero Bar location in Kalani Nagar
 */
fun openMaps(context: Context) {
  try {
    // Sero Bar Indore coordinates approximate or link
    val mapUri = Uri.parse("geo:22.7234,75.8214?q=Sero+Bar+%26+Restaurant+Kalani+Nagar+Indore")
    val intent = Intent(Intent.ACTION_VIEW, mapUri).apply {
      setPackage("com.google.android.apps.maps")
    }
    context.startActivity(intent)
  } catch (e: Exception) {
    try {
      val browserUri = Uri.parse("https://goo.gl/maps/bJZV94M6yU66SMyZ9") // Fallback
      context.startActivity(Intent(Intent.ACTION_VIEW, browserUri))
    } catch (e2: Exception) {
      Toast.makeText(context, "Could not open map: ${e2.message}", Toast.LENGTH_SHORT).show()
    }
  }
}

/**
 * Open Sero Bar on Swiggy
 */
fun openSwiggy(context: Context) {
  try {
    val swiggyIntent = Intent(
      Intent.ACTION_VIEW,
      Uri.parse("https://www.swiggy.com/restaurants/sero-airport-road-kalani-nagar-indore-674391")
    )
    context.startActivity(swiggyIntent)
  } catch (e: Exception) {
    Toast.makeText(context, "Swiggy not available", Toast.LENGTH_SHORT).show()
  }
}

/**
 * Open Instagram feed
 */
fun openInstagram(context: Context) {
  try {
    val instagramIntent = Intent(
      Intent.ACTION_VIEW,
      Uri.parse("https://www.instagram.com/serobarindore/")
    )
    context.startActivity(instagramIntent)
  } catch (e: Exception) {
    Toast.makeText(context, "Instagram not installed", Toast.LENGTH_SHORT).show()
  }
}
