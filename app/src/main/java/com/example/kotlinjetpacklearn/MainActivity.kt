package com.example.kotlinjetpacklearn

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kotlinjetpacklearn.coreComponents.NetworkStateHandler
import com.example.kotlinjetpacklearn.coreComponents.NetworkStateListener
import com.example.kotlinjetpacklearn.fundamental.AccessStringResource
import com.example.kotlinjetpacklearn.fundamental.Greeting
import com.example.kotlinjetpacklearn.ui.theme.KotlinJetpackLearnTheme
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Card
import androidx.compose.ui.layout.ContentScale
import com.example.kotlinjetpacklearn.dataClass.ItemList

class MainActivity : ComponentActivity(), NetworkStateListener by NetworkStateHandler() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // MyScafold()
            LazyColumnWithStickyHeader()


        }
    }
}

//Scafold
@Composable
fun MyScafold() {
    Scaffold(
        topBar = {
            MyTopAppBar()

        },
        bottomBar = {
            MyBottomAppBar()
        }

    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            MyLazyColumn()
        }
    }
}


@OptIn(ExperimentalFoundationApi::class)
@Composable
fun LazyColumnWithStickyHeader() {
    val groupedItems = mapOf(
        "Car" to listOf(
            ItemList("Bmw", "This is BMW Car", R.drawable.image_one),
            ItemList("Audi", "This is Audi Car", R.drawable.image_two),
            ItemList("Mercedes", "This is Mercedes Car", R.drawable.image_three),
            ItemList("Jaguar", "This is Jaguar Car", R.drawable.image_four),
        ),
        //"Bike" to listOf("Yamaha","Honda","Kawasaki","Suzuki","Harley Davidson"),

    )
    val myCar = groupedItems["Car"]

    LazyColumn() {
        groupedItems.forEach { (header, items) ->
            stickyHeader {
                MyCustomHeader(header)
            }
            items(items) { item ->
                MyCardItem(item)
            }
        }
    }
}

@Composable
fun MyCustomHeader(title: String) {
    Text(
        text = title,
        fontSize = 24.sp,
        color = Color.White,
        modifier = Modifier
            .padding(10.dp)
            .background(Color.Blue.copy(alpha = 0.5f))
            .fillMaxWidth()

    )
}

@Composable
fun MyCardItem(item: ItemList) {

    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(
                vertical = 16.dp
            )
        ) {
            Image(
                painter = painterResource(id = item.image),
                contentDescription = "image",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = item.title)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = item.description)
        }

    }
}


@Composable
fun MyLazyColumn() {
    val itemsList = listOf<String>(
        "Rifat Hasan Priyo", "This is Kotlin", "Never Give Up"
    )
    LazyColumn(

    ) {
        items(itemsList) { item ->
            MyCustomItem(item)

        }
    }
}

@Composable
fun MyCustomItem(itemTitle: String) {
    Row() {
        Row(
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = itemTitle,
                fontSize = 42.sp,
                color = Color.White,
                modifier = Modifier.background(Color.Blue)
            )

        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyTopAppBar() {
    TopAppBar(
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Image(
                    painter = painterResource(id = R.drawable.garibook_logo),
                    contentDescription = "garibook logo",
                    modifier = Modifier.size(32.dp)

                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    "garibook",
                    color = Color.Black
                )
            }
        },
        actions = {
            IconButton(
                onClick = {

                }
            )

            {
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = "Notifications",
                    tint = Color.Blue
                )
            }
            IconButton(
                onClick = {

                }
            )

            {
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = "Notifications",
                    tint = Color.Blue
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.White
        )
    )
}

@Composable
fun MyBottomAppBar() {
    BottomAppBar() {
        val context = LocalContext.current

        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(
                onClick = {

                    Toast.makeText(
                        context,
                        "you clicked 1st icon",
                        Toast.LENGTH_SHORT
                    ).show()
                }) {
                Icon(
                    painter = painterResource(id = R.drawable.outline_home_24),
                    contentDescription = "Home",
                    tint = Color.Blue

                )
            }

            IconButton(
                onClick = {
                    Toast.makeText(
                        context,
                        "you clicked 2nd icon",
                        Toast.LENGTH_SHORT
                    ).show()
                }) {
                Icon(
                    painter = painterResource(id = R.drawable.outline_bookmarks_24),
                    contentDescription = "bookmark",
                    tint = Color.Blue

                )
            }

            IconButton(
                onClick = {
                    Toast.makeText(
                        context,
                        "you clicked 3rd icon",
                        Toast.LENGTH_SHORT
                    ).show()
                }) {
                Icon(
                    painter = painterResource(id = R.drawable.outline_action_key_24),
                    contentDescription = "Action Key",
                    tint = Color.Blue

                )
            }
        }

    }
}

@Composable
fun MySurface() {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        Surface(
            modifier = Modifier.size(100.dp),
            color = Color.Blue,
            contentColor = colorResource(id = R.color.black),
            shadowElevation = 1.dp,
            border = BorderStroke(1.dp, Color.Blue)
        ) {
            Column(
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxSize()
            ) {
                Text(
                    text = "This is First text",
                    color = Color.White
                )
                Text("This is 2nd text")
            }
        }
    }
}