package com.example.kotlinjetpacklearn.coreComponents

import android.content.Context
import androidx.compose.runtime.CompositionContext
import androidx.lifecycle.LifecycleOwner

interface NetworkStateListener{
    fun observeNetworkState(context: Context, lifecycleOwner: LifecycleOwner)
}