package com.example.myapplication_8;
import com.example.myapplication_8.databinding.ActivityMainBinding;

import android.app.AlertDialog;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.net.Uri;


import java.io.OutputStream;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;

    private final ActivityResultLauncher<String> exportLauncher=
            registerForActivityResult(new ActivityResultContracts.CreateDocument("text/plain"),
                    uri ->{
                        if (uri != null) writeMenuToFile(uri);
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnShare.setOnClickListener(v -> {
            String dish = binding.dish1.getText() + " - " + binding.price1.getText();
            String text = "Меню кафе: " + dish;
            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_TEXT, text);
            startActivity(Intent.createChooser(intent,"Поделиться"));
        });

        binding.btnExport.setOnClickListener(v ->
                new AlertDialog.Builder(this)
                        .setTitle("Экспорт меню")
                        .setMessage("Сохранить меню в файл?")
                        .setNegativeButton(android.R.string.cancel, null)
                        .setNegativeButton(android.R.string.ok, (dialog, which) ->
                                exportLauncher.launch("menu.txt"))
                        .show());
        final String[] currentCategory = {getString(R.string.category_breakfast)};

        binding.tabBreakfast.setOnClickListener(v -> {
            currentCategory[0] = getString(R.string.category_breakfast);
            binding.dish1.setText(R.string.dish_1);
            binding.price1.setText(R.string.price_1);
            binding.dish2.setText(R.string.dish_2);
            binding.price2.setText(R.string.price_2);
        });

        binding.tabLunch.setOnClickListener(v -> {
            currentCategory[0] = getString(R.string.category_lunch);
            binding.dish1.setText(R.string.dish_3);
            binding.price1.setText(R.string.price_3);
            binding.dish2.setText(R.string.dish_4);
            binding.price2.setText(R.string.price_4);
        });

        binding.tabDrink.setOnClickListener(v -> {
            currentCategory[0] = getString(R.string.category_drinks);
            binding.dish1.setText(R.string.dish_5);
            binding.price1.setText(R.string.price_5);
            binding.dish2.setText(R.string.dish_6);
            binding.price2.setText(R.string.price_6);
        });
    }
    private void writeMenuToFile(Uri uri){
        boolean isDark = (getResources().getConfiguration().uiMode&
                Configuration.UI_MODE_NIGHT_MASK)
                == Configuration.UI_MODE_NIGHT_YES;
        String themeName = isDark ? "dark" : "Theme.Cafe";

        StringBuilder sb = new StringBuilder();
        sb.append("Тема: ").append(themeName).append("\n");
        sb.append(binding.dish1.getText()).append(" - ").append(binding.price1.getText()).append("\n");
        sb.append(binding.dish2.getText()).append(" - ").append(binding.price2.getText()).append("\n");
        sb.append(binding.dish3.getText()).append(" - ").append(binding.price3.getText()).append("\n");

        try(OutputStream out = getContentResolver().openOutputStream(uri)){
            if(out != null) out.write(sb.toString().getBytes());
        } catch(Exception e){
            e.printStackTrace();
        }
    }
}