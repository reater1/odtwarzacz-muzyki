package com.example.musicplayer

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.media.MediaPlayer
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.NotificationCompat
import com.example.musicplayer.ui.theme.MusicPlayerTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.platform.LocalContext

class MainActivity : ComponentActivity() {

    private var mediaPlayer: MediaPlayer? = null
    private val songs = listOf(
        Triple("Song 1 - Feel Good", R.raw.mysong1, R.drawable.image1),
        Triple("Song 2 - Chill Vibes", R.raw.mysong2, R.drawable.image2),
        Triple("Song 3 - Summer Beats", R.raw.mysong3, R.drawable.image3) ,
        Triple("Song 4 - Summer Beats", R.raw.song4, R.drawable.image3),
        Triple("Song 5 - Summer Beats", R.raw.song5, R.drawable.image3),
        Triple("Song 6 - Summer Beats", R.raw.song5, R.drawable.image3),
        Triple("Song 7 - Summer Beats", R.raw.song6, R.drawable.image3),
        Triple("Song 8 - Summer Beats", R.raw.song7, R.drawable.image3)
    )
    private var currentSongIndex by mutableStateOf(0)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MusicPlayerTheme {
                MusicPlayerUI(
                    songs = songs,
                    currentSongIndex = currentSongIndex,
                    onPlay = { playSong(currentSongIndex) },
                    onPause = { mediaPlayer?.pause() },
                    onNext = { nextSong() },
                    onPrevious = { previousSong() },
                    onSelectSong = { index -> playSong(index) }
                )
            }
        }
    }

    private fun playSong(index: Int) {
        mediaPlayer?.release()
        currentSongIndex = index
        mediaPlayer = MediaPlayer.create(this, songs[index].second).apply {
            start()
        }
    }

    private fun nextSong() {
        val nextIndex = (currentSongIndex + 1) % songs.size
        playSong(nextIndex)
    }

    private fun previousSong() {
        val previousIndex = if (currentSongIndex - 1 < 0) songs.size - 1 else currentSongIndex - 1
        playSong(previousIndex)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MusicPlayerUI(
    songs: List<Triple<String, Int, Int>>,
    currentSongIndex: Int,
    onPlay: () -> Unit,
    onPause: () -> Unit,
    onNext: () -> Unit,
    onPrevious: () -> Unit,
    onSelectSong: (Int) -> Unit
) {
    val context = LocalContext.current
    var mediaPlayer by remember { mutableStateOf<MediaPlayer?>(null) }
    var currentProgress by remember { mutableStateOf(0f) }
    var songDuration by remember { mutableStateOf(0) }
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(currentSongIndex) {
        // Zresetuj stan przy zmianie piosenki
        mediaPlayer?.release()
        mediaPlayer = MediaPlayer.create(context, songs[currentSongIndex].second).apply {
            start()
            setOnPreparedListener {
                songDuration = it.duration // Ustaw długość utworu
            }
        }

        // Timer do aktualizacji slidera
        coroutineScope.launch {
            while (true) {
                mediaPlayer?.let {
                    if (it.isPlaying) {
                        currentProgress = it.currentPosition / it.duration.toFloat()
                    }
                }
                delay(500) // Aktualizacja co 500ms
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Music Player", fontSize = 20.sp, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary)
            )
        },
        content = { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(MaterialTheme.colorScheme.background)
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceBetween,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Lista utworów
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    items(songs.size) { index ->
                        SongItem(
                            title = songs[index].first,
                            imageRes = songs[index].third,
                            isSelected = index == currentSongIndex,
                            onClick = { onSelectSong(index) }
                        )
                    }
                }

                Text(
                    text = "Now playing: ${songs[currentSongIndex].first}",
                    modifier = Modifier.padding(8.dp),
                    fontSize = 18.sp,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )

                // Slider do odtwarzania
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Slider(
                        value = currentProgress,
                        onValueChange = { newValue ->
                            currentProgress = newValue
                            mediaPlayer?.seekTo((newValue * songDuration).toInt()) // Przewiń utwór
                        },
                        colors = SliderDefaults.colors(
                            thumbColor = MaterialTheme.colorScheme.primary,
                            activeTrackColor = MaterialTheme.colorScheme.primary
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )

                    // Wyświetlenie czasu (mm:ss)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = formatTime((currentProgress * songDuration).toInt()),
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = formatTime(songDuration),
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }

                // Przyciski sterujące
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(onClick = onPrevious, shape = RoundedCornerShape(50)) {
                        Text("<<")
                    }
                    Button(onClick = {
                        mediaPlayer?.start()
                        onPlay()
                    }, shape = RoundedCornerShape(50)) {
                        Text("->")
                    }
                    Button(onClick = {
                        mediaPlayer?.pause()
                        onPause()
                    }, shape = RoundedCornerShape(50)) {
                        Text("||")
                    }
                    Button(onClick = onNext, shape = RoundedCornerShape(50)) {
                        Text(">>")
                    }
                }
            }
        }
    )
}

// Formatowanie czasu w mm:ss
fun formatTime(milliseconds: Int): String {
    val minutes = milliseconds / 1000 / 60
    val seconds = milliseconds / 1000 % 60
    return String.format("%02d:%02d", minutes, seconds)
}

@Composable
fun SongItem(title: String, imageRes: Int, isSelected: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .background(
                if (isSelected) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(8.dp)
            )
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(imageRes),
            contentDescription = null,
            modifier = Modifier
                .size(64.dp)
                .padding(end = 16.dp),
            contentScale = ContentScale.Crop
        )
        ClickableText(
            text = AnnotatedString(title),
            onClick = { onClick() },
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                color = if (isSelected) MaterialTheme.colorScheme.onSecondaryContainer else MaterialTheme.colorScheme.onSurface
            )
        )
    }
}