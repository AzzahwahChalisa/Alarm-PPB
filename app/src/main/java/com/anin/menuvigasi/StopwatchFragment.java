package com.anin.menuvigasi;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import java.util.Locale;

public class StopwatchFragment extends Fragment {

    private TextView tvTimer;
    private final Handler handler = new Handler();

    private int seconds = 0;
    private boolean running = false;

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_stopwatch,
                container,
                false
        );

        tvTimer = view.findViewById(R.id.tvTimer);

        Button btnStart = view.findViewById(R.id.btnStart);
        Button btnStop = view.findViewById(R.id.btnStop);
        Button btnReset = view.findViewById(R.id.btnReset);
        Button btnBack = view.findViewById(R.id.btnBack);

        btnStart.setOnClickListener(v -> running = true);

        btnStop.setOnClickListener(v -> running = false);

        btnReset.setOnClickListener(v -> {
            running = false;
            seconds = 0;
            tvTimer.setText("00:00:00");
        });

        btnBack.setOnClickListener(v ->
                requireActivity()
                        .getSupportFragmentManager()
                        .popBackStack()
        );

        startTimer();

        return view;
    }

    private void startTimer() {
        handler.post(new Runnable() {
            @Override
            public void run() {

                int h = seconds / 3600;
                int m = (seconds % 3600) / 60;
                int s = seconds % 60;

                tvTimer.setText(
                        String.format(Locale.getDefault(),
                                "%02d:%02d:%02d",
                                h, m, s)
                );

                if (running) {
                    seconds++;
                }

                handler.postDelayed(this, 1000);
            }
        });
    }
}