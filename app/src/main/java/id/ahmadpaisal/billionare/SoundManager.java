package id.ahmadpaisal.billionare;

import android.content.Context;
import android.media.MediaPlayer;
import android.media.SoundPool;

public class SoundManager {
    private SoundPool soundPool;
    private MediaPlayer bgMusic;
    private int click, correct, wrong, gameover, dramatic;

    public SoundManager(Context context) {
        soundPool = new SoundPool.Builder().setMaxStreams(5).build();
        click = soundPool.load(context, R.raw.click, 1);
        correct = soundPool.load(context, R.raw.correct, 1);
        wrong = soundPool.load(context, R.raw.wrong, 1);
        gameover = soundPool.load(context, R.raw.gameover, 1);
        dramatic = soundPool.load(context, R.raw.dramatic, 1); // Pastikan file dramatic.mp3 ada
    }

    public void playClick() { soundPool.play(click, 1, 1, 0, 0, 1); }
    public void playCorrect() { soundPool.play(correct, 1, 1, 0, 0, 1); }
    public void playWrong() { soundPool.play(wrong, 1, 1, 0, 0, 1); }
    public void playGameOver() { soundPool.play(gameover, 1, 1, 0, 0, 1); }
    public void playDramatic() { soundPool.play(dramatic, 1, 1, 0, 0, 1); }

    public void startBg(Context context) {
        if (bgMusic != null) return;
        bgMusic = MediaPlayer.create(context, R.raw.backsound);
        bgMusic.setLooping(true);
        bgMusic.setVolume(0.4f, 0.4f);
        bgMusic.start();
    }

    public void stopBg() {
        if (bgMusic != null) {
            bgMusic.stop();
            bgMusic.release();
            bgMusic = null;
        }
    }

    public void release() {
        soundPool.release();
        stopBg();
    }
}