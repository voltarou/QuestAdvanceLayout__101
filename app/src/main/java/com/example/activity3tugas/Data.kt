package com.example.activity3tugas

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.activity3tugas.ui.theme.Activity3TugasTheme

@Composable
fun MahasiswaItem(
    nama: String,
    telepon: String,
    fotoId: Int
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = fotoId),
            contentDescription = "Foto $nama",
            modifier = Modifier
                .size(60.dp)
                .padding(end = 16.dp)
        )
        Column {
            Text(
                text = nama,
                fontSize = 20.sp,
                fontStyle = FontStyle.Italic,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = "Tlp : $telepon",
                fontSize = 16.sp,
                color = androidx.compose.ui.graphics.Color(0xFF3D5AFE)
            )
        }
    }
}

@Composable
fun DataScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Data Mahasiswa",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = androidx.compose.ui.graphics.Color.Black,
            modifier = Modifier.padding(top = 24.dp)
        )
        Text(
            text = "Teknologi Informasi",
            fontSize = 18.sp,
            color = androidx.compose.ui.graphics.Color.Gray,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        MahasiswaItem(
            nama = "Bagus Adnan",
            telepon = "+628765432123",
            fotoId = R.drawable.bagus
        )

        Spacer(modifier = Modifier.height(16.dp))

        MahasiswaItem(
            nama = "Razzin",
            telepon = "+628765432456",
            fotoId = R.drawable.razzin
        )

        Spacer(modifier = Modifier.weight(1f))
        Text(
            text = "© 20230140101 Bagus Adnan Siraid",
            fontSize = 14.sp,
            color = androidx.compose.ui.graphics.Color.Gray,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}


@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    Activity3TugasTheme {
        DataScreen()
    }
}