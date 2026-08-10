package com.example.experiment3

import android.content.ComponentName
import android.content.Intent
import android.content.ServiceConnection
import android.os.Bundle
import android.os.IBinder
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var editText: EditText
    private lateinit var textView: TextView
    private var myService: MyService? = null
    private var isServiceBound = false

    private val serviceConnection = object : ServiceConnection {
        override fun onServiceConnected(name: ComponentName, service: IBinder) {
            val binder = service as MyService.MyBinder
            myService = binder.getService()
            isServiceBound = true
            Toast.makeText(this@MainActivity, "Service绑定成功", Toast.LENGTH_SHORT).show()
        }

        override fun onServiceDisconnected(name: ComponentName) {
            myService = null
            isServiceBound = false
            Toast.makeText(this@MainActivity, "Service解绑", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_a)

        editText = findViewById(R.id.editText)
        textView = findViewById(R.id.textView)

        val btnStartB: Button = findViewById(R.id.btnStartB)
        btnStartB.setOnClickListener {
            val message = editText.text.toString()
            if (message.isNotEmpty()) {
                val intent = Intent(this, ActivityB::class.java)
                intent.putExtra("MESSAGE", message)
                startActivity(intent)
            } else {
                Toast.makeText(this, "请输入消息", Toast.LENGTH_SHORT).show()
            }
        }

        val btnBindService: Button = findViewById(R.id.btnBindService)
        btnBindService.setOnClickListener {
            if (!isServiceBound) {
                val intent = Intent(this, MyService::class.java)
                bindService(intent, serviceConnection, BIND_AUTO_CREATE)
            } else {
                Toast.makeText(this, "Service已绑定", Toast.LENGTH_SHORT).show()
            }
        }

        val btnUnbindService: Button = findViewById(R.id.btnUnbindService)
        btnUnbindService.setOnClickListener {
            if (isServiceBound) {
                unbindService(serviceConnection)
                isServiceBound = false
            } else {
                Toast.makeText(this, "Service未绑定", Toast.LENGTH_SHORT).show()
            }
        }

        val btnSendToService: Button = findViewById(R.id.btnSendToService)
        btnSendToService.setOnClickListener {
            val message = editText.text.toString()
            if (isServiceBound && myService != null) {
                if (message.isNotEmpty()) {
                    myService?.sendMessageToService(message)
                    val response = myService?.getCurrentMessage()
                    textView.text = "Service当前消息: $response"
                } else {
                    Toast.makeText(this, "请输入消息", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "请先绑定Service", Toast.LENGTH_SHORT).show()
            }
        }

        val btnGetFromService: Button = findViewById(R.id.btnGetFromService)
        btnGetFromService.setOnClickListener {
            if (isServiceBound && myService != null) {
                val response = myService?.getCurrentMessage()
                textView.text = "从Service获取: $response"
            } else {
                Toast.makeText(this, "请先绑定Service", Toast.LENGTH_SHORT).show()
            }
        }

        Toast.makeText(this, "ActivityA创建", Toast.LENGTH_SHORT).show()
    }

    override fun onStart() {
        super.onStart()
        Toast.makeText(this, "ActivityA启动", Toast.LENGTH_SHORT).show()
    }

    override fun onResume() {
        super.onResume()
        Toast.makeText(this, "ActivityA恢复", Toast.LENGTH_SHORT).show()
    }

    override fun onPause() {
        super.onPause()
        Toast.makeText(this, "ActivityA暂停", Toast.LENGTH_SHORT).show()
    }

    override fun onStop() {
        super.onStop()
        Toast.makeText(this, "ActivityA停止", Toast.LENGTH_SHORT).show()
    }

    override fun onDestroy() {
        super.onDestroy()
        if (isServiceBound) {
            unbindService(serviceConnection)
            isServiceBound = false
        }
        Toast.makeText(this, "ActivityA销毁", Toast.LENGTH_SHORT).show()
    }
}