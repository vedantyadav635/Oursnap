package com.example.oursnap

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.oursnap.ui.theme.OursnapTheme

import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.graphics.vector.ImageVector

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity




class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OursnapTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavItem(
                    label = "Chat",
                    icon = Icons.Filled.ChatBubble,
                    selected = selectedTab == 0
                ) { selectedTab = 0 }

                NavItem(
                    label = "Snaps",
                    icon = Icons.Filled.CameraAlt,
                    selected = selectedTab == 1
                ) { selectedTab = 1 }

                NavItem(
                    label = "Moments",
                    icon = Icons.Filled.Favorite,
                    selected = selectedTab == 2
                ) { selectedTab = 2 }

                NavItem(
                    label = "Profile",
                    icon = Icons.Filled.Person,
                    selected = selectedTab == 3
                ) { selectedTab = 3 }


            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            when (selectedTab) {
                0 -> ChatScreen()
                1 -> SnapsScreen()
                2 -> MomentsScreen()
                3 -> ProfileScreen()
            }
        }
    }
}

@Composable
fun RowScope.NavItem(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit
) {
    NavigationBarItem(
        selected = selected,
        onClick = onClick,
        icon = { Icon(icon, contentDescription = label) },
        label = { Text(label) }
    )
}

// ================= CHAT SCREEN =================

@Composable
fun ChatScreen() {
    var message by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Text(
            text = "Suhani ❤️",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp)
        )

        HorizontalDivider()

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(16.dp)
        ) {
            MessageBubble("Hey ❤️", false)
            Spacer(Modifier.height(8.dp))
            MessageBubble("Hi 😊", true)
            Spacer(Modifier.height(8.dp))
            MessageBubble("Miss you 🥺", false)
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextField(
                value = message,
                onValueChange = { message = it },
                placeholder = { Text("Type a message") },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(24.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFF2F2F2),
                    unfocusedContainerColor = Color(0xFFF2F2F2),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )
            Spacer(Modifier.width(8.dp))
            Button(
                onClick = { message = "" },
                shape = RoundedCornerShape(24.dp)
            ) {
                Text("Send")
            }
        }
    }
}

@Composable
fun MessageBubble(text: String, isMe: Boolean) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isMe) Arrangement.End else Arrangement.Start
    ) {
        Box(
            modifier = Modifier
                .background(
                    if (isMe) Color(0xFFFF5A7A) else Color(0xFFE5E5EA),
                    shape = RoundedCornerShape(16.dp)
                )
                .padding(12.dp)
        ) {
            Text(text, color = if (isMe) Color.White else Color.Black)
        }
    }
}

// ================= OTHER SCREENS =================

@Composable
fun SnapsScreen() {
    CenterText("""📸 Snaps
(View once photos)""")
}

// ================= MOMENTS =================

@Composable
fun MomentsScreen() {
    var unlocked by remember { mutableStateOf(false) }

    if (unlocked) {
        MomentsGallery()
    } else {
        MomentsLockScreen(
            onUnlock = { unlocked = true }
        )
    }
}

@Composable
fun MomentsLockScreen(onUnlock: () -> Unit) {
    val activity = LocalContext.current as FragmentActivity

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            Text("🔒", fontSize = 64.sp)

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Moments",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Private memories just for us",
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    showBiometricPrompt(
                        activity = activity,
                        onSuccess = onUnlock
                    )
                }
            ) {
                Text("Unlock")
            }
        }
    }
}

@Composable
fun MomentsGallery() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp)
    ) {
        Text(
            text = "Moments ❤️",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier.fillMaxSize()
        ) {
            items(9) {
                MomentCard()
            }
        }
    }
}

@Composable
fun MomentCard() {
    Box(
        modifier = Modifier
            .padding(6.dp)
            .aspectRatio(1f)
            .background(
                Color(0xFFF2F2F2),
                RoundedCornerShape(12.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Text("📷")
    }
}

fun showBiometricPrompt(
    activity: FragmentActivity,
    onSuccess: () -> Unit
) {
    val executor = ContextCompat.getMainExecutor(activity)

    val biometricPrompt = BiometricPrompt(
        activity,
        executor,
        object : BiometricPrompt.AuthenticationCallback() {
            override fun onAuthenticationSucceeded(
                result: BiometricPrompt.AuthenticationResult
            ) {
                super.onAuthenticationSucceeded(result)
                onSuccess()
            }
        }
    )

    val promptInfo = BiometricPrompt.PromptInfo.Builder()
        .setTitle("Unlock Moments")
        .setSubtitle("Authenticate to view private memories")
        .setNegativeButtonText("Use PIN")
        .build()

    biometricPrompt.authenticate(promptInfo)
}



@Composable
fun ProfileScreen() {
    CenterText("👤 Profile")
}

@Composable
fun CenterText(text: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text, fontSize = 20.sp)
    }
}
