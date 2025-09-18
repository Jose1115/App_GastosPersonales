package com.example.app_gastospersonales;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class RegistroIngresosEgresosActivity extends AppCompatActivity {

    private static final String TAG = "RegistroIngresosEgresos";
    Spinner spnTipo, spnCategoria;
    EditText etMonto, etFecha;
    Button btnRegistrar;
    BaseDatos db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro_ingresos_egresos);

        // Inicializar elementos de la UI
        spnTipo = findViewById(R.id.spnTipo);
        spnCategoria = findViewById(R.id.spnCategoria);
        etMonto = findViewById(R.id.etMonto);
        etFecha = findViewById(R.id.etFecha);
        btnRegistrar = findViewById(R.id.btnRegistrar);
        db = new BaseDatos(this);

        btnRegistrar.setOnClickListener(v -> {
            String tipo = (spnTipo.getSelectedItem() != null) ? spnTipo.getSelectedItem().toString() : "";
            String categoria = (spnCategoria.getSelectedItem() != null) ? spnCategoria.getSelectedItem().toString() : "";
            String fecha = etFecha.getText().toString().trim();
            String montoStr = etMonto.getText().toString().trim();

            if (montoStr.isEmpty() || fecha.isEmpty() || tipo.isEmpty() || categoria.isEmpty()) {
                Toast.makeText(RegistroIngresosEgresosActivity.this, "Complete todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            double monto;
            try {
                monto = Double.parseDouble(montoStr);
            } catch (NumberFormatException e) {
                Toast.makeText(RegistroIngresosEgresosActivity.this, "Monto inválido", Toast.LENGTH_SHORT).show();
                Log.e(TAG, "Monto inválido: " + montoStr, e);
                return;
            }

            boolean insertado = db.insertarMovimiento(tipo, monto, categoria, fecha);
            if (insertado) {
                Toast.makeText(RegistroIngresosEgresosActivity.this, "registrado correctamente", Toast.LENGTH_SHORT).show();
                etMonto.setText("");
                etFecha.setText("");
            } else {
                Toast.makeText(RegistroIngresosEgresosActivity.this, "Error al registrar ", Toast.LENGTH_LONG).show();
                Log.e(TAG, "insertarMovimiento devolvió false. datos  tipo:" + tipo + " monto:" + monto + " categoria:" + categoria + " fecha:" + fecha);
            }
        });

        Button btnVerGraficas = findViewById(R.id.btnVerGraficas);
        btnVerGraficas.setOnClickListener(v -> {
            startActivity(new Intent(RegistroIngresosEgresosActivity.this, GraficasActivity.class));
        });


        // DatePicker
        etFecha.setOnClickListener(v -> {
            final Calendar calendario = Calendar.getInstance();
            int año = calendario.get(Calendar.YEAR);
            int mes = calendario.get(Calendar.MONTH);
            int dia = calendario.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    RegistroIngresosEgresosActivity.this,
                    (view, year, month, dayOfMonth) -> {
                        String fechaSeleccionada = dayOfMonth + "/" + (month + 1) + "/" + year;
                        etFecha.setText(fechaSeleccionada);
                    },
                    año, mes, dia);

            datePickerDialog.show();
        });
    }
}

