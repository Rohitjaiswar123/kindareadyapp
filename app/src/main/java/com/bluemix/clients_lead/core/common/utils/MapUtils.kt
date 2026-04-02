package com.bluemix.clients_lead.core.common.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import androidx.core.content.ContextCompat
import com.google.android.gms.maps.model.BitmapDescriptor
import com.google.android.gms.maps.model.BitmapDescriptorFactory

object MapUtils {
    /**
     * Converts a vector drawable to a BitmapDescriptor for use in Google Maps.
     */
    fun vectorToBitmap(context: Context, drawableId: Int): BitmapDescriptor? {
        val drawable = ContextCompat.getDrawable(context, drawableId) ?: return null
        drawable.setBounds(0, 0, drawable.intrinsicWidth, drawable.intrinsicHeight)
        val bitmap = Bitmap.createBitmap(
            drawable.intrinsicWidth,
            drawable.intrinsicHeight,
            Bitmap.Config.ARGB_8888
        )
        val canvas = Canvas(bitmap)
        drawable.draw(canvas)
        return BitmapDescriptorFactory.fromBitmap(bitmap)
    }

    /**
     * Creates a custom circular marker with an outer glow, white border, and inner color fill.
     * Perfect for the 'Elite' Dark Theme map.
     */
    fun createCustomMarkerBitmap(colorHex: String): BitmapDescriptor {
        val size = 70
        val bitmap = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        val paint = android.graphics.Paint().apply {
            isAntiAlias = true
        }

        val colorInt = try {
            android.graphics.Color.parseColor(colorHex)
        } catch (e: Exception) {
            android.graphics.Color.GRAY // Fallback
        }

        // 1. Drop shadow / Outer glow
        paint.color = colorInt
        paint.alpha = 50
        canvas.drawCircle(size / 2f, size / 2f, size / 2f, paint)

        // 2. Translucent White Border (Glassmorphic edge)
        paint.color = android.graphics.Color.WHITE
        paint.alpha = 200
        canvas.drawCircle(size / 2f, size / 2f, (size / 2f) - 4f, paint)

        // 3. Solid Inner Fill
        paint.color = colorInt
        paint.alpha = 255
        canvas.drawCircle(size / 2f, size / 2f, (size / 2f) - 10f, paint)

        return BitmapDescriptorFactory.fromBitmap(bitmap)
    }
}
