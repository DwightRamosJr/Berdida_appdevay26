package com.example.labact1;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "LabCheckLifecycle";
    private static final String KEY_LOG = "key_lifecycle_log";

    private TextView tvLifecycleLog;
    private final StringBuilder traceBuilder = new StringBuilder();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tvAppTitle = findViewById(R.id.tvAppTitle);
        TextView tvAppInfo = findViewById(R.id.tvAppInfo);
        tvLifecycleLog = findViewById(R.id.tvLifecycleLog);

        Button btnSimulateTick = findViewById(R.id.btnSimulateTick);
        Button btnClearLog = findViewById(R.id.btnClearLog);

        tvAppTitle.setText("LabCheck — CCIT Lab Readiness");

        tvAppInfo.setText(
                "Application ID: " + getPackageName()
                        + "\nActive Lab Room: CompLab 1"
        );

        if (savedInstanceState != null) {
            String savedLog = savedInstanceState.getString(KEY_LOG, "");
            traceBuilder.append(savedLog);
            updateLogView();
        }

        recordEvent("onCreate");

        btnSimulateTick.setOnClickListener(v ->
                recordEvent("Manual check-in probe (pkg="
                        + getPackageName() + ")")
        );

        btnClearLog.setOnClickListener(v -> {
            traceBuilder.setLength(0);
            tvLifecycleLog.setText("Berdida Clear");
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        recordEvent("onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        recordEvent("onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        recordEvent("onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        recordEvent("onStop");
    }

    @Override
    protected void onDestroy() {
        recordEvent("onDestroy");
        super.onDestroy();
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        outState.putString(KEY_LOG, traceBuilder.toString());
        super.onSaveInstanceState(outState);
    }

    private void recordEvent(String eventName) {

        String timestamp = new SimpleDateFormat(
                "HH:mm:ss",
                Locale.getDefault()
        ).format(new Date());

        String line = "[" + timestamp + "] "
                + eventName + "\n";

        traceBuilder.append(line);

        Log.d(TAG, line.trim());

        updateLogView();
    }

    private void updateLogView() {
        if (tvLifecycleLog != null) {
            tvLifecycleLog.setText(traceBuilder.toString());
        }
    }
}
