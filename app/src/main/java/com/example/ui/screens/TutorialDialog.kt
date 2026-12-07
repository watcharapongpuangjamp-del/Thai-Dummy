package com.example.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.GoldPrimary

@Composable
fun TutorialDialog(onDismiss: () -> Unit) {
  val scrollState = rememberScrollState()

  AlertDialog(
    onDismissRequest = onDismiss,
    title = { Text("กติกาและวิธีเล่นไพ่ดัมมี่ (Thai Dummy Rules)", color = GoldPrimary, fontWeight = FontWeight.Bold, fontSize = 18.sp) },
    text = {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .height(350.dp)
          .verticalScroll(scrollState),
        verticalArrangement = Arrangement.spacedBy(10.dp)
      ) {
        Text("1. เป้าหมายของเกม:", fontWeight = FontWeight.Bold, color = GoldPrimary)
        Text("จัดไพ่ในมือให้เป็นชุด (เกิด) ได้แก่ 'ตอง' (ไพ่ 3-4 ใบแต้มเดียวกัน ดอกต่างกัน) หรือ 'เรียง' (ไพ่ 3 ใบขึ้นไปดอกเดียวกันเรียงแต้มกัน) และสะสมคะแนนให้น้อยที่สุดหรือน็อคคู่แข่ง", fontSize = 13.sp)

        Text("2. แต้มพิเศษของไพ่ (Scoring):", fontWeight = FontWeight.Bold, color = GoldPrimary)
        Text("• ♠ 2 (โพดำ 2): 50 คะแนน\n• ♥ Q (แหม่มโพแดง): 50 คะแนน\n• A (เอซ): 15 คะแนน\n• J, Q, K, 10: 10 คะแนน\n• 2-9: ตามแต้มหน้าไพ่", fontSize = 13.sp)

        Text("3. ขั้นตอนการเล่นในแต่ละตา:", fontWeight = FontWeight.Bold, color = GoldPrimary)
        Text("• จั่วไพ่: เลือกจั่วจาก 'กองคว่ำ' หรือ 'กองหงาย' (ถ้าจั่วกองหงายต้องนำไปเกิดหรือฝากทันที)\n• เกิด (Melding): วางชุดไพ่ลงบนโต๊ะ\n• ฝาก (Depositing): ฝากไพ่ต่อท้ายชุดที่ตนเองหรือผู้เล่นอื่นเกิดไว้แล้ว\n• ทิ้ง (Discard): ทิ้งไพ่ 1 ใบลงกองกลางเพื่อจบตา", fontSize = 13.sp)

        Text("4. กติกาพิเศษและการน็อค:", fontWeight = FontWeight.Bold, color = GoldPrimary)
        Text("• ทิ้งโง่: ทิ้งไพ่ใบที่ผู้เล่นคนถัดไปสามารถนำไปน็อคได้ (โดนปรับคะแนนเพิ่ม)\n• น็อคมืด: น็อคโดยไม่มีการเกิดมาก่อนในตานั้น ได้คะแนนคูณสอง\n• ดัมมี่: ทิ้งไพ่ใบสุดท้ายลงกองกลางแล้วน็อค", fontSize = 13.sp)
      }
    },
    confirmButton = {
      Button(
        onClick = onDismiss,
        colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary, contentColor = androidx.compose.ui.graphics.Color.Black),
        shape = RoundedCornerShape(12.dp)
      ) {
        Text("เข้าใจแล้ว (Got It)", fontWeight = FontWeight.Bold)
      }
    },
    shape = RoundedCornerShape(20.dp)
  )
}

@Composable
fun AiHintDialog(onDismiss: () -> Unit) {
  AlertDialog(
    onDismissRequest = onDismiss,
    title = { Text("🤖 ระบบช่วยเล่นอัจฉริยะ (AI Helper)", color = GoldPrimary, fontWeight = FontWeight.Bold) },
    text = {
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("คำแนะนำจาก AI เซียนดัมมี่:", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = GoldPrimary)
        Text("• จังหวะนี้ควรจั่วจาก 'กองคว่ำ' เพื่อลุ้นไพ่ ♠ 2 หรือคู่เรียง", fontSize = 13.sp)
        Text("• ควรทิ้งไพ่ '7 คลับ (♣)' เนื่องจากความเสี่ยงต่ำและไม่ตรงกับชุดเกิดบนโต๊ะ", fontSize = 13.sp)
        Text("• ระวังการทิ้งไพ่ใกล้เคียงกับกองกลางเพราะอาจทำให้คู่แข่งน็อคได้", fontSize = 13.sp)
      }
    },
    confirmButton = {
      Button(
        onClick = onDismiss,
        colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary, contentColor = androidx.compose.ui.graphics.Color.Black),
        shape = RoundedCornerShape(12.dp)
      ) {
        Text("ขอบคุณสำหรับคำแนะนำ", fontWeight = FontWeight.Bold)
      }
    },
    shape = RoundedCornerShape(20.dp)
  )
}
