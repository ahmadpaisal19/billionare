package id.ahmadpaisal.billionare;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;
import java.util.Random;

public class QuizActivity extends AppCompatActivity {

    private List<QuizData.Question> questions;
    private int currentIndex = 0;
    private boolean isAnswered = false;
    private boolean isFiftyFiftyUsed = false;
    private SoundManager sound;
    private SharedPreferences prefs;

    private Handler timerHandler = new Handler(Looper.getMainLooper());
    private Runnable timerRunnable;
    private int timeLeft = 20;

    private TextView tvScore, tvQuestion, tvExplanation, tvTimer;
    private Button btnOption1, btnOption2, btnOption3, btnOption4, btnNext, btnFiftyFifty;
    private LinearLayout layoutMoneyTree;
    private ScrollView scrollView;

    private final String[] PRIZES = {
            "Rp 50.000", "Rp 125.000", "Rp 250.000", "Rp 500.000", "Rp 1.000.000",
            "Rp 2.000.000", "Rp 4.000.000", "Rp 8.000.000", "Rp 16.000.000", "Rp 32.000.000",
            "Rp 64.000.000", "Rp 125.000.000", "Rp 250.000.000", "Rp 500.000.000", "Rp 1.000.000.000"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        sound = new SoundManager(this);
        prefs = getSharedPreferences("QuizPrefs", MODE_PRIVATE);

        tvScore = findViewById(R.id.tvScore);
        tvQuestion = findViewById(R.id.tvQuestion);
        tvExplanation = findViewById(R.id.tvExplanation);
        tvTimer = findViewById(R.id.tvTimer);
        btnOption1 = findViewById(R.id.btnOption1);
        btnOption2 = findViewById(R.id.btnOption2);
        btnOption3 = findViewById(R.id.btnOption3);
        btnOption4 = findViewById(R.id.btnOption4);
        btnNext = findViewById(R.id.btnNext);
        btnFiftyFifty = findViewById(R.id.btnFiftyFifty);
        layoutMoneyTree = findViewById(R.id.layoutMoneyTree);
        scrollView = findViewById(R.id.scrollView);

        questions = QuizData.getQuestions();

        btnOption1.setOnClickListener(v -> answer(0));
        btnOption2.setOnClickListener(v -> answer(1));
        btnOption3.setOnClickListener(v -> answer(2));
        btnOption4.setOnClickListener(v -> answer(3));

        btnNext.setOnClickListener(v -> {
            sound.playClick();
            nextQuestion();
        });

        btnFiftyFifty.setOnClickListener(v -> {
            if (isFiftyFiftyUsed || isAnswered) return;
            sound.playClick();
            isFiftyFiftyUsed = true;
            btnFiftyFifty.setEnabled(false);
            btnFiftyFifty.setAlpha(0.5f);

            QuizData.Question q = questions.get(currentIndex);
            Button[] buttons = {btnOption1, btnOption2, btnOption3, btnOption4};
            int hiddenCount = 0;
            Random rand = new Random();

            while (hiddenCount < 2) {
                int randIndex = rand.nextInt(4);
                if (randIndex != q.correctIndex && buttons[randIndex].getVisibility() == View.VISIBLE) {
                    buttons[randIndex].setVisibility(View.INVISIBLE);
                    hiddenCount++;
                }
            }
        });

        loadQuestion();
    }

    private void buildMoneyTree() {
        layoutMoneyTree.removeAllViews();
        for (int i = PRIZES.length - 1; i >= 0; i--) {
            TextView row = new TextView(this);
            row.setText((i + 1) + ".  " + PRIZES[i]);
            row.setTextSize(14f);
            row.setPadding(16, 8, 16, 8);
            row.setGravity(Gravity.CENTER);

            if (i == currentIndex) {
                row.setBackgroundColor(Color.parseColor("#FF9800"));
                row.setTextColor(Color.BLACK);
                row.setTypeface(null, Typeface.BOLD);
            } else {
                row.setTextColor(Color.WHITE);
            }
            layoutMoneyTree.addView(row);
        }

        final int scrollToIndex = (PRIZES.length - 1) - currentIndex;
        scrollView.post(() -> {
            View view = layoutMoneyTree.getChildAt(scrollToIndex);
            if (view != null) {
                scrollView.smoothScrollTo(0, view.getTop() - 100);
            }
        });
    }

    private void loadQuestion() {
        if (currentIndex >= questions.size()) {
            finishQuiz(true);
            return;
        }

        isAnswered = false;
        timeLeft = 20;
        tvTimer.setText("⏱ " + timeLeft);
        tvTimer.setTextColor(getResources().getColor(R.color.gold));

        QuizData.Question q = questions.get(currentIndex);
        String currentPrize = (currentIndex == 0) ? "Rp 0" : PRIZES[currentIndex - 1];
        tvScore.setText("💰 UANG ANDA:\n" + currentPrize);
        tvQuestion.setText(q.question);

        btnOption1.setText("A. " + q.options.get(0));
        btnOption2.setText("B. " + q.options.get(1));
        btnOption3.setText("C. " + q.options.get(2));
        btnOption4.setText("D. " + q.options.get(3));

        if (!isFiftyFiftyUsed) {
            btnFiftyFifty.setEnabled(true);
            btnFiftyFifty.setAlpha(1f);
        }

        resetButtonColors();
        btnNext.setVisibility(View.GONE);
        tvExplanation.setVisibility(View.GONE);

        buildMoneyTree();
        startTimer();
    }

