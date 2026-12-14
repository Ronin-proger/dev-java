package com.example.musicplayer;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageButton;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String KEY_INDEX = "index";
    private static final String KEY_POS = "pos";
    private static final String KEY_PLAYING = "playing";

    private static final int TICK_MS = 1000;

    private final String[] titles = {
            "Title",
            "Title",
            "Title"
    };
    private final String[] artists = {
            "Artist",
            "Artist",
            "Artist"
    };
    private final int[] durations = {
            190,
            145,
            210
    };

    private TextView tvTitle;
    private TextView tvArtist;
    private TextView tvTimeStart;
    private TextView tvTimeEnd;
    private SeekBar seekBar;
    // private Button btnPlay;
    private ImageButton btnPlay;
    private ImageButton btnFavorite;
    private ImageButton btnRepeat;

    private Handler handler;
    private int trackIndex;
    private int position;
    private boolean playing;
    private boolean userSeeking;
    private boolean favorite;
    private boolean repeat;

    private final Runnable tick = new Runnable() {
        @Override
        public void run() {
            if (!playing) {
                return;
            }
            if (position >= durations[trackIndex]) {
                stopPlayback();
                return;
            }
            position++;
            updateProgress();
            handler.postDelayed(this, TICK_MS);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvTitle = findViewById(R.id.tvTitle);
        tvArtist = findViewById(R.id.tvArtist);
        tvTimeStart = findViewById(R.id.tvTimeStart);
        tvTimeEnd = findViewById(R.id.tvTimeEnd);
        seekBar = findViewById(R.id.seekBar);
        btnPlay = findViewById(R.id.btnPlay);
        btnFavorite = findViewById(R.id.btnFavorite);
        btnRepeat = findViewById(R.id.btnRepeat);
        // Button btnPrev = findViewById(R.id.btnPrev);
        // Button btnNext = findViewById(R.id.btnNext);
        ImageButton btnPrev = findViewById(R.id.btnPrev);
        ImageButton btnNext = findViewById(R.id.btnNext);
        ImageButton btnMenu = findViewById(R.id.btnMenu);

        handler = new Handler(Looper.getMainLooper());
        trackIndex = 0;
        position = 0;
        playing = false;
        userSeeking = false;
        favorite = false;
        repeat = false;

        if (savedInstanceState != null) {
            trackIndex = savedInstanceState.getInt(KEY_INDEX, 0);
            position = savedInstanceState.getInt(KEY_POS, 0);
            playing = savedInstanceState.getBoolean(KEY_PLAYING, false);
        }

        showTrack();
        updateProgress();
        updatePlayButton();

        btnPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (playing) {
                    pausePlayback();
                } else {
                    startPlayback();
                }
            }
        });

        btnPrev.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                changeTrack(-1);
            }
        });

        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                changeTrack(1);
            }
        });

        btnFavorite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                favorite = !favorite;
                if (favorite) {
                    btnFavorite.setImageResource(R.drawable.ic_favorite_on);
                } else {
                    btnFavorite.setImageResource(R.drawable.ic_favorite);
                }
            }
        });

        btnRepeat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                repeat = !repeat;
                if (repeat) {
                    btnRepeat.setColorFilter(0xFF4F8FC9);
                } else {
                    btnRepeat.clearColorFilter();
                }
            }
        });

        btnMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            }
        });

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    position = progress;
                    tvTimeStart.setText(formatTime(position));
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                userSeeking = true;
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                userSeeking = false;
                position = seekBar.getProgress();
                updateProgress();
            }
        });

        if (playing) {
            handler.postDelayed(tick, TICK_MS);
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_INDEX, trackIndex);
        outState.putInt(KEY_POS, position);
        outState.putBoolean(KEY_PLAYING, playing);
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacks(tick);
        super.onDestroy();
    }

    private void startPlayback() {
        if (position >= durations[trackIndex]) {
            position = 0;
        }
        playing = true;
        updatePlayButton();
        handler.removeCallbacks(tick);
        handler.postDelayed(tick, TICK_MS);
    }

    private void pausePlayback() {
        playing = false;
        handler.removeCallbacks(tick);
        updatePlayButton();
    }

    private void stopPlayback() {
        playing = false;
        position = durations[trackIndex];
        handler.removeCallbacks(tick);
        updatePlayButton();
        updateProgress();
    }

    private void changeTrack(int step) {
        boolean wasPlaying = playing;
        pausePlayback();
        trackIndex = trackIndex + step;
        if (trackIndex < 0) {
            trackIndex = titles.length - 1;
        }
        if (trackIndex >= titles.length) {
            trackIndex = 0;
        }
        position = 0;
        showTrack();
        updateProgress();
        if (wasPlaying) {
            startPlayback();
        }
    }

    private void showTrack() {
        tvTitle.setText(titles[trackIndex]);
        tvArtist.setText(artists[trackIndex]);
        seekBar.setMax(durations[trackIndex]);
        tvTimeEnd.setText(formatTime(durations[trackIndex]));
    }

    private void updateProgress() {
        if (!userSeeking) {
            seekBar.setProgress(position);
        }
        tvTimeStart.setText(formatTime(position));
    }

    private void updatePlayButton() {
        // if (playing) {
        //     btnPlay.setText(R.string.btn_pause);
        // } else {
        //     btnPlay.setText(R.string.btn_play);
        // }
        if (playing) {
            btnPlay.setImageResource(R.drawable.ic_pause);
        } else {
            btnPlay.setImageResource(R.drawable.ic_play);
        }
    }

    private String formatTime(int seconds) {
        int min = seconds / 60;
        int sec = seconds % 60;
        if (sec < 10) {
            return min + ":0" + sec;
        }
        return min + ":" + sec;
    }
}
