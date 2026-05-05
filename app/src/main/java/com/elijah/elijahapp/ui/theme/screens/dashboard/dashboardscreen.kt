package com.elijah.elijahapp.ui.theme.screens.dashboard

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.elijah.elijahapp.Navigation.*
import com.elijah.elijahapp.R
import com.elijah.elijahapp.ui.theme.NewOrange

// Data model for Bottom Navigation Items
sealed class BottomNavItem(val title: String, val icon: ImageVector, val route: String) {
    object Home : BottomNavItem("Home", Icons.Default.Home, ROUTE_DASHBOARD)
    object Alerts : BottomNavItem("Alerts", Icons.Default.Notifications, "alerts_route")
    object Profile : BottomNavItem("Profile", Icons.Default.Person, "profile_route")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(navController: NavController) {
    Scaffold(
        bottomBar = { DashboardBottomBar(navController) }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color(0xFFF8F9FA))
        ) {
            // Header
            item { HeaderSection() }
            
            item { Spacer(modifier = Modifier.height(30.dp)) }

            // Grid Section
            item {
                QuickServicesSection(navController)
            }
            
            item { Spacer(modifier = Modifier.height(20.dp)) }
        }
    }
}

@Composable
fun DashboardBottomBar(navController: NavController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.Alerts,
        BottomNavItem.Profile
    )

    NavigationBar(
        containerColor = Color.White,
        tonalElevation = 8.dp
    ) {
        items.forEach { item ->
            val selected = currentRoute == item.route

            NavigationBarItem(
                selected = selected,
                onClick = { 
                    if (currentRoute != item.route) {
                        navController.navigate(item.route) 
                    }
                },
                icon = { Icon(item.icon, contentDescription = item.title) },
                label = { Text(item.title) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = NewOrange,
                    selectedTextColor = NewOrange,
                    indicatorColor = NewOrange.copy(alpha = 0.1f)
                )
            )
        }
    }
}

@Composable
fun HeaderSection() {
    Box(modifier = Modifier.fillMaxWidth().height(260.dp)) {
        // Main Header Card
        Card(
            modifier = Modifier.fillMaxWidth().height(200.dp),
            shape = RoundedCornerShape(bottomStart = 50.dp, bottomEnd = 50.dp),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Brush.verticalGradient(listOf(NewOrange, Color(0xFFFF8C00))))
                    .padding(20.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = { /* TODO */ }) {
                            Icon(Icons.Default.Menu, "Menu", tint = Color.White)
                        }
                        Text(
                            text = "Dashboard",
                            style = MaterialTheme.typography.titleLarge.copy(
                                color = Color.White, 
                                fontWeight = FontWeight.Bold
                            )
                        )
                        IconButton(onClick = { /* TODO */ }) {
                            Icon(Icons.Default.Search, "Search", tint = Color.White)
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Explore the best shopping centers and shops in your area with our guide.",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = Color.White.copy(alpha = 0.9f)
                        )
                    )
                }
            }
        }

        // Overlapping Featured Card
        FeaturedCard(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(horizontal = 20.dp)
        )
    }
}

@Composable
fun FeaturedCard(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth().height(160.dp),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(12.dp)
    ) {
        Box {
            Image(
                painter = painterResource(id = R.drawable.manchester),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(0.7f))))
            )
            Text(
                text = "Featured Mall",
                modifier = Modifier.align(Alignment.BottomStart).padding(16.dp),
                style = MaterialTheme.typography.headlineSmall.copy(
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            )
        }
    }
}

@Composable
fun QuickServicesSection(navController: NavController) {
    val dashItems = remember {
        listOf(
            DashData("Home", R.drawable.icon2, ROUTE_HOME),
            DashData("About", R.drawable.icon3, ROUTE_ABOUT),
            DashData("Contacts", null, ROUTE_CONTACT, Icons.Default.ContactPage),
            DashData("Products", R.drawable.icon5, ROUTE_ITEM),
            DashData("Baraka", R.drawable.icon1, ROUTE_BARAKA),
            DashData("Form", R.drawable.icon1, ROUTE_FORM1)
        )
    }

    Column(modifier = Modifier.padding(horizontal = 20.dp)) {
        Text(
            text = "Quick Services",
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            ),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        dashItems.chunked(2).forEach { rowItems ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(15.dp)
            ) {
                rowItems.forEach { item ->
                    DashboardItemCard(item, navController, modifier = Modifier.weight(1f))
                }
                // Maintain grid alignment if there's only one item in the row
                if (rowItems.size == 1) Spacer(modifier = Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(15.dp))
        }
    }
}

data class DashData(val name: String, val icon: Int?, val route: String, val vector: ImageVector? = null)

@Composable
fun DashboardItemCard(item: DashData, navController: NavController, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .height(120.dp)
            .clickable { navController.navigate(item.route) },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            if (item.icon != null) {
                Image(
                    painter = painterResource(id = item.icon),
                    contentDescription = null,
                    modifier = Modifier.size(45.dp)
                )
            } else if (item.vector != null) {
                Icon(
                    imageVector = item.vector,
                    contentDescription = null,
                    modifier = Modifier.size(45.dp),
                    tint = NewOrange
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = item.name,
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardScreenPreview() {
    DashboardScreen(rememberNavController())
}
