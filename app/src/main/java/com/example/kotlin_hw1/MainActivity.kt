package com.example.kotlin_hw1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // 使用 lateinit 關鍵字延遲初始化非空屬性，避免在 onCreate 之前初始化
    private lateinit var edName: EditText
    private lateinit var tvText: TextView
    private lateinit var tvName: TextView
    private lateinit var tvWinner: TextView
    private lateinit var tvMmora: TextView
    private lateinit var tvCmora: TextView
    private lateinit var btnScissor: RadioButton
    private lateinit var btnStone: RadioButton
    private lateinit var btnPaper: RadioButton
    private lateinit var radioGroup: RadioGroup
    private lateinit var btnMora: Button

    // 遊戲邏輯常數
    private val SCISSOR = 0
    private val STONE = 1
    private val PAPER = 2

    // 將字串定義為常數，以避免硬編碼和重複
    private val OPTION_SCISSOR = "剪刀"
    private val OPTION_STONE = "石頭"
    private val OPTION_PAPER = "布"
    private val EMPTY_NAME_PROMPT = "請輸入玩家姓名"
    private val LABEL_NAME = "名字"
    private val LABEL_MY_MORA = "我方出拳"
    private val LABEL_COMPUTER_MORA = "電腦出拳"
    private val LABEL_WINNER = "勝利者"
    private val WIN_PLAYER_MSG = "恭喜您獲勝了！！！"
    private val WIN_COMPUTER_MSG = "可惜，電腦獲勝了！"
    private val DRAW_MSG = "平局，請再試一次！"
    private val WINNER_TIE = "平手"
    private val WINNER_COMPUTER_NAME = "電腦"

    // 用於儲存玩家當前選擇的出拳
    private var playerChoice: Int = SCISSOR // 預設為剪刀

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. 初始化所有 UI 元件 (使用 findViewById)
        // Kotlin 中可以直接訪問 ID，無需像 Java 那樣完整的 R.id.xxx
        edName = findViewById(R.id.ed_name)
        tvText = findViewById(R.id.tv_text)
        tvName = findViewById(R.id.tv_name)
        tvWinner = findViewById(R.id.tv_winner)
        tvMmora = findViewById(R.id.tv_mmora)
        tvCmora = findViewById(R.id.tv_cmora)
        btnScissor = findViewById(R.id.btn_scissor)
        btnStone = findViewById(R.id.btn_stone)
        btnPaper = findViewById(R.id.btn_paper)
        radioGroup = findViewById(R.id.radioGroup)
        btnMora = findViewById(R.id.btn_mora)

        // 2. 設定 RadioGroup 的監聽器，即時更新玩家選擇
        radioGroup.setOnCheckedChangeListener { group, checkedId ->
            playerChoice = when (checkedId) {
                R.id.btn_scissor -> SCISSOR
                R.id.btn_stone -> STONE
                R.id.btn_paper -> PAPER
                else -> SCISSOR // 預設情況，理論上不應發生
            }
        }

        // 3. 設定猜拳按鈕的點擊事件
        btnMora.setOnClickListener {
            val playerName = edName.text.toString().trim() // 使用 val 宣告不可變變數

            if (playerName.isEmpty()) {
                Toast.makeText(this, EMPTY_NAME_PROMPT, Toast.LENGTH_SHORT).show()
                return@setOnClickListener // 在 Lambda 中使用 return@label 返回
            }

            // 更新玩家名字顯示
            tvName.text = String.format("%s\n%s", LABEL_NAME, playerName)

            // 電腦隨機出拳 (0:剪刀, 1:石頭, 2:布)
            val computerChoice = (0..2).random() // Kotlin 的範圍函數更簡潔

            // 獲取玩家出拳的字串表示
            val playerMoraText = getMoraOptionText(playerChoice)
            // 獲取電腦出拳的字串表示
            val computerMoraText = getMoraOptionText(computerChoice)

            // 更新我方和電腦出拳的顯示
            tvMmora.text = String.format("%s\n%s", LABEL_MY_MORA, playerMoraText)
            tvCmora.text = String.format("%s\n%s", LABEL_COMPUTER_MORA, computerMoraText)

            // 判斷勝負
            when {
                playerChoice == computerChoice -> {
                    // 平手
                    tvWinner.text = String.format("%s\n%s", LABEL_WINNER, WINNER_TIE)
                    tvText.text = DRAW_MSG
                }
                (playerChoice == SCISSOR && computerChoice == PAPER) ||
                        (playerChoice == STONE && computerChoice == SCISSOR) ||
                        (playerChoice == PAPER && computerChoice == STONE) -> {
                    // 玩家獲勝
                    tvWinner.text = String.format("%s\n%s", LABEL_WINNER, playerName)
                    tvText.text = WIN_PLAYER_MSG
                }
                else -> {
                    // 電腦獲勝
                    tvWinner.text = String.format("%s\n%s", LABEL_WINNER, WINNER_COMPUTER_NAME)
                    tvText.text = WIN_COMPUTER_MSG
                }
            }
        }
    }

    // 輔助方法：根據出拳代碼獲取對應的字串
    private fun getMoraOptionText(choice: Int): String {
        return when (choice) {
            SCISSOR -> OPTION_SCISSOR
            STONE -> OPTION_STONE
            PAPER -> OPTION_PAPER
            else -> "" // 預設值，理論上不應該到達
        }
    }
}