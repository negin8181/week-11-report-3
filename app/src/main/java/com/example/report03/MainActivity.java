
package com.example.report03;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TextView txtMessage;

    private final BroadcastReceiver receiver =
            new BroadcastReceiver() {

                @Override
                public void onReceive(Context context, Intent intent) {

                    String action = intent.getAction();
                    String message = "";

                    if (Intent.ACTION_POWER_CONNECTED.equals(action)) {

                        message = "전원 연결됨";

                    } else if (Intent.ACTION_POWER_DISCONNECTED.equals(action)) {

                        message = "전원 연결 끊어짐";

                    } else if (Intent.ACTION_HEADSET_PLUG.equals(action)) {

                        int state = intent.getIntExtra("state", -1);

                        if (state == 1) {
                            message = "Headset 연결 되었습니다.";
                        } else if (state == 0) {
                            message = "Headset 분리 되었습니다.";
                        }
                    }

                    if (!message.isEmpty()) {

                        txtMessage.setText(message);

                        Toast.makeText(
                                context,
                                message,
                                Toast.LENGTH_LONG
                        ).show();
                    }
                }
            };

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtMessage = findViewById(R.id.txtMessage);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    androidx.core.graphics.Insets bars =
                            insets.getInsets(
                                    WindowInsetsCompat.Type.systemBars());

                    v.setPadding(bars.left, bars.top,
                            bars.right, bars.bottom);

                    return insets;
                });
    }

    @Override
    protected void onResume() {

        super.onResume();

        IntentFilter filter = new IntentFilter();

        filter.addAction(Intent.ACTION_POWER_CONNECTED);
        filter.addAction(Intent.ACTION_POWER_DISCONNECTED);
        filter.addAction(Intent.ACTION_HEADSET_PLUG);

        registerReceiver(receiver, filter);
    }

    @Override
    protected void onPause() {

        unregisterReceiver(receiver);

        super.onPause();
    }
}
