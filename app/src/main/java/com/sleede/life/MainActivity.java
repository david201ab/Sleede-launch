package com.sleede.life;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    // Пакет установленной игры (клиента 16.116) - его НЕ меняем
    private static final String GAME_PACKAGE = "com.akula.cbt2";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Экран лаунчера: тёмный фон, название проекта и кнопка ИГРАТЬ
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(android.view.Gravity.CENTER);
        layout.setBackgroundColor(0xFF1B1B2F);
        layout.setPadding(40, 40, 40, 40);

        TextView title = new TextView(this);
        title.setText("Sleede Life");
        title.setTextSize(30);
        title.setTextColor(0xFFFFFFFF);
        layout.addView(title);

        TextView info = new TextView(this);
        info.setText("Подключение к серверу Fleen Host");
        info.setTextSize(14);
        info.setTextColor(0xFFAAAAAA);
        layout.addView(info);

        Button play = new Button(this);
        play.setText("ИГРАТЬ");
        play.setOnClickListener(v -> {
            Intent intent = getPackageManager().getLaunchIntentForPackage(GAME_PACKAGE);
            if (intent != null) {
                // Игра установлена - запускаем её
                startActivity(intent);
            } else {
                Toast.makeText(this, "Игра не установлена!", Toast.LENGTH_LONG).show();
            }
        });
        layout.addView(play);

        setContentView(layout);
    }
}
