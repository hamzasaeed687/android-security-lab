package com.arcanum.androidsecuritylab;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Typeface;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends Activity {

    private EditText serverAddress;
    private TextView statusText;
    private Button testButton;

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(32, 48, 32, 32);

        TextView title = new TextView(this);
        title.setText("Android Security Lab");
        title.setTextSize(25);
        title.setTypeface(null, Typeface.BOLD);

        TextView description = new TextView(this);
        description.setText(
                "Kali controller connectivity test\n\n" +
                "Enter your controller address:"
        );
        description.setTextSize(16);

        serverAddress = new EditText(this);
        serverAddress.setSingleLine(true);
        serverAddress.setText("http://192.168.100.101:8000");

        testButton = new Button(this);
        testButton.setText("Test Connection");

        statusText = new TextView(this);
        statusText.setText("Status: Not tested");
        statusText.setTextSize(16);

        layout.addView(title);
        layout.addView(description);
        layout.addView(serverAddress);
        layout.addView(testButton);
        layout.addView(statusText);

        setContentView(layout);

        testButton.setOnClickListener(v -> testConnection());
    }

    private void testConnection() {

        String address = serverAddress.getText().toString().trim();

        if (address.isEmpty()) {
            statusText.setText("Please enter a server address.");
            return;
        }

        if (!address.startsWith("http://") &&
                !address.startsWith("https://")) {
            statusText.setText("Address must start with http:// or https://");
            return;
        }

        testButton.setEnabled(false);
        statusText.setText("Status: Connecting...");

        executor.execute(() -> {

            HttpURLConnection connection = null;

            try {
                URL url = new URL(address + "/health");

                connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");
                connection.setConnectTimeout(5000);
                connection.setReadTimeout(5000);

                int responseCode = connection.getResponseCode();

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(
                                responseCode >= 200 && responseCode < 400
                                        ? connection.getInputStream()
                                        : connection.getErrorStream()
                        )
                );

                StringBuilder response = new StringBuilder();
                String line;

                while ((line = reader.readLine()) != null) {
                    response.append(line).append("\n");
                }

                reader.close();

                String result = "HTTP " + responseCode + "\n" +
                        response.toString();

                runOnUiThread(() -> {
                    statusText.setText("Status: Response received\n" + result);
                    testButton.setEnabled(true);
                });

            } catch (Exception e) {

                String error = e.getClass().getSimpleName()
                        + ": " + e.getMessage();

                runOnUiThread(() -> {
                    statusText.setText("Connection failed:\n" + error);
                    testButton.setEnabled(true);
                });

            } finally {
                if (connection != null) {
                    connection.disconnect();
                }
            }
        });
    }

    @Override
    protected void onDestroy() {
        executor.shutdownNow();
        super.onDestroy();
    }
}
