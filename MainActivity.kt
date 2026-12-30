package com.shikantoptical.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ShikantApp() }
    }
}

private val Navy = androidx.compose.ui.graphics.Color(0xFF102A43)
private val Teal = androidx.compose.ui.graphics.Color(0xFF0F9D98)
private val Canvas = androidx.compose.ui.graphics.Color(0xFFF4F7FA)

@Composable
fun ShikantApp() {
    val nav = rememberNavController()
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Navy, secondary = Teal, background = Canvas,
            surface = androidx.compose.ui.graphics.Color.White
        )
    ) {
        Scaffold(
            bottomBar = { AppBottomBar(nav) },
            containerColor = Canvas
        ) { padding ->
            NavHost(navController = nav, startDestination = "dashboard",
                modifier = Modifier.padding(padding)) {
                composable("dashboard") { DashboardScreen() }
                composable("customers") { SimpleScreen("Customers", "Customer records and search will be built in Phase 3.", Icons.Default.People) }
                composable("billing") { SimpleScreen("Billing", "Invoices and payments will be built in Phase 5.", Icons.Default.ReceiptLong) }
                composable("reminders") { SimpleScreen("Reminders", "Six-month follow-ups will be built in Phase 6.", Icons.Default.Notifications) }
                composable("more") { SimpleScreen("More", "Inventory, reports, backup and settings will be added in later phases.", Icons.Default.MoreHoriz) }
            }
        }
    }
}

data class NavItem(val route: String, val label: String, val icon: ImageVector)

@Composable
private fun AppBottomBar(nav: NavHostController) {
    val items = listOf(
        NavItem("dashboard", "Home", Icons.Default.Dashboard),
        NavItem("customers", "Customers", Icons.Default.People),
        NavItem("billing", "Billing", Icons.Default.ReceiptLong),
        NavItem("reminders", "Reminders", Icons.Default.Notifications),
        NavItem("more", "More", Icons.Default.Menu)
    )
    NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
        val current = nav.currentBackStackEntryAsState().value?.destination?.route
        items.forEach { item ->
            NavigationBarItem(
                selected = current == item.route,
                onClick = { nav.navigate(item.route) { launchSingleTop = true; restoreState = true } },
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label) }
            )
        }
    }
}

@Composable
private fun DashboardScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column {
                Text("SHIKANT OPTICAL", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = Navy)
                Text("Smart Eye Care & Shop Management", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        item {
            Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Navy)) {
                Column(Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Welcome back", color = androidx.compose.ui.graphics.Color.White.copy(alpha = .8f))
                    Text("Your shop at a glance", color = androidx.compose.ui.graphics.Color.White, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text("Offline-first shop management", color = androidx.compose.ui.graphics.Color.White.copy(alpha = .8f))
                }
            }
        }
        item {
            Text("Overview", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = Navy)
        }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    MetricCard("Customers", "—", Icons.Default.People, Modifier.weight(1f))
                    MetricCard("Today's sales", "—", Icons.Default.TrendingUp, Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    MetricCard("Monthly sales", "—", Icons.Default.CalendarMonth, Modifier.weight(1f))
                    MetricCard("Outstanding", "—", Icons.Default.AccountBalanceWallet, Modifier.weight(1f))
                }
            }
        }
        item {
            Card(shape = RoundedCornerShape(16.dp)) {
                Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Getting started", fontWeight = FontWeight.Bold, color = Navy)
                    Text("The project shell and navigation are ready. Live totals will be connected to Room database queries in the database phase.")
                }
            }
        }
    }
}

@Composable
private fun MetricCard(title: String, value: String, icon: ImageVector, modifier: Modifier = Modifier) {
    Card(modifier = modifier, shape = RoundedCornerShape(16.dp)) {
        Column(Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Icon(icon, contentDescription = null, tint = Teal)
            Text(title, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(value, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = Navy)
        }
    }
}

@Composable
private fun SimpleScreen(title: String, description: String, icon: ImageVector) {
    Column(
        Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Icon(icon, contentDescription = null, tint = Teal, modifier = Modifier.size(38.dp))
        Text(title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = Navy)
        Text(description, style = MaterialTheme.typography.bodyLarge)
        Text("This section is not implemented yet; no sample customer or sales data is being shown.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
