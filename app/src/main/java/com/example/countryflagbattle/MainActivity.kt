package com.example.countryflagbattle

import android.os.Bundle
import android.view.WindowManager
import android.graphics.Paint
import android.graphics.Typeface
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import kotlinx.coroutines.delay
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        setContent { MaterialTheme { BattleApp() } }
    }
}

private data class Country(val name: String, val flag: String)
private data class Ball(val country: Country, var x: Float, var y: Float, var vx: Float, var vy: Float, val r: Float = 17f)

private val countryData = listOf(
    Country("Afghanistan", "🇦🇫"),
    Country("Angola", "🇦🇴"),
    Country("Albania", "🇦🇱"),
    Country("Andorra", "🇦🇩"),
    Country("United Arab Emirates", "🇦🇪"),
    Country("Argentina", "🇦🇷"),
    Country("Armenia", "🇦🇲"),
    Country("Antigua and Barbuda", "🇦🇬"),
    Country("Australia", "🇦🇺"),
    Country("Austria", "🇦🇹"),
    Country("Azerbaijan", "🇦🇿"),
    Country("Burundi", "🇧🇮"),
    Country("Belgium", "🇧🇪"),
    Country("Benin", "🇧🇯"),
    Country("Burkina Faso", "🇧🇫"),
    Country("Bangladesh", "🇧🇩"),
    Country("Bulgaria", "🇧🇬"),
    Country("Bahrain", "🇧🇭"),
    Country("Bahamas", "🇧🇸"),
    Country("Bosnia and Herzegovina", "🇧🇦"),
    Country("Belarus", "🇧🇾"),
    Country("Belize", "🇧🇿"),
    Country("Bolivia, Plurinational State of", "🇧🇴"),
    Country("Brazil", "🇧🇷"),
    Country("Barbados", "🇧🇧"),
    Country("Brunei Darussalam", "🇧🇳"),
    Country("Bhutan", "🇧🇹"),
    Country("Botswana", "🇧🇼"),
    Country("Central African Republic", "🇨🇫"),
    Country("Canada", "🇨🇦"),
    Country("Switzerland", "🇨🇭"),
    Country("Chile", "🇨🇱"),
    Country("China", "🇨🇳"),
    Country("Côte d'Ivoire", "🇨🇮"),
    Country("Cameroon", "🇨🇲"),
    Country("Congo, The Democratic Republic of the", "🇨🇩"),
    Country("Congo", "🇨🇬"),
    Country("Colombia", "🇨🇴"),
    Country("Comoros", "🇰🇲"),
    Country("Cabo Verde", "🇨🇻"),
    Country("Costa Rica", "🇨🇷"),
    Country("Cuba", "🇨🇺"),
    Country("Cyprus", "🇨🇾"),
    Country("Czechia", "🇨🇿"),
    Country("Germany", "🇩🇪"),
    Country("Djibouti", "🇩🇯"),
    Country("Dominica", "🇩🇲"),
    Country("Denmark", "🇩🇰"),
    Country("Dominican Republic", "🇩🇴"),
    Country("Algeria", "🇩🇿"),
    Country("Ecuador", "🇪🇨"),
    Country("Egypt", "🇪🇬"),
    Country("Eritrea", "🇪🇷"),
    Country("Spain", "🇪🇸"),
    Country("Estonia", "🇪🇪"),
    Country("Ethiopia", "🇪🇹"),
    Country("Finland", "🇫🇮"),
    Country("Fiji", "🇫🇯"),
    Country("France", "🇫🇷"),
    Country("Micronesia, Federated States of", "🇫🇲"),
    Country("Gabon", "🇬🇦"),
    Country("United Kingdom", "🇬🇧"),
    Country("Georgia", "🇬🇪"),
    Country("Ghana", "🇬🇭"),
    Country("Guinea", "🇬🇳"),
    Country("Gambia", "🇬🇲"),
    Country("Guinea-Bissau", "🇬🇼"),
    Country("Equatorial Guinea", "🇬🇶"),
    Country("Greece", "🇬🇷"),
    Country("Grenada", "🇬🇩"),
    Country("Guatemala", "🇬🇹"),
    Country("Guyana", "🇬🇾"),
    Country("Honduras", "🇭🇳"),
    Country("Croatia", "🇭🇷"),
    Country("Haiti", "🇭🇹"),
    Country("Hungary", "🇭🇺"),
    Country("Indonesia", "🇮🇩"),
    Country("India", "🇮🇳"),
    Country("Ireland", "🇮🇪"),
    Country("Iran, Islamic Republic of", "🇮🇷"),
    Country("Iraq", "🇮🇶"),
    Country("Iceland", "🇮🇸"),
    Country("Israel", "🇮🇱"),
    Country("Italy", "🇮🇹"),
    Country("Jamaica", "🇯🇲"),
    Country("Jordan", "🇯🇴"),
    Country("Japan", "🇯🇵"),
    Country("Kazakhstan", "🇰🇿"),
    Country("Kenya", "🇰🇪"),
    Country("Kyrgyzstan", "🇰🇬"),
    Country("Cambodia", "🇰🇭"),
    Country("Kiribati", "🇰🇮"),
    Country("Saint Kitts and Nevis", "🇰🇳"),
    Country("Korea, Republic of", "🇰🇷"),
    Country("Kuwait", "🇰🇼"),
    Country("Lao People's Democratic Republic", "🇱🇦"),
    Country("Lebanon", "🇱🇧"),
    Country("Liberia", "🇱🇷"),
    Country("Libya", "🇱🇾"),
    Country("Saint Lucia", "🇱🇨"),
    Country("Liechtenstein", "🇱🇮"),
    Country("Sri Lanka", "🇱🇰"),
    Country("Lesotho", "🇱🇸"),
    Country("Lithuania", "🇱🇹"),
    Country("Luxembourg", "🇱🇺"),
    Country("Latvia", "🇱🇻"),
    Country("Morocco", "🇲🇦"),
    Country("Monaco", "🇲🇨"),
    Country("Moldova, Republic of", "🇲🇩"),
    Country("Madagascar", "🇲🇬"),
    Country("Maldives", "🇲🇻"),
    Country("Mexico", "🇲🇽"),
    Country("Marshall Islands", "🇲🇭"),
    Country("North Macedonia", "🇲🇰"),
    Country("Mali", "🇲🇱"),
    Country("Malta", "🇲🇹"),
    Country("Myanmar", "🇲🇲"),
    Country("Montenegro", "🇲🇪"),
    Country("Mongolia", "🇲🇳"),
    Country("Mozambique", "🇲🇿"),
    Country("Mauritania", "🇲🇷"),
    Country("Mauritius", "🇲🇺"),
    Country("Malawi", "🇲🇼"),
    Country("Malaysia", "🇲🇾"),
    Country("Namibia", "🇳🇦"),
    Country("Niger", "🇳🇪"),
    Country("Nigeria", "🇳🇬"),
    Country("Nicaragua", "🇳🇮"),
    Country("Netherlands", "🇳🇱"),
    Country("Norway", "🇳🇴"),
    Country("Nepal", "🇳🇵"),
    Country("Nauru", "🇳🇷"),
    Country("New Zealand", "🇳🇿"),
    Country("Oman", "🇴🇲"),
    Country("Pakistan", "🇵🇰"),
    Country("Panama", "🇵🇦"),
    Country("Peru", "🇵🇪"),
    Country("Philippines", "🇵🇭"),
    Country("Palau", "🇵🇼"),
    Country("Papua New Guinea", "🇵🇬"),
    Country("Poland", "🇵🇱"),
    Country("Korea, Democratic People's Republic of", "🇰🇵"),
    Country("Portugal", "🇵🇹"),
    Country("Paraguay", "🇵🇾"),
    Country("Palestine, State of", "🇵🇸"),
    Country("Qatar", "🇶🇦"),
    Country("Romania", "🇷🇴"),
    Country("Russian Federation", "🇷🇺"),
    Country("Rwanda", "🇷🇼"),
    Country("Saudi Arabia", "🇸🇦"),
    Country("Sudan", "🇸🇩"),
    Country("Senegal", "🇸🇳"),
    Country("Singapore", "🇸🇬"),
    Country("Solomon Islands", "🇸🇧"),
    Country("Sierra Leone", "🇸🇱"),
    Country("El Salvador", "🇸🇻"),
    Country("San Marino", "🇸🇲"),
    Country("Somalia", "🇸🇴"),
    Country("Serbia", "🇷🇸"),
    Country("South Sudan", "🇸🇸"),
    Country("Sao Tome and Principe", "🇸🇹"),
    Country("Suriname", "🇸🇷"),
    Country("Slovakia", "🇸🇰"),
    Country("Slovenia", "🇸🇮"),
    Country("Sweden", "🇸🇪"),
    Country("Eswatini", "🇸🇿"),
    Country("Seychelles", "🇸🇨"),
    Country("Syrian Arab Republic", "🇸🇾"),
    Country("Chad", "🇹🇩"),
    Country("Togo", "🇹🇬"),
    Country("Thailand", "🇹🇭"),
    Country("Tajikistan", "🇹🇯"),
    Country("Turkmenistan", "🇹🇲"),
    Country("Timor-Leste", "🇹🇱"),
    Country("Tonga", "🇹🇴"),
    Country("Trinidad and Tobago", "🇹🇹"),
    Country("Tunisia", "🇹🇳"),
    Country("Türkiye", "🇹🇷"),
    Country("Tuvalu", "🇹🇻"),
    Country("Tanzania, United Republic of", "🇹🇿"),
    Country("Uganda", "🇺🇬"),
    Country("Ukraine", "🇺🇦"),
    Country("Uruguay", "🇺🇾"),
    Country("United States", "🇺🇸"),
    Country("Uzbekistan", "🇺🇿"),
    Country("Holy See (Vatican City State)", "🇻🇦"),
    Country("Saint Vincent and the Grenadines", "🇻🇨"),
    Country("Venezuela, Bolivarian Republic of", "🇻🇪"),
    Country("Viet Nam", "🇻🇳"),
    Country("Vanuatu", "🇻🇺"),
    Country("Samoa", "🇼🇸"),
    Country("Yemen", "🇾🇪"),
    Country("South Africa", "🇿🇦"),
    Country("Zambia", "🇿🇲"),
    Country("Zimbabwe", "🇿🇼")
)

@Composable
fun BattleApp() {
    var hours by remember { mutableIntStateOf(1) }
    var unlimited by remember { mutableStateOf(false) }
    var running by remember { mutableStateOf(false) }
    var secondsLeft by remember { mutableIntStateOf(3600) }
    var round by remember { mutableIntStateOf(0) }
    var winner by remember { mutableStateOf<Country?>(null) }
    var balls by remember { mutableStateOf(emptyList<Ball>()) }
    var widthPx by remember { mutableFloatStateOf(900f) }
    var heightPx by remember { mutableFloatStateOf(450f) }
    var lastHit by remember { mutableLongStateOf(0L) }

    fun startRound() {
        val random = Random(round + System.currentTimeMillis().toInt())
        balls = countryData.map { c ->
            Ball(c, random.nextFloat() * (widthPx - 50f) + 25f,
                random.nextFloat() * (heightPx - 50f) + 25f,
                (random.nextFloat() - .5f) * 5f, (random.nextFloat() - .5f) * 5f)
        }
        winner = null
        lastHit = 0L
    }

    LaunchedEffect(running) {
        var last = System.currentTimeMillis()
        var timerAccumulator = 0L
        while (running) {
            delay(16)
            val now = System.currentTimeMillis()
            val elapsed = (now - last).coerceAtLeast(1L)
            val dt = (elapsed.coerceAtMost(32L) / 16f)
            last = now
            if (!unlimited) {
                timerAccumulator += elapsed
                if (timerAccumulator >= 1000L) {
                    val wholeSeconds = (timerAccumulator / 1000L).toInt()
                    secondsLeft = (secondsLeft - wholeSeconds).coerceAtLeast(0)
                    timerAccumulator %= 1000L
                }
                if (secondsLeft == 0) { running = false; break }
            }
            val list = balls.toMutableList()
            list.forEach { b ->
                b.x += b.vx * dt * 1.7f
                b.y += b.vy * dt * 1.7f
                if (b.x < b.r || b.x > widthPx - b.r) b.vx *= -1f
                if (b.y < b.r || b.y > heightPx - b.r) b.vy *= -1f
                b.x = b.x.coerceIn(b.r, widthPx - b.r)
                b.y = b.y.coerceIn(b.r, heightPx - b.r)
            }
            if (list.size > 1 && now - lastHit > 700L) {
                outer@ for (i in 0 until list.size) for (j in i + 1 until list.size) {
                    val a = list[i]; val b = list[j]
                    val dx = a.x - b.x; val dy = a.y - b.y
                    val d = a.r + b.r
                    if (dx * dx + dy * dy < d * d) {
                        list.removeAt(if (Random.nextBoolean()) i else j)
                        lastHit = now
                        break@outer
                    }
                }
            }
            if (list.size == 1) {
                balls = list
                if (winner == null) {
                    winner = list.first().country
                    delay(2200)
                    if (running && (unlimited || secondsLeft > 0)) {
                        round++
                        startRound()
                    }
                }
            } else balls = list
        }
    }

    val timeLabel = if (unlimited) "UNLIMITED" else "%02d:%02d:%02d".format(secondsLeft / 3600, (secondsLeft % 3600) / 60, secondsLeft % 60)

    Column(Modifier.fillMaxSize().background(Color(0xFF080D1C)).padding(10.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Column {
                Text("COUNTRY FLAG BATTLE", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Black)
                Text("195 COUNTRIES • LAST FLAG STANDING • AUTO TOURNAMENT", color = Color(0xFF91A5C9), fontSize = 10.sp)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text("ROUND $round", color = Color(0xFF9FB4D8), fontSize = 11.sp)
                Text("${balls.size} FLAGS LEFT", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
            }
        }
        Spacer(Modifier.height(7.dp))
        Box(Modifier.weight(1f).fillMaxWidth()
            .background(Brush.radialGradient(listOf(Color(0xFF294C79), Color(0xFF111D35), Color(0xFF080D1C))), RoundedCornerShape(18.dp))
            .border(1.dp, Color(0xFF3B5B88), RoundedCornerShape(18.dp))) {
            Canvas(Modifier.fillMaxSize()) {
                widthPx = size.width
                heightPx = size.height
                balls.forEach { b ->
                    drawCircle(Brush.radialGradient(listOf(Color(0xFF9CD6FF), Color(0xFF24518B), Color(0xFF102544)),
                        center = Offset(b.x - 5f, b.y - 6f), radius = b.r * 2.2f), b.r, Offset(b.x, b.y))
                    drawCircle(Color(0xFF9BCBFF), b.r, Offset(b.x, b.y), style = Stroke(1f))
                    drawContext.canvas.nativeCanvas.drawText(b.country.flag, b.x, b.y + 8f,
                        Paint().apply { textSize = 25f; textAlign = Paint.Align.CENTER; typeface = Typeface.DEFAULT })
                }
            }
            winner?.let { w ->
                Column(Modifier.align(Alignment.Center).background(Color(0xEE101A32), RoundedCornerShape(18.dp)).padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("WINNER", color = Color(0xFFFFD166), fontWeight = FontWeight.Black, fontSize = 18.sp)
                    Text(w.flag, fontSize = 46.sp)
                    Text(w.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 21.sp)
                }
            }
        }
        Spacer(Modifier.height(6.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Column {
                Text("SESSION TIMER", color = Color(0xFF91A5C9), fontSize = 9.sp)
                Text(timeLabel, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Unlimited", color = Color.White, fontSize = 11.sp)
                Switch(checked = unlimited, onCheckedChange = { unlimited = it })
            }
            Column(horizontalAlignment = Alignment.End) {
                Text("SET HOURS: $hours", color = Color(0xFF91A5C9), fontSize = 9.sp)
                Slider(value = hours.toFloat(), onValueChange = { hours = it.toInt().coerceIn(1, 12); if (!running) secondsLeft = it.toInt().coerceIn(1, 12) * 3600 },
                    valueRange = 1f..12f, steps = 10, modifier = Modifier.width(145.dp))
            }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(7.dp)) {
            Button(onClick = {
                if (running) running = false else {
                    if (balls.isEmpty() || winner != null) { round++; startRound() }
                    if (!unlimited && secondsLeft <= 0) secondsLeft = hours * 3600
                    running = true
                }
            }, modifier = Modifier.weight(1f)) { Text(if (running) "PAUSE" else "START AUTO BATTLE") }
            OutlinedButton(onClick = {
                running = false; secondsLeft = hours * 3600; round = 1; startRound()
            }) { Text("RESET") }
            OutlinedButton(onClick = {
                running = false; round++; startRound()
            }) { Text("NEXT ROUND") }
        }
        Text("Winner celebration → next round starts automatically. Keep phone charging for long sessions.",
            color = Color(0xFF7186A9), fontSize = 9.sp)
    }
}
