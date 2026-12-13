package id.ahmadpaisal.billionare;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private SoundManager sound;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi Suara & Penyimpanan Skor
        sound = new SoundManager(this);
        prefs = getSharedPreferences("QuizPrefs", MODE_PRIVATE);

        Button btnStart = findViewById(R.id.btnStart);

        // Logika Tombol Mulai
        btnStart.setOnClickListener(v -> {
            sound.playClick(); // Suara klik
            startActivity(new Intent(MainActivity.this, QuizActivity.class));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        // Putar backsound saat halaman ini dibuka
        sound.startBg(this);

        // Tampilkan skor tertinggi terbaru
        TextView tvHighScore = findViewById(R.id.tvHighScore);
        int highScore = prefs.getInt("high_score", 0);

        // Format ke Rupiah (contoh: 50000 -> Rp 50.000)
        String formattedScore = "Rp " + String.format("%,d", highScore).replace(',', '.');
        tvHighScore.setText(formattedScore);
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Hentikan backsound saat aplikasi ditinggalkan (misal pindah ke layar kuis)
        sound.stopBg();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Hapus memori suara agar tidak bocor
        sound.release();
    }
}