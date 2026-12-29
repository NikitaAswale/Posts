package com.example.posts

import android.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Post_UI(viewModel: PostViewModel = viewModel()) {

    val posts by viewModel.posts.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Image(
                            painterResource(R.drawable.ic_dialog_email), contentDescription = "",
                            colorFilter = ColorFilter.tint(Color.White),
                            modifier = Modifier
                                .shadow(2.dp, RoundedCornerShape(10.dp))
                                .background(Color.Blue)
                                .padding(6.dp)
                        )

                        Spacer(Modifier.width(6.dp))

                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.SpaceEvenly,
                            horizontalAlignment = Alignment.Start
                        ) {
                            Row() {
                                Text(
                                    "Posts",
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(modifier = Modifier.width(6.dp))

                                Text(
                                    "${posts.size}",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Blue,
                                    modifier = Modifier
                                        .shadow(1.dp, RoundedCornerShape(10.dp))
                                        .background(Color(0xFFADD8E6))
                                        .padding(start = 3.dp, end = 3.dp)
                                )
                            }
                            Text(
                                "Compact Index",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
//                            Image(painterResource(R.drawable.ic_menu_send), contentDescription = "")
//                            Text("Expand",
//                                fontSize = 14.sp,
//                                fontWeight = FontWeight.Bold
//                            )
                    }
                }
            )
        },
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                bottom_Items(
                    image = R.drawable.ic_dialog_email,
                    title = "Posts"
                )

                bottom_Items(
                    image = R.drawable.ic_search_category_default,
                    title = "Categories"
                )

                bottom_Items(
                    image = R.drawable.ic_menu_save,
                    title = "Bookmarks"
                )

                bottom_Items(
                    image = R.drawable.presence_online,
                    title = "Profile"
                )
            }

        }
    ) { paddingValues ->

        Column(modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(start = 20.dp)) {

            Row(modifier = Modifier.fillMaxWidth()) {

                OutlinedTextField(
                    value = "", onValueChange = {},
                    label = {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Start,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_search_category_default),
                                contentDescription = "",
                                modifier = Modifier.size(20.dp)
                            )

                            Spacer(modifier = Modifier.width(6.dp))

                            Text("Filter by title, body, or id")
                        }
                    }
                )
            }

            Modifier.height(80.dp)

            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween) {
                Text("${posts.size} Entries")
                Text("userID . id . title . body",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = Color.Gray
                )
            }

            LazyColumn() {
                items(posts){
                    post->
                    CardView(post)
                }
            }
        }
    }

}


@Composable
fun bottom_Items(image: Int, title: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painterResource(id = image), contentDescription = "",
            modifier = Modifier.size(24.dp),
            colorFilter = ColorFilter.tint(color = Color.Gray)
        )

        Text(
            text = title,
            fontSize = 12.sp
        )
    }
}

@Composable
fun CardView(post: Posts) {

    var expanded by remember {
        mutableStateOf(false)
    }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(2.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Row(modifier = Modifier.fillMaxWidth().padding(16.dp)) {

            Text(
                "#${post.id}",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Blue,
                modifier = Modifier
                    .shadow(2.dp, RoundedCornerShape(5.dp))
                    .background(Color(0xFFADD8E6))
                    .padding(start = 4.dp, top = 2.dp, bottom = 2.dp, end = 4.dp)
            )

            Column(modifier = Modifier.padding(start = 8.dp)) {

                Text(
                    "${post.title}",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Text(
                    "${post.body}",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = Color.Gray,
                    maxLines = if (expanded) Int.MAX_VALUE else 3,
                    overflow = TextOverflow.Ellipsis
                )

                Row(modifier = Modifier) {

                    Row(horizontalArrangement = Arrangement.Center) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_menu_send),
                            contentDescription = "",
                            modifier = Modifier.size(20.dp)
                        )
                        Text("2")
                    }

                    Spacer(Modifier.width(20.dp))

                    Row(horizontalArrangement = Arrangement.Center) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_menu_revert),
                            contentDescription = "",
                            modifier = Modifier.size(20.dp)
                        )
                        Text("5")
                    }

                    Spacer(Modifier.width(30.dp))

                    Text(
                        text = if (expanded) "Read Less" else "Read Full",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Blue,
                        modifier = Modifier.clickable{
                            expanded = !expanded
                        }
                    )
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                Image(
                    painterResource(R.drawable.ic_menu_save),
                    contentDescription = "",
                    modifier = Modifier.size(20.dp),
                    colorFilter = ColorFilter.tint(color = Color.Gray)
                )
            }
        }
    }
}