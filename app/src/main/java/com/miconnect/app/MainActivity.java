package com.miconnect.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String ACTION_GB_CONNECT = "nodomain.freeyourgadget.gadgetbridge.command.ACTION_CONNECT";
    private static final String ACTION_GB_DISCONNECT = "nodomain.freeyourgadget.gadgetbridge.command.ACTION_DISCONNECT";
    private static final String ACTION_GB_REFRESH = "nodomain.freeyourgadget.gadgetbridge.command.ACTION_REFRESH";

    private TextView statusText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        statusText = findViewById(R.id.statusText);
        Button btnConnect = findViewById(R.id.btnConnect);
        Button btnDisconnect = findViewById(R.id.btnDisconnect);
        Button btnRefresh = findViewById(R.id.btnRefresh);

        btnConnect.setOnClickListener(v -> sendGadgetbridgeAction(ACTION_GB_CONNECT, "Verbindungsanfrage gesendet"));
        btnDisconnect.setOnClickListener(v -> sendGadgetbridgeAction(ACTION_GB_DISCONNECT, "Trennungsanfrage gesendet"));
        btnRefresh.setOnClickListener(v -> sendGadgetbridgeAction(ACTION_GB_REFRESH, "Synchronisierung gestartet"));
    }

    private void sendGadgetbridgeAction(String action, String message) {
        Intent intent = new Intent(action);
        intent.setPackage("nodomain.freeyourgadget.gadgetbridge");
        sendBroadcast(intent);
        statusText.setText("Status: " + message);
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
