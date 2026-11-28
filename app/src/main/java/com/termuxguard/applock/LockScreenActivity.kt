package com.termuxguard.applock

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class LockScreenActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lock_screen)

        val tvOutput = findViewById<TextView>(R.id.tv_output)
        val etCmd = findViewById<EditText>(R.id.et_cmd)
        val btnRun = findViewById<Button>(R.id.btn_run)

        btnRun.setOnClickListener {
            val cmd = etCmd.text.toString().trim()
            etCmd.text.clear()

            when (cmd) {
                "unlock -p root123" -> {
                    tvOutput.append("\n$ $cmd\n[ACCESS GRANTED] Unlocking...\n")
                    finish()
                }
                "help" -> {
                    tvOutput.append("\n$ $cmd\nCommands: unlock -p <pass>, clear\n")
                }
                "clear" -> {
                    tvOutput.text = ""
                }
                else -> {
                    tvOutput.append("\n$ $cmd\nbash: command not found / Access Denied\n")
                }
            }
        }
    }
}
