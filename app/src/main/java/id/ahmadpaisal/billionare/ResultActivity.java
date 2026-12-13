package id.ahmadpaisal.billionare;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        TextView tvFinalScore = findViewById(R.id.tvFinalScore);
        TextView tvHighScoreResult = findViewById(R.id.tvHighScoreResult);
        TextView tvEmoji = findViewById(R.id.tvEmoji);
        TextView tvTitleResult = findViewById(R.id.tvTitleResult);
        Button btnRestart = findViewById(R.id.btnRestart);
        Button btnHome = findViewById(R.id.btnHome);

        int score = getIntent().getIntExtra("SCORE", 0);
        int highScore = getIntent().getIntExtra("HIGH_SCORE", 0);
        boolean isWin = getIntent().getBooleanExtra("IS_WIN", false);

        tvFinalScore.setText("Rp " + String.format("%,d", score).replace(',', '.'));
        tvHighScoreResult.setText("👑 Rekor Tertinggi: Rp " + String.format("%,d", highScore).replace(',', '.'));

        if (isWin) {
            tvEmoji.setText("🏆");
            tvTitleResult.setText("KUIS SELESAI");
            tvTitleResult.setTextColor(getResources().getColor(R.color.gold));
        } else {
            tvEmoji.setText("💀");
            tvTitleResult.setText("GAME OVER");
            tvTitleResult.setTextColor(getResources().getColor(R.color.wrong_red));
        }

        SoundManager sound = new SoundManager(this);

        btnRestart.setOnClickListener(v -> {
            sound.playClick();
            startActivity(new Intent(ResultActivity.this, QuizActivity.class));
            finish();
        });

        btnHome.setOnClickListener(v -> {
            sound.playClick();
            startActivity(new Intent(ResultActivity.this, MainActivity.class));
            finish();
        });
    }
}