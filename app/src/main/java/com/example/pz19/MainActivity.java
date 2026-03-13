package com.example.pz19;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class MainActivity extends AppCompatActivity implements InputNameDialogFragment.InputNameDialogListener {

    private TextView textViewDateTime;
    private Calendar currentDateTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textViewDateTime = findViewById(R.id.textViewDateTime);
        Button buttonShowDate = findViewById(R.id.buttonShowDate);
        Button buttonShowTime = findViewById(R.id.buttonShowTime);
        Button buttonShowCustomDialog = findViewById(R.id.buttonShowCustomDialog);

        currentDateTime = Calendar.getInstance();

        updateDateTimeDisplay();

        buttonShowDate.setOnClickListener(v -> showDatePickerDialog());

        buttonShowTime.setOnClickListener(v -> showTimePickerDialog());

        buttonShowCustomDialog.setOnClickListener(v -> showInputNameDialog());
    }


    @SuppressLint("SetTextI18n")
    private void updateDateTimeDisplay() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault());
        String formattedDateTime = sdf.format(currentDateTime.getTime());
        textViewDateTime.setText("Текущие: " + formattedDateTime);
    }


    private void showDatePickerDialog() {
        int year = currentDateTime.get(Calendar.YEAR);
        int month = currentDateTime.get(Calendar.MONTH);
        int day = currentDateTime.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year1, month1, dayOfMonth) -> {

                    currentDateTime.set(Calendar.YEAR, year1);
                    currentDateTime.set(Calendar.MONTH, month1);
                    currentDateTime.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                    updateDateTimeDisplay();
                    Toast.makeText(MainActivity.this, "Дата выбрана: " + dayOfMonth + "/" + (month1 + 1) + "/" + year1, Toast.LENGTH_SHORT).show();
                }, year, month, day);

        datePickerDialog.show();
    }


    private void showTimePickerDialog() {
        int hour = currentDateTime.get(Calendar.HOUR_OF_DAY);
        int minute = currentDateTime.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(this,
                (view, hourOfDay, minute1) -> {
                    currentDateTime.set(Calendar.HOUR_OF_DAY, hourOfDay);
                    currentDateTime.set(Calendar.MINUTE, minute1);
                    updateDateTimeDisplay();
                    Toast.makeText(MainActivity.this, "Время выбрано: " + hourOfDay + ":" + minute1, Toast.LENGTH_SHORT).show();
                }, hour, minute, true); // true - для 24-часового формата
        timePickerDialog.show();
    }


    private void showInputNameDialog() {
        InputNameDialogFragment dialog = new InputNameDialogFragment();
        dialog.show(getSupportFragmentManager(), "InputNameDialog");
    }


    @SuppressLint("SetTextI18n")
    @Override
    public void onNameEntered(String name) {
        if (name != null && !name.isEmpty()) {
            String currentText = textViewDateTime.getText().toString();
            textViewDateTime.setText("Привет, " + name + "!\n" + currentText);
            Toast.makeText(this, "Привет, " + name + "!", Toast.LENGTH_LONG).show();
        } else {
            Toast.makeText(this, "Имя не введено", Toast.LENGTH_SHORT).show();
        }
    }
}