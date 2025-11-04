package com.example.lab3

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.lab3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnMora.setOnClickListener { playGame() }
    }

    private fun playGame() = with(binding) {
        val playerName = edName.text.toString().trim()

        if (playerName.isEmpty()) {
            tvText.text = "請輸入玩家姓名"
            return@with
        }

        val myMora = when (radioGroup.checkedRadioButtonId) {
            R.id.btnScissor -> 0
            R.id.btnStone -> 1
            else -> 2
        }

        val targetMora = (0..2).random()

        tvName.text = "名字\n$playerName"
        tvMyMora.text = "我方出拳\n${moraName(myMora)}"
        tvTargetMora.text = "電腦出拳\n${moraName(targetMora)}"

        val (winner, message) = determineWinner(playerName, myMora, targetMora)
        tvWinner.text = "勝利者\n$winner"
        tvText.text = message
    }

    private fun moraName(mora: Int) = when (mora) {
        0 -> "剪刀"
        1 -> "石頭"
        else -> "布"
    }

    private fun determineWinner(name: String, player: Int, computer: Int): Pair<String, String> {
        return when {
            player == computer -> "平手" to "平局，請再試一次！"
            (player == 0 && computer == 2) ||
                    (player == 1 && computer == 0) ||
                    (player == 2 && computer == 1) ->
                name to "恭喜你獲勝了！！！"
            else -> "電腦" to "可惜，電腦獲勝了！"
        }
    }
}