    private void startTimer() {
        timerHandler.removeCallbacks(timerRunnable);
        timerRunnable = new Runnable() {
            @Override
            public void run() {
                timeLeft--;
                tvTimer.setText("⏱ " + timeLeft);

                if (timeLeft <= 5 && timeLeft > 0) {
                    tvTimer.setTextColor(Color.RED);
                    sound.playClick();
                } else {
                    tvTimer.setTextColor(getResources().getColor(R.color.gold));
                }

                if (timeLeft <= 0) {
                    answer(-1);
                } else {
                    timerHandler.postDelayed(this, 1000);
                }
            }
        };
        timerHandler.postDelayed(timerRunnable, 1000);
    }

    private void answer(int selectedIndex) {
        if (isAnswered) return;
        isAnswered = true;
        timerHandler.removeCallbacks(timerRunnable);

        QuizData.Question q = questions.get(currentIndex);
        Button[] buttons = {btnOption1, btnOption2, btnOption3, btnOption4};

        for (Button b : buttons) { b.setVisibility(View.VISIBLE); }

        sound.playDramatic();

        if (selectedIndex != -1) {
            buttons[selectedIndex].setBackgroundColor(Color.parseColor("#FFD700"));
        }

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            boolean isCorrect = (selectedIndex == q.correctIndex);

            if (isCorrect) {
                buttons[selectedIndex].setBackgroundColor(Color.parseColor("#2E7D32"));
                sound.playCorrect();

                btnNext.setVisibility(View.VISIBLE);
                tvExplanation.setText(q.explanation);
                tvExplanation.setVisibility(View.VISIBLE);

                if (currentIndex == questions.size() - 1) {
                    btnNext.setText("LIHAT HASIL →");
                }
            } else {
                if (selectedIndex != -1) {
                    buttons[selectedIndex].setBackgroundColor(Color.parseColor("#C62828"));
                }
                buttons[q.correctIndex].setBackgroundColor(Color.parseColor("#2E7D32"));

                sound.playWrong();
                sound.playGameOver();

                if (selectedIndex == -1) {
                    tvExplanation.setText("⏱ WAKTU HABIS!\n" + q.explanation);
                } else {
                    tvExplanation.setText("❌ JAWABAN SALAH!\n" + q.explanation);
                }
                tvExplanation.setVisibility(View.VISIBLE);
                btnNext.setVisibility(View.GONE);

                new Handler(Looper.getMainLooper()).postDelayed(() -> {
                    finishQuiz(false);
                }, 3000);
            }
        }, 1500);
    }

    private void nextQuestion() {
        currentIndex++;
        loadQuestion();
    }

    private void finishQuiz(boolean isWin) {
        timerHandler.removeCallbacks(timerRunnable);

        int finalPrizeIndex = isWin ? currentIndex - 1 : currentIndex - 1;
        String prizeString = (finalPrizeIndex >= 0) ? PRIZES[finalPrizeIndex] : "Rp 0";
        int finalMoney = Integer.parseInt(prizeString.replaceAll("[^0-9]", ""));

        int highScore = prefs.getInt("high_score", 0);
        if (finalMoney > highScore) {
            prefs.edit().putInt("high_score", finalMoney).apply();
        }

        Intent intent = new Intent(QuizActivity.this, ResultActivity.class);
        intent.putExtra("SCORE", finalMoney);
        intent.putExtra("HIGH_SCORE", Math.max(finalMoney, highScore));
        intent.putExtra("IS_WIN", isWin);
        startActivity(intent);
        finish();
    }

    private void resetButtonColors() {
        btnOption1.setBackgroundResource(R.drawable.hexagon_btn);
        btnOption2.setBackgroundResource(R.drawable.hexagon_btn);
        btnOption3.setBackgroundResource(R.drawable.hexagon_btn);
        btnOption4.setBackgroundResource(R.drawable.hexagon_btn);

        btnOption1.setTextColor(Color.WHITE);
        btnOption2.setTextColor(Color.WHITE);
        btnOption3.setTextColor(Color.WHITE);
        btnOption4.setTextColor(Color.WHITE);

        btnOption1.setVisibility(View.VISIBLE);
        btnOption2.setVisibility(View.VISIBLE);
        btnOption3.setVisibility(View.VISIBLE);
        btnOption4.setVisibility(View.VISIBLE);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        timerHandler.removeCallbacks(timerRunnable);
        sound.release();
    }
}