package com.example.hw1908;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {
    Button btnStart, btnStop;
    MediaPlayer mediaPlayer;
    MusicTask musicTask;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        btnStart = findViewById(R.id.btnStart);
        btnStop = findViewById(R.id.btnStop);

        btnStart.setOnClickListener(v -> {
            musicTask = new MusicTask();
            musicTask.execute();
        });

        btnStop.setOnClickListener(v -> showStopConfirmation());
    }

    private void showStopConfirmation() {
        new AlertDialog.Builder(this)
                .setTitle("עצור")
                .setMessage("האם אתה בטוח שברצונך לעצור את המוזיקה?")
                .setPositiveButton("כן", (dialog, which) -> {
                    if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                        mediaPlayer.stop();
                        mediaPlayer.release();
                        mediaPlayer = null;
                    }
                })
                .setNegativeButton("לא", null)
                .show();
    }

    private class MusicTask extends AsyncTask<Void, Void, Void> {
        @Override
        protected Void doInBackground(Void... voids) {
            mediaPlayer = MediaPlayer.create(MainActivity.this, R.raw.audio);
            mediaPlayer.start();
            return null;
        }
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.menu_to_second) {
            startActivity(new Intent(MainActivity.this, SecondActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
