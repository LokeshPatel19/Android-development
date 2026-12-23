package com.example.linktech.counterButton

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun CounterUI(
    counter : Int,
    onIncrease : () -> Unit,
    onDecrease : () -> Unit,
    isLike : Boolean,
    likeCount : Int,
    onLikeToggle : () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {
        Text("Counter : $counter")

        Row {
            Button(
                onClick = onIncrease
            ) {
                Text("Increment")
            }

            Spacer(modifier = Modifier.width(12.dp))

            Button(
                onClick = onDecrease
            ) {
                Text("Decrement")
            }
        }

        IconButton(
            onClick = onLikeToggle           // Runs the toggle function on click
        ) {
            if (!isLike) {                   // Reads the Boolean state
                Icon(
                    imageVector = Icons.Default.FavoriteBorder,
                    contentDescription = "Like",
                    tint = Color.Gray
                )
            } else {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = "Unlike",
                    tint = Color.Red
                )
            }
        }

        Text("likes $likeCount")
    }
}

