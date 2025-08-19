package com.mordecai.zipline

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.mordecai.zipline.databinding.ActivityMainBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var mBinding: ActivityMainBinding

    private val scope = MainScope()
    private var androidLoggerZL: AndroidLoggerZL? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mBinding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(mBinding.root)

        androidLoggerZL = AndroidLoggerZL(applicationContext, scope)
        androidLoggerZL?.start()
        
        init()
    }

    private fun init() = lifecycleScope.launch {


    }
    override fun onDestroy() {
        androidLoggerZL?.close()
        scope.cancel()
        super.onDestroy()
    }
}

fun Any?.info() {
    Log.d("zipline", this.toString())
}