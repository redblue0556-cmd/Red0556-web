package com.red0556.temaku

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.drawable.toBitmap
import kotlinx.coroutines.delay
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { LauncherScreen() }
    }
}

data class AppItem(val label: String, val pkg: String, val icon: ImageBitmap)

fun loadApps(c: Context): List<AppItem> {
    val pm = c.packageManager
    val q = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
    return pm.queryIntentActivities(q, 0)
        .filter { it.activityInfo.packageName != c.packageName }
        .map { AppItem(it.loadLabel(pm).toString(), it.activityInfo.packageName,
            it.loadIcon(pm).toBitmap(128, 128).asImageBitmap()) }
        .sortedBy { it.label.lowercase() }
}

@Composable
fun LauncherScreen() {
    val ctx = LocalContext.current
    val prefs = remember { ctx.getSharedPreferences("tema", Context.MODE_PRIVATE) }
    var themeId by remember { mutableStateOf(prefs.getString("id", "bening")!!) }
    val theme = Themes.firstOrNull { it.id == themeId } ?: Themes.first()
    val apps = remember { loadApps(ctx) }
    var now by remember { mutableStateOf(LocalDateTime.now()) }
    LaunchedEffect(Unit) { while (true) { now = LocalDateTime.now(); delay(10_000) } }

    Box(Modifier.fillMaxSize().then(theme.bg?.let { Modifier.background(it) } ?: Modifier)) {
        Column(Modifier.fillMaxSize().systemBarsPadding().padding(horizontal = 16.dp)) {
            Text(now.format(DateTimeFormatter.ofPattern("HH:mm")),
                color = theme.text, fontSize = 64.sp, fontWeight = FontWeight.Light,
                modifier = Modifier.padding(top = 24.dp))
            Text(now.format(DateTimeFormatter.ofPattern("EEEE, d MMMM", Locale("id", "ID"))),
                color = theme.text.copy(alpha = .8f), fontSize = 16.sp)
            Spacer(Modifier.height(20.dp))

            LazyVerticalGrid(GridCells.Fixed(4), Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(14.dp)) {
                items(apps, key = { it.pkg }) { app ->
                    Column(
                        Modifier.clip(RoundedCornerShape(12.dp)).clickable {
                            ctx.packageManager.getLaunchIntentForPackage(app.pkg)?.let(ctx::startActivity)
                        },
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(Modifier.size(62.dp).tile(theme), contentAlignment = Alignment.Center) {
                            Image(app.icon, app.label, Modifier.size(40.dp))
                        }
                        Text(app.label, color = theme.text, fontSize = 11.sp, maxLines = 1,
                            overflow = TextOverflow.Ellipsis, textAlign = TextAlign.Center,
                            modifier = Modifier.padding(top = 4.dp))
                    }
                }
            }

            LazyRow(Modifier.padding(vertical = 12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(Themes) { t ->
                    val picked = t.id == themeId
                    Box(Modifier.clip(RoundedCornerShape(20.dp))
                        .background(if (picked) theme.accent.copy(alpha = .4f) else Color.White.copy(alpha = .14f))
                        .clickable { themeId = t.id; prefs.edit().putString("id", t.id).apply() }
                        .padding(horizontal = 14.dp, vertical = 9.dp)) {
                        Text(t.name, color = theme.text, fontSize = 13.sp)
                    }
                }
            }
        }
    }
}
