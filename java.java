

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText edName;
    private TextView tvStatus, tvPlayerName, tvWinner, tvMyMove, tvComputerMove;
    private RadioButton btnScissor, btnStone, btnPaper;
    private Button btnPlay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        initViews();
        setupGameLogic();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    /** 初始化所有 View 元件 */
    private void initViews() {
        edName = findViewById(R.id.edit_name);
        tvStatus = findViewById(R.id.textView);
        tvPlayerName = findViewById(R.id.textView3);
        tvWinner = findViewById(R.id.textView4);
        tvMyMove = findViewById(R.id.textView5);
        tvComputerMove = findViewById(R.id.textView6);
        btnScissor = findViewById(R.id.btn_scissor);
        btnStone = findViewById(R.id.btn_stone);
        btnPaper = findViewById(R.id.btn_paper);
        btnPlay = findViewById(R.id.button);
    }

    /** 綁定按鈕事件與遊戲邏輯 */
    private void setupGameLogic() {
        btnPlay.setOnClickListener(view -> {
            String playerName = edName.getText().toString().trim();

            if (playerName.isEmpty()) {
                tvStatus.setText("請輸入玩家姓名");
                return;
            }

            // 玩家出拳
            int playerMove = getPlayerMove();
            tvPlayerName.setText(String.format("名字\n%s", playerName));
            tvMyMove.setText(String.format("我方出拳\n%s", getMoveName(playerMove)));

            // 電腦出拳
            int computerMove = (int) (Math.random() * 3);
            tvComputerMove.setText(String.format("電腦出拳\n%s", getMoveName(computerMove)));

            // 判斷勝負
            String[] result = determineWinner(playerName, playerMove, computerMove);
            tvWinner.setText("勝利者\n" + result[0]);
            tvStatus.setText(result[1]);
        });
    }

    /** 根據選取的 RadioButton 回傳玩家出拳（0=剪刀, 1=石頭, 2=布） */
    private int getPlayerMove() {
        if (btnScissor.isChecked()) return 0;
        if (btnStone.isChecked()) return 1;
        return 2; // 布
    }

    /** 回傳出拳名稱 */
    private String getMoveName(int move) {
        switch (move) {
            case 0:
                return "剪刀";
            case 1:
                return "石頭";
            default:
                return "布";
        }
    }

    /** 判斷勝負結果，回傳 [勝利者, 提示訊息] */
    private String[] determineWinner(String playerName, int playerMove, int computerMove) {
        if (playerMove == computerMove) {
            return new String[]{"平手", "平局，請再試一次！"};
        } else if ((playerMove == 0 && computerMove == 2) ||
                   (playerMove == 1 && computerMove == 0) ||
                   (playerMove == 2 && computerMove == 1)) {
            return new String[]{playerName, "恭喜您獲勝了!!!"};
        } else {
            return new String[]{"電腦", "可惜，電腦獲勝了！"};
        }
    }
}
