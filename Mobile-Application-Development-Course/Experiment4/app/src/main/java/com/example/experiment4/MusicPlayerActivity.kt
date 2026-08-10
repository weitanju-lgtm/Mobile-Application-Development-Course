package com.example.experiment4

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.media.AudioAttributes
import android.media.AudioFocusRequest
import android.media.AudioManager
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.experiment4.ui.theme.Experiment4Theme
import kotlin.concurrent.thread

private const val TAG = "MusicPlayerActivity"

class MusicPlayerActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Experiment4Theme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    MusicPlayerScreen()
                }
            }
        }
    }
}

@Composable
fun MusicPlayerScreen() {
    val context = LocalContext.current
    val dbHelper = remember { DatabaseHelper(context) }
    val audioManager = remember { context.getSystemService(AudioManager::class.java) }
    
    var musicName by remember { mutableStateOf("") }
    var progress by remember { mutableStateOf(0) }
    var duration by remember { mutableStateOf(0) }
    var isPlaying by remember { mutableStateOf(false) }
    var progressText by remember { mutableStateOf("00:00 / 00:00") }
    var errorMessage by remember { mutableStateOf("") }
    var isPrepared by remember { mutableStateOf(false) }
    var currentUri by remember { mutableStateOf<Uri?>(null) }
    var savedProgress by remember { mutableStateOf(0) }
    
    val mediaPlayer = remember { MediaPlayer() }
    val handler = remember { Handler(Looper.getMainLooper()) }
    
    val audioAttributes = remember {
        AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_MEDIA)
            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
            .build()
    }
    
    val audioFocusRequest = remember {
        AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN)
            .setAudioAttributes(audioAttributes)
            .setAcceptsDelayedFocusGain(true)
            .setOnAudioFocusChangeListener { focusChange ->
                when (focusChange) {
                    AudioManager.AUDIOFOCUS_LOSS -> {
                        try { mediaPlayer.pause() } catch (e: Exception) {}
                        isPlaying = false
                    }
                    AudioManager.AUDIOFOCUS_LOSS_TRANSIENT -> {
                        try { mediaPlayer.pause() } catch (e: Exception) {}
                        isPlaying = false
                    }
                    AudioManager.AUDIOFOCUS_GAIN -> {
                        if (!mediaPlayer.isPlaying && isPrepared) {
                            try { mediaPlayer.start() } catch (e: Exception) {}
                            isPlaying = true
                        }
                    }
                }
            }
            .build()
    }
    
    val updateProgressRunnable = remember {
        object : Runnable {
            override fun run() {
                if (isPlaying && mediaPlayer.isPlaying) {
                    try {
                        progress = mediaPlayer.currentPosition
                        updateProgressText(progress, duration) { progressText = it }
                        handler.postDelayed(this, 1000)
                    } catch (e: Exception) {
                        Log.e(TAG, "Failed to update progress", e)
                    }
                }
            }
        }
    }
    
    val pickMusicLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == android.app.Activity.RESULT_OK && result.data != null) {
            val uri = result.data?.data
            uri?.let { 
                try {
                    errorMessage = ""
                    isPrepared = false
                    
                    val name = getMusicName(it, context)
                    musicName = name
                    progress = 0
                    savedProgress = 0
                    duration = 0
                    progressText = "00:00 / 00:00"
                    currentUri = it
                    
                    if (mediaPlayer.isPlaying) {
                        mediaPlayer.stop()
                    }
                    mediaPlayer.reset()
                    mediaPlayer.setAudioAttributes(audioAttributes)
                    mediaPlayer.setDataSource(context, it)
                    mediaPlayer.prepareAsync()
                    Toast.makeText(context, "音乐已加载: $name", Toast.LENGTH_SHORT).show()
                } catch (e: Exception) {
                    Log.e(TAG, "Failed to load music", e)
                    errorMessage = "加载音乐失败: ${e.message}"
                }
            }
        }
    }
    
    val requestPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val allGranted = permissions.all { it.value }
        if (allGranted) {
            pickMusic(pickMusicLauncher)
        } else {
            Toast.makeText(context, "需要权限才能访问音乐文件", Toast.LENGTH_SHORT).show()
        }
    }
    
    LaunchedEffect(Unit) {
        try {
            val savedState = dbHelper.getMusicState()
            if (savedState != null && savedState.fileUri.isNotEmpty()) {
                val uri = Uri.parse(savedState.fileUri)
                currentUri = uri
                musicName = savedState.musicName
                duration = savedState.duration
                savedProgress = savedState.progress
                progress = savedState.progress
                updateProgressText(savedState.progress, savedState.duration) { progressText = it }
                isPrepared = false
                Toast.makeText(context, "上次播放: ${savedState.musicName}", Toast.LENGTH_LONG).show()
            }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to load saved state", e)
        }
        
        mediaPlayer.setOnCompletionListener {
            try {
                isPlaying = false
                handler.removeCallbacks(updateProgressRunnable)
                audioManager.abandonAudioFocusRequest(audioFocusRequest)
                if (musicName.isNotEmpty()) {
                    thread(start = true) {
                        dbHelper.saveMusicState(musicName, progress, duration, currentUri?.toString() ?: "")
                    }
                }
            } catch (e: Exception) {
                Log.e(TAG, "Failed on completion", e)
            }
        }
        
        mediaPlayer.setOnPreparedListener { mp ->
            try {
                Log.d(TAG, "MediaPlayer prepared, duration: ${mp.duration}")
                duration = mp.duration
                isPrepared = true
                if (savedProgress > 0) {
                    mp.seekTo(savedProgress)
                    progress = savedProgress
                }
                updateProgressText(progress, mp.duration) { progressText = it }
            } catch (e: Exception) {
                Log.e(TAG, "Failed on prepared", e)
            }
        }
        
        mediaPlayer.setOnErrorListener { _, what, extra ->
            val errorMsg = when (what) {
                MediaPlayer.MEDIA_ERROR_UNKNOWN -> "未知错误"
                MediaPlayer.MEDIA_ERROR_SERVER_DIED -> "媒体服务器错误"
                MediaPlayer.MEDIA_ERROR_NOT_VALID_FOR_PROGRESSIVE_PLAYBACK -> "不支持流式播放"
                else -> "错误代码: $what"
            }
            Log.e(TAG, "MediaPlayer error: $errorMsg")
            errorMessage = "播放出错: $errorMsg"
            isPlaying = false
            isPrepared = false
            handler.removeCallbacks(updateProgressRunnable)
            false
        }
    }
    
    LaunchedEffect(isPlaying) {
        if (isPlaying) {
            handler.post(updateProgressRunnable)
        } else {
            handler.removeCallbacks(updateProgressRunnable)
        }
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = if (musicName.isEmpty()) "未选择音乐" else musicName,
            fontSize = 20.sp,
            modifier = Modifier.padding(bottom = 10.dp)
        )
        
        if (errorMessage.isNotEmpty()) {
            Text(
                text = errorMessage,
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(bottom = 10.dp)
            )
        }
        
        Text(
            text = progressText,
            fontSize = 18.sp,
            modifier = Modifier.padding(bottom = 30.dp)
        )
        
        androidx.compose.foundation.layout.Row(
            horizontalArrangement = Arrangement.spacedBy(15.dp)
        ) {
            Button(
                onClick = {
                    try {
                        errorMessage = ""
                        if (hasPermissions(context)) {
                            pickMusic(pickMusicLauncher)
                        } else {
                            requestPermissions(requestPermissionLauncher)
                        }
                    } catch (e: Exception) {
                        Log.e(TAG, "Failed to pick music", e)
                        errorMessage = "选择音乐失败: ${e.message}"
                    }
                },
                modifier = Modifier.width(120.dp)
            ) {
                Text("选择音乐")
            }
            
            Button(
                onClick = {
                    try {
                        if (musicName.isEmpty()) {
                            Toast.makeText(context, "请先选择音乐", Toast.LENGTH_SHORT).show()
                            return@Button
                        }
                        if (!isPrepared) {
                            if (currentUri != null && hasPermissions(context)) {
                                try {
                                    mediaPlayer.reset()
                                    mediaPlayer.setAudioAttributes(audioAttributes)
                                    mediaPlayer.setDataSource(context, currentUri!!)
                                    mediaPlayer.prepareAsync()
                                    Toast.makeText(context, "正在加载音乐...", Toast.LENGTH_SHORT).show()
                                } catch (e: Exception) {
                                    Log.e(TAG, "Failed to load music", e)
                                    errorMessage = "加载音乐失败: ${e.message}"
                                }
                                return@Button
                            } else {
                                Toast.makeText(context, "请先选择音乐或授予权限", Toast.LENGTH_SHORT).show()
                                return@Button
                            }
                        }
                        if (isPlaying) {
                            mediaPlayer.pause()
                            isPlaying = false
                            handler.removeCallbacks(updateProgressRunnable)
                            audioManager.abandonAudioFocusRequest(audioFocusRequest)
                            progress = mediaPlayer.currentPosition
                            thread(start = true) {
                                dbHelper.saveMusicState(musicName, progress, duration, currentUri?.toString() ?: "")
                            }
                        } else {
                            val focusResult = audioManager.requestAudioFocus(audioFocusRequest)
                            if (focusResult == AudioManager.AUDIOFOCUS_REQUEST_GRANTED) {
                                try {
                                    mediaPlayer.start()
                                    isPlaying = true
                                    handler.post(updateProgressRunnable)
                                } catch (e: Exception) {
                                    Log.e(TAG, "Failed to start playback", e)
                                    errorMessage = "播放失败: ${e.message}"
                                    audioManager.abandonAudioFocusRequest(audioFocusRequest)
                                }
                            } else {
                                Toast.makeText(context, "无法获取音频焦点", Toast.LENGTH_SHORT).show()
                            }
                        }
                    } catch (e: Exception) {
                        Log.e(TAG, "Play button error", e)
                        errorMessage = "操作失败: ${e.message}"
                    }
                },
                modifier = Modifier.width(100.dp)
            ) {
                Text(if (isPlaying) "暂停" else "播放")
            }
            
            Button(
                onClick = {
                    try {
                        if (mediaPlayer.isPlaying) {
                            mediaPlayer.stop()
                        }
                    } catch (e: Exception) {
                        Log.e(TAG, "Failed to stop", e)
                    }
                    isPlaying = false
                    isPrepared = false
                    handler.removeCallbacks(updateProgressRunnable)
                    audioManager.abandonAudioFocusRequest(audioFocusRequest)
                    progress = mediaPlayer.currentPosition
                    thread(start = true) {
                        dbHelper.saveMusicState(musicName, progress, duration, currentUri?.toString() ?: "")
                    }
                },
                modifier = Modifier.width(100.dp)
            ) {
                Text("停止")
            }
        }
    }
}

private fun updateProgressText(currentProgress: Int, totalDuration: Int, callback: (String) -> Unit) {
    val minutes = currentProgress / 1000 / 60
    val seconds = (currentProgress / 1000) % 60
    val totalMinutes = totalDuration / 1000 / 60
    val totalSeconds = (totalDuration / 1000) % 60
    callback(String.format("%02d:%02d / %02d:%02d", minutes, seconds, totalMinutes, totalSeconds))
}

private fun hasPermissions(context: android.content.Context): Boolean {
    val permissions = getRequiredPermissions()
    return permissions.all {
        ContextCompat.checkSelfPermission(context, it) == PackageManager.PERMISSION_GRANTED
    }
}

private fun getRequiredPermissions(): Array<String> {
    return if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
        arrayOf(Manifest.permission.READ_MEDIA_AUDIO)
    } else {
        arrayOf(
            Manifest.permission.READ_EXTERNAL_STORAGE,
            Manifest.permission.WRITE_EXTERNAL_STORAGE
        )
    }
}

private fun requestPermissions(launcher: androidx.activity.result.ActivityResultLauncher<Array<String>>) {
    launcher.launch(getRequiredPermissions())
}

private fun pickMusic(launcher: androidx.activity.result.ActivityResultLauncher<Intent>) {
    val intent = Intent(Intent.ACTION_GET_CONTENT)
    intent.type = "*/*"
    intent.addCategory(Intent.CATEGORY_OPENABLE)
    intent.putExtra(Intent.EXTRA_MIME_TYPES, arrayOf(
        "audio/mpeg", "audio/flac", "audio/wav", "audio/mp3", "audio/ogg", "audio/aac"
    ))
    launcher.launch(intent)
}

private fun getMusicName(uri: Uri, context: android.content.Context): String {
    var name = "unknown"
    try {
        val cursor = context.contentResolver.query(uri, null, null, null, null)
        if (cursor != null && cursor.moveToFirst()) {
            val nameIndex = cursor.getColumnIndex("display_name")
            if (nameIndex >= 0) {
                name = cursor.getString(nameIndex)
            } else {
                name = uri.lastPathSegment ?: "unknown"
            }
            cursor.close()
        } else {
            name = uri.lastPathSegment ?: "unknown"
        }
    } catch (e: Exception) {
        Log.e(TAG, "Failed to get music name", e)
        name = uri.lastPathSegment ?: "unknown"
    }
    return name
}