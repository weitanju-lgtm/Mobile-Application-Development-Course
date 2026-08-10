package com.example.experiment3

import android.app.Service
import android.content.Intent
import android.os.Binder
import android.os.IBinder
import android.widget.Toast

class MyService : Service() {
    private val binder = MyBinder()
    private var messageFromActivity: String = ""

    inner class MyBinder : Binder() {
        fun getService(): MyService = this@MyService

        fun sendMessageToService(message: String) {
            this@MyService.sendMessageToService(message)
        }

        fun getMessageFromService(): String {
            return "Service响应: 已收到消息 '$messageFromActivity'"
        }
    }

    override fun onBind(intent: Intent): IBinder {
        Toast.makeText(this, "Service已绑定", Toast.LENGTH_SHORT).show()
        return binder
    }

    override fun onCreate() {
        super.onCreate()
        Toast.makeText(this, "Service创建", Toast.LENGTH_SHORT).show()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Toast.makeText(this, "Service启动", Toast.LENGTH_SHORT).show()
        return START_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
        Toast.makeText(this, "Service销毁", Toast.LENGTH_SHORT).show()
    }

    fun sendMessageToService(message: String) {
        this.messageFromActivity = message
        Toast.makeText(this, "Service收到消息: $message", Toast.LENGTH_LONG).show()
    }

    fun getCurrentMessage(): String {
        return messageFromActivity
    }
}