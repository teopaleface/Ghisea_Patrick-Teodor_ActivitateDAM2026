package ro.ase.ghisea.challenge05;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

import java.util.Calendar;
import java.util.Date;

public class AddActivity extends AppCompatActivity {

    public static final String EXTRA_CEAS = "ceas";

    private EditText etMarca;
    private EditText etPret;
    private SwitchCompat swRezistent;
    private Spinner spTip;
    private DatePicker dpGarantie;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);

        etMarca = findViewById(R.id.etMarca);
        etPret = findViewById(R.id.etPret);
        swRezistent = findViewById(R.id.swRezistent);
        spTip = findViewById(R.id.spTip);
        dpGarantie = findViewById(R.id.dpGarantie);

        // Spinner-ul ia valorile direct din enum, deci nu se pot alege alte tipuri.
        spTip.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, TipCeas.values()));

        Button btnSalveaza = findViewById(R.id.btnSalveaza);
        btnSalveaza.setOnClickListener(v -> salveaza());
    }

    private void salveaza() {
        String marca = etMarca.getText().toString().trim();
        if (marca.isEmpty()) {
            etMarca.setError(getString(R.string.eroare_marca));
            return;
        }

        int pret;
        try {
            pret = Integer.parseInt(etPret.getText().toString().trim());
        } catch (NumberFormatException e) {
            etPret.setError(getString(R.string.eroare_pret));
            return;
        }
        if (pret <= 0) {
            etPret.setError(getString(R.string.eroare_pret));
            return;
        }

        Ceas ceas = new Ceas(marca, pret, swRezistent.isChecked(),
                (TipCeas) spTip.getSelectedItem(), citesteData());

        Intent rezultat = new Intent();
        rezultat.putExtra(EXTRA_CEAS, ceas);
        setResult(RESULT_OK, rezultat);
        finish();
    }

    private Date citesteData() {
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.set(dpGarantie.getYear(), dpGarantie.getMonth(), dpGarantie.getDayOfMonth());
        return calendar.getTime();
    }
}
