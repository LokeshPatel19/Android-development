package com.example.linktech.counterButton

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

class CounterActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var counter by rememberSaveable {
                mutableIntStateOf(0)
            }

            var isLike by rememberSaveable {
                mutableStateOf(false)
            }

            // Like count state
            var likeCount by rememberSaveable {
                mutableIntStateOf(0)
            }

            CounterUI(
                counter = counter,
                onIncrease = {
                    counter++
                },
                onDecrease = {
                    if (counter > 0) {
                        counter--
                    }
                },
                isLike = isLike,
                likeCount = likeCount,// 1. Pass the Boolean value
                onLikeToggle = {

                    if (isLike) {
                        isLike = false
                        likeCount--
                    } else {
                        isLike = true
                        likeCount++
                    }
                }
            )
        }
    }
}