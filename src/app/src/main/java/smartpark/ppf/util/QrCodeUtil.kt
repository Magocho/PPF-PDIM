package smartpark.ppf.util

import android.graphics.Bitmap
import android.graphics.Color
import com.google.zxing.BarcodeFormat
import com.google.zxing.MultiFormatWriter
import org.json.JSONObject


/* Ferramentas para QrCode */

class QrCodeUtil {

  fun gerarQRCode(pront: String, tipo: String): Bitmap? {
    return try {
      val dados = JSONObject().apply {
        put("pront", pront)
        put("tipo", tipo)
      }

      val texto = dados.toString()

      val bitMatrix = MultiFormatWriter().encode(
        texto, BarcodeFormat.QR_CODE, 512, 512
      )

      val bitmap = Bitmap.createBitmap(
        512, 512, Bitmap.Config.ARGB_8888
      )

      for (x in 0 until 512) {
        for (y in 0 until 512) {
          bitmap.setPixel(x, y,
            if (bitMatrix[x, y]) android.graphics.Color.BLACK
            else android.graphics.Color.WHITE
          )
        }
      }

      bitmap
    } catch (e: Exception) {
      null
    }
  }
}