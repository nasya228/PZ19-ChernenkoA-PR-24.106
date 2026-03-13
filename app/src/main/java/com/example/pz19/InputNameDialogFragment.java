package com.example.pz19;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class InputNameDialogFragment extends DialogFragment {


    public interface InputNameDialogListener {
        void onNameEntered(String name);
    }

    private InputNameDialogListener listener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        try {
            listener = (InputNameDialogListener) context;
        } catch (ClassCastException e) {
            throw new ClassCastException(context + " должен реализовать InputNameDialogListener");
        }
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());

        LayoutInflater inflater = requireActivity().getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_input_name, null);

        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) final EditText editTextName = dialogView.findViewById(R.id.editTextName);

        builder.setView(dialogView)
                .setTitle("Введите ваше имя")
                .setPositiveButton("OK", (dialog, which) -> {
                    String name = editTextName.getText().toString();
                    listener.onNameEntered(name);
                })
                .setNegativeButton("Отмена", (dialog, which) -> listener.onNameEntered(""));

        return builder.create();
    }
}
