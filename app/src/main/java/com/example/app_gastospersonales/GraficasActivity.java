package com.example.app_gastospersonales;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;


import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.utils.ColorTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class GraficasActivity extends AppCompatActivity {

    PieChart pieChartEgresos, pieChartIngresos;
    BaseDatos db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_graficas);

        pieChartEgresos = findViewById(R.id.pieChartEgresos);
        pieChartIngresos = findViewById(R.id.pieChartIngresos);
        db = new BaseDatos(this);

        cargarGraficaEgresos();
        cargarGraficaIngresos();
    }

    private void cargarGraficaEgresos() {
        Map<String, Float> egresos = db.obtenerTotalesPorCategoria("Egreso");
        List<PieEntry> entries = new ArrayList<>();
        for (Map.Entry<String, Float> entry : egresos.entrySet()) {
            entries.add(new PieEntry(entry.getValue(), entry.getKey()));
        }

        PieDataSet dataSet = new PieDataSet(entries, "Egresos por categoría");
        dataSet.setColors(ColorTemplate.MATERIAL_COLORS);
        dataSet.setValueTextSize(14f);

        PieData pieData = new PieData(dataSet);
        pieChartEgresos.setData(pieData);
        pieChartEgresos.invalidate();
    }

    private void cargarGraficaIngresos() {
        Map<String, Float> ingresos = db.obtenerTotalesPorCategoria("Ingreso");
        List<PieEntry> entries = new ArrayList<>();
        for (Map.Entry<String, Float> entry : ingresos.entrySet()) {
            entries.add(new PieEntry(entry.getValue(), entry.getKey()));
        }

        PieDataSet dataSet = new PieDataSet(entries, "Ingresos por categoría");
        dataSet.setColors(ColorTemplate.COLORFUL_COLORS);
        dataSet.setValueTextSize(14f);

        PieData pieData = new PieData(dataSet);
        pieChartIngresos.setData(pieData);
        pieChartIngresos.invalidate();
    }
}

