package com.example.application_workout_8;

import android.os.Bundle;

import android.content.Intent;
import android.net.Uri;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.application_workout_8.databinding.ActivityMainBinding;

import java.io.OutputStream;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private String currentCategory = "Грудь";

    private final ActivityResultLauncher<String> exportLauncher =
            registerForActivityResult(new ActivityResultContracts.CreateDocument("text/plain"),
                    uri -> {
                        if (uri != null) {
                            writeWorkoutToFile(uri);
                        }
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Переключение вкладок: Грудь / Спина / Ноги
        binding.tabChest.setOnClickListener(v -> {
            currentCategory = getString(R.string.cat_chest);
            binding.ex1.setText(R.string.ex_1);
            binding.details1.setText(R.string.details_1);
            binding.ex2.setText(R.string.ex_2);
            binding.details2.setText(R.string.details_2);
            binding.ex3.setText(R.string.ex_3);
            binding.details3.setText(R.string.details_3);
        });

        binding.tabBack.setOnClickListener(v -> {
            currentCategory = getString(R.string.cat_back);
            binding.ex1.setText(R.string.ex_back_1);
            binding.details1.setText(R.string.details_back_1);
            binding.ex2.setText(R.string.ex_back_2);
            binding.details2.setText(R.string.details_back_2);
            binding.ex3.setText(R.string.ex_back_3);
            binding.details3.setText(R.string.details_back_3);
        });

        binding.tabLegs.setOnClickListener(v -> {
            currentCategory = getString(R.string.cat_legs);
            binding.ex1.setText(R.string.ex_legs_1);
            binding.details1.setText(R.string.details_legs_1);
            binding.ex2.setText(R.string.ex_legs_2);
            binding.details2.setText(R.string.details_legs_2);
            binding.ex3.setText(R.string.ex_legs_3);
            binding.details3.setText(R.string.details_legs_3);
        });

        // Кнопка "Поделиться"
        binding.btnShare.setOnClickListener(v -> {
            String summary = binding.tvWorkoutDate.getText() + " (" + currentCategory + ")\n"
                    + binding.ex1.getText() + " (" + binding.details1.getText() + ")";
            String text = "Дневник тренировок:\n" + summary;

            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_TEXT, text);
            startActivity(Intent.createChooser(intent, getString(R.string.btn_share)));
        });

        // Кнопка "Экспорт"
        binding.btnExport.setOnClickListener(v ->
                new AlertDialog.Builder(this)
                        .setTitle(R.string.dialog_export_title)
                        .setMessage(R.string.dialog_export_message)
                        .setNegativeButton(android.R.string.cancel, null)
                        .setPositiveButton(android.R.string.ok, (dialog, which) ->
                                exportLauncher.launch("workout_diary.txt"))
                        .show()
        );

        // Кнопка "О программе"
        binding.btnAbout.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AboutActivity.class);
            startActivity(intent);
        });
    }

    private void writeWorkoutToFile(Uri uri) {
        boolean isDark = (getResources().getConfiguration().uiMode
                & Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES;
        String themeName = isDark ? "Dark" : "Theme.WorkoutDiary";

        StringBuilder sb = new StringBuilder();
        sb.append("Тема: ").append(themeName).append("\n");
        sb.append(binding.tvWorkoutDate.getText()).append("\n");
        sb.append("Группа мышц: ").append(currentCategory).append("\n\n");

        sb.append(binding.ex1.getText()).append(" — ").append(binding.details1.getText()).append("\n");
        sb.append(binding.ex2.getText()).append(" — ").append(binding.details2.getText()).append("\n");
        sb.append(binding.ex3.getText()).append(" — ").append(binding.details3.getText()).append("\n");

        try (OutputStream out = getContentResolver().openOutputStream(uri)) {
            if (out != null) {
                out.write(sb.toString().getBytes());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}