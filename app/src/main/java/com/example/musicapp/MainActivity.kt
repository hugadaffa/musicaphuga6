package com.example.musicapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

// 1. Data class diperbarui: menggunakan Int untuk ID resource gambar lokal
data class Artist(val name: String, val genre: String, val imageRes: Int, val bio: String, val songs: List<String>)

class MainActivity : ComponentActivity() {

    // Pastikan Anda memiliki gambar di res/drawable dengan nama sesuai di bawah
    // Contoh: R.drawable.michael_jackson
    private val artistList = listOf(
        Artist("Michael Jackson", "Pop", R.drawable.michael_jackson, "The King of Pop.", listOf("Billie Jean", "Beat It", "Thriller")),
        Artist("Drake", "Hip Hop", R.drawable.drake, "Rapper Kanada.", listOf("God's Plan", "Hotline Bling", "One Dance")),
        Artist("Reality Club", "Indie Rock", R.drawable.reality_club, "Band indie.", listOf("Is It The Answer", "Anything You Want", "Alexandra")),
        Artist("Hindia", "Indie Pop", R.drawable.hindia, "Solois.", listOf("Evaluasi", "Secukupnya", "Rumah ke Rumah")),
        Artist("Feast", "Rock", R.drawable.feast, "Band rock.", listOf("Peradaban", "Kelelawar", "Aliansi")),
        Artist("Tyler, the Creator", "Hip Hop", R.drawable.tyler, "Musisi visioner.", listOf("EARFQUAKE", "See You Again", "I THINK")),
        Artist("Lil Nas X", "Rap", R.drawable.lil_nas_x, "Sensasi internet.", listOf("Old Town Road", "Industry Baby", "MONTERO"))
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(primary = Color(0xFF1DB954), background = Color(0xFF121212), surface = Color(0xFF121212))) {
                val navController = rememberNavController()
                Scaffold(
                    bottomBar = {
                        NavigationBar(containerColor = Color(0xFF181818)) {
                            NavigationBarItem(icon = { Icon(Icons.Default.Home, null) }, label = { Text("Home") }, selected = false, onClick = { navController.navigate("home") })
                            NavigationBarItem(icon = { Icon(Icons.Default.Search, null) }, label = { Text("Search") }, selected = false, onClick = { /* TODO */ })
                            NavigationBarItem(icon = { Icon(Icons.Default.Person, null) }, label = { Text("Profil") }, selected = false, onClick = { navController.navigate("profile") })
                        }
                    }
                ) { padding ->
                    NavHost(navController, startDestination = "home", modifier = Modifier.padding(padding)) {
                        composable("home") { HomeScreen(navController, artistList) }
                        composable("profile") { ProfileScreen() }
                        composable("detail/{name}") { backStackEntry ->
                            val name = backStackEntry.arguments?.getString("name")
                            DetailScreen(artistList.find { it.name == name })
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileScreen() {
    Column(modifier = Modifier.fillMaxSize().background(Color(0xFF121212)).padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        // Foto Profil Anda (Pastikan ada file foto_profil.jpg/png di drawable)
        Image(
            painter = painterResource(id = R.drawable.foto_profil),
            contentDescription = "Foto Profil",
            modifier = Modifier.size(120.dp).clip(RoundedCornerShape(50)),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text("Daffa Adyatama Huga", color = Color.White, style = MaterialTheme.typography.headlineMedium)
        Text("NIM: G.211.24.0040", color = Color.LightGray)
    }
}

@Composable
fun HomeScreen(navController: NavController, artistList: List<Artist>) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(artistList) { artist ->
            ArtistItem(artist) { navController.navigate("detail/${artist.name}") }
        }
    }
}

@Composable
fun ArtistItem(artist: Artist, onClick: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().clickable { onClick() }, shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFF282828))) {
        Column {
            Image(
                painter = painterResource(id = artist.imageRes),
                contentDescription = artist.name,
                modifier = Modifier.fillMaxWidth().height(150.dp).clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)),
                contentScale = ContentScale.Crop
            )
            Column(modifier = Modifier.padding(12.dp)) {
                Text(artist.name, color = Color.White, fontWeight = FontWeight.Bold)
                Text(artist.genre, color = Color.Gray, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
fun DetailScreen(artist: Artist?) {
    artist?.let {
        Column(modifier = Modifier.fillMaxSize().background(Color(0xFF121212)).verticalScroll(rememberScrollState())) {
            Box(modifier = Modifier.height(300.dp)) {
                Image(painter = painterResource(id = it.imageRes), contentDescription = it.name, modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                Box(modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(colors = listOf(Color.Transparent, Color(0xFF121212)), startY = 300f)))
                Text(it.name, modifier = Modifier.align(Alignment.BottomStart).padding(24.dp), style = MaterialTheme.typography.headlineLarge, color = Color.White, fontWeight = FontWeight.Bold)
            }
            Column(modifier = Modifier.padding(24.dp)) {
                Text("Bio", color = Color.White, style = MaterialTheme.typography.titleLarge)
                Text(it.bio, color = Color.LightGray)
                Spacer(modifier = Modifier.height(24.dp))
                Text("Popular Songs", color = Color.White, style = MaterialTheme.typography.titleLarge)
                it.songs.forEach { song -> Text("• $song", color = Color.LightGray) }
            }
        }
    }
}