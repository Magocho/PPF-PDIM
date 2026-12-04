package smartpark.ppf.telas

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.ui.platform.LocalContext
import com.google.mlkit.vision.barcode.common.Barcode
import com.google.mlkit.vision.codescanner.GmsBarcodeScannerOptions
import com.google.mlkit.vision.codescanner.GmsBarcodeScanning
import org.json.JSONObject

import smartpark.ppf.mdl.Vaga
import smartpark.ppf.mdl.Veiculo
import smartpark.ppf.mdl.TipoVeiculo

@Composable
fun AdminTela(funcSair: () -> Unit) {

  val vagas = remember {
    mutableStateListOf<Vaga>().apply {
      for (i in 0..49) {
        val tipo = when {
          i < 20 -> TipoVeiculo.CARRO
          i < 35 -> TipoVeiculo.MOTO
          i < 40 -> TipoVeiculo.ELETRICO
          else -> TipoVeiculo.BICICLETA
        }

        add(
          Vaga(
            id = i + 1,
            ocupada = false,
            tipoVaga = tipo
          )
        )
      }
    }
  }

  // Variáveis para casos exepcionais
  var liberarPopUp by remember { mutableStateOf(false) }
  var qrPopUp by remember { mutableStateOf(false) }
  var opEntrada by remember { mutableStateOf(true) }
  var tipoSelecionado by remember { mutableStateOf<TipoVeiculo?>(null) }

  val context = LocalContext.current
  var prontQr by remember { mutableStateOf<String?>(null) }
  var tipoQr by remember { mutableStateOf<TipoVeiculo?>(null) }
  var mensagem by remember { mutableStateOf<String?>(null) }

  Box(
    modifier = Modifier.fillMaxSize()
  ) {
    Column(
      modifier = Modifier.fillMaxSize().padding(24.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.End
      ) {
        TextButton(
          onClick = funcSair
        ) {
          Text(
            text = "Sair",
            color = Color(0xFF30104A)
          )
        }
      }

      Spacer(modifier = Modifier.height(10.dp))

      /* Cabeçalho bonito! */
      Row(modifier = Modifier.fillMaxWidth()) {
        Text(text = "Estacionamento", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.weight(1f))

        /* Autorizar entrada */
        Button(
          onClick = { liberarPopUp = true },
          shape = RoundedCornerShape(4.dp)
        ) { Text("Liberar (+)") }
      }

      HorizontalDivider(
        modifier = Modifier.padding(vertical = 16.dp),
        thickness = 1.dp,
        color = Color.LightGray
      )


      /* Quadro Resumo */
      val ocupadas = vagas.count { it.ocupada }
      val livres = vagas.size - ocupadas

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
      ) {
        Text("Total: ${vagas.size}")
        Text("Livres: $livres", color = Color(0xFF2E7D32))
        Text("Ocupadas: $ocupadas", color = Color.Red)
      }

      Spacer(Modifier.height(24.dp))

      Text(
        text = "Vagas",
        style = MaterialTheme.typography.titleLarge
      )

      Spacer(modifier = Modifier.height(10.dp))

      /* Lista de Veiculo */
      LazyVerticalGrid(
        columns = GridCells.Fixed(10),
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
      ) {
        items(vagas, key = { it.id }) { vaga ->

          val cor = when (vaga.tipoVaga) {
            TipoVeiculo.CARRO -> Color(0xFF30104A)
            TipoVeiculo.MOTO -> Color(0xFF1565C0)
            TipoVeiculo.ELETRICO -> Color(0xFF2E7D32)
            TipoVeiculo.BICICLETA -> Color(0xFFE69500)
          }

          Box(
            modifier = Modifier
              .aspectRatio(1f)
              .background(
                /* Que declaração feia... */
                color = if(vaga.ocupada) cor else Color.White,
                shape = RoundedCornerShape(6.dp)
              )
              .border(
                width = 1.dp,
                color = Color.Black,
                shape = RoundedCornerShape(4.dp)
              )
          )
        }
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
      ) {
        Text("■ Carro", color = Color(0xFF30104A))
        Text("■ Moto", color = Color(0xFF1565C0))
        Text("■ Elétrico", color = Color(0xFF2E7D32))
        Text("■ Bicicleta", color = Color(0xFFE69500))
      }

      /* Pop up */
      if (liberarPopUp) {
        AlertDialog(
          onDismissRequest = { liberarPopUp = false },
          title = { Text("Tipo de Veículo") },
          text = {
            Column( verticalArrangement = Arrangement.spacedBy(12.dp) ) {
              Text("Operação")

              Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Entrada")
                RadioButton( selected = opEntrada, onClick = { opEntrada = true } )

                Text("Saída")
                RadioButton( selected = !opEntrada, onClick = { opEntrada = false } )
              }

              HorizontalDivider()

              Text("Tipo de Veículo")
              TipoVeiculo.values().forEach { tipo ->
                Row( verticalAlignment = Alignment.CenterVertically ) {
                  RadioButton(
                    selected = tipoSelecionado == tipo,
                    onClick = { tipoSelecionado = tipo }
                  )
                  Text(tipo.name)
                }
              }
            }
          }, confirmButton = {
            TextButton(
              enabled = tipoSelecionado != null,
              onClick = { tipoSelecionado?.let { tipo ->
                if(opEntrada) {
                  val index = vagas.indexOfFirst {
                    !it.ocupada && it.tipoVaga == tipo
                  }

                  if(index != -1) {
                    vagas[index] = vagas[index].copy(ocupada = true)
                  }
                } else {
                  val index = vagas.indexOfFirst {
                    it.ocupada && it.tipoVaga == tipo
                  }

                  if(index != -1) {
                    vagas[index] = vagas[index].copy(ocupada = false)
                  }
                }
              }
                liberarPopUp = false
                tipoSelecionado = null
              }
            ) { Text("OK") }
          }, dismissButton = {
            TextButton(
              onClick = { liberarPopUp = false }
            ) { Text("Fechar") }
          }, shape = RoundedCornerShape(12.dp)
        )
      }
    }

    FloatingActionButton(
      onClick = {
        val options = GmsBarcodeScannerOptions.Builder()
          .setBarcodeFormats(Barcode.FORMAT_QR_CODE)
          .build()

        val scanner = GmsBarcodeScanning.getClient(context, options)

        scanner.startScan().addOnSuccessListener { barcode ->
          try {
            val dados = JSONObject(
              barcode.rawValue ?: throw Exception("QR Code vazio")
            )

            val pront = dados.getString("pront")
            val tipo = TipoVeiculo.valueOf(
              dados.getString("tipo")
            )

            prontQr = pront
            tipoQr = tipo
            qrPopUp = true

          } catch (e: Exception) {
            mensagem = "QR Code inválido ou incompatível com SmartPark."
          }
        }.addOnFailureListener { exception ->
          prontQr = null
        }
      },
      modifier = Modifier
        .align(Alignment.BottomEnd)
        .padding(24.dp),
      containerColor = Color(0xFF30104A),
      contentColor = Color.White
    ) {
      Icon(
        imageVector = Icons.Default.CameraAlt,
        contentDescription = "Câmera qr code"
      )
    }

    if(qrPopUp) {
      AlertDialog(
        onDismissRequest = { qrPopUp = false },
        title = { Text("QR Code Identificado") },
        text = {
          Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            HorizontalDivider()
            Text("Pront: ${prontQr ?: "-"}")
            Text("Tipo de veículo: ${tipoQr?.name ?: "-"}")
            Row(verticalAlignment = Alignment.CenterVertically) {
              Text("Entrada")
              RadioButton( selected = opEntrada, onClick = { opEntrada = true } )
              Text("Saída")
              RadioButton( selected = !opEntrada, onClick = { opEntrada = false } )
            }
          }
        },
        confirmButton = {
          TextButton(
            enabled = tipoQr != null,
            onClick = { tipoQr?.let { tipo ->
              if(opEntrada) {
                val index = vagas.indexOfFirst {
                  !it.ocupada && it.tipoVaga == tipo
                }

                if(index != -1) {
                  vagas[index] = vagas[index].copy(ocupada = true)
                }
              } else {
                val index = vagas.indexOfFirst {
                  it.ocupada && it.tipoVaga == tipo
                }

                if(index != -1) {
                  vagas[index] = vagas[index].copy(ocupada = false)
                }
              }
              liberarPopUp = false
              tipoQr = null
              }
            }) { Text("OK") }
        },
        dismissButton = {
          TextButton(
            onClick = { qrPopUp = false }
          ) { Text("Cancelar") }
        },
        shape = RoundedCornerShape(16.dp)
      )
    }
  }
}