package com.example.myapplication_6;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.Toast;
import android.widget.TextView;
import android.widget.EditText;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.widget.Button;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class MainActivity extends AppCompatActivity {

    private final static String FILE_NAME = "my_note.txt";
    private EditText noteEditor;

    private boolean isBold = false;
    private boolean isItalic = false;
    private float currentTextSize = 18f;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        noteEditor = findViewById(R.id.note_editor);
        Button btnSave = findViewById(R.id.btn_save);
        Button btnLoad = findViewById(R.id.btn_load);
        Button btnBold = findViewById(R.id.btn_bold);
        Button btnItalic = findViewById(R.id.btn_italic);
        Button btnSizePlus = findViewById(R.id.btn_size_plus);
        Button btnSizeMinus = findViewById(R.id.btn_size_minus);

        loadNote();

        btnSave.setOnClickListener(v -> saveNote());
        btnLoad.setOnClickListener(v -> loadNote());
        btnBold.setOnClickListener(v -> {
            isBold = !isBold;
            updateTextStyle();
        });
        btnItalic.setOnClickListener(v -> {
            isItalic = !isItalic;
            updateTextStyle();
        });
        btnSizePlus.setOnClickListener(v -> {
            if (currentTextSize < 36f) {
                currentTextSize += 2f;
                noteEditor.setTextSize(TypedValue.COMPLEX_UNIT_SP, currentTextSize);
            }
        });

        // Форматирование: Уменьшить шрифт
        btnSizeMinus.setOnClickListener(v -> {
            if (currentTextSize > 12f) {
                currentTextSize -= 2f;
                noteEditor.setTextSize(TypedValue.COMPLEX_UNIT_SP, currentTextSize);
            }
        });
    }

    private void updateTextStyle() {
        if (isBold && isItalic) {
            noteEditor.setTypeface(null, Typeface.BOLD_ITALIC);
        } else if (isBold) {
            noteEditor.setTypeface(null, Typeface.BOLD);
        } else if (isItalic) {
            noteEditor.setTypeface(null, Typeface.ITALIC);
        } else {
            noteEditor.setTypeface(null, Typeface.NORMAL);
        }
    }

    private void saveNote() {
        String text = noteEditor.getText().toString();
        try (FileOutputStream fos = openFileOutput(FILE_NAME, MODE_PRIVATE)) {
            fos.write(text.getBytes());
            Toast.makeText(this, "Заметка сохранена", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            Toast.makeText(this, "Ошибка сохранения: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void loadNote() {
        try (FileInputStream fin = openFileInput(FILE_NAME)) {
            byte[] bytes = new byte[fin.available()];
            fin.read(bytes);
            String text = new String(bytes);
            noteEditor.setText(text);
            noteEditor.setSelection(text.length());
            Toast.makeText(this, "Заметка загружена", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {

        }
    }
}