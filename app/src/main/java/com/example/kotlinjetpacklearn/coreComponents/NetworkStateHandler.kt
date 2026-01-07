package com.example.kotlinjetpacklearn.coreComponents

import android.content.Context
import android.util.Log
import androidx.lifecycle.LifecycleOwner

class NetworkStateHandler : NetworkStateListener {
    override fun observeNetworkState(context: Context, lifecycleOwner: LifecycleOwner) {
        Log.v("Tagy","Observing the network state")
    }
}