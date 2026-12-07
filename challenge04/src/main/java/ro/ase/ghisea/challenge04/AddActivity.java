package ro.ase.ghisea.challenge04;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

import java.util.ArrayList;
import java.util.List;

public class AddActivity extends AppCompatActivity {

    public static final String EXTRA_CEAS = "ceas";

    private EditText etMarca;
    private EditText etPret;
    private SwitchCompat swRezistent;
    private RadioGroup rgTip;
    private RatingBar rbEvaluare;
    private Spinner spCurea;
    private CheckBox cbCronometru;
    private CheckBox cbAlarma;
    private CheckBox cbGps;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);

        etMarca = findViewById(R.id.etMarca);
        etPret = findViewById(R.id.etPret);
        swRezistent = findViewById(R.id.swRezistent);
        rgTip = findViewById(R.id.rgTip);
        rbEvaluare = findViewById(R.id.rbEvaluare);
        spCurea = findViewById(R.id.spCurea);
        cbCronometru = findViewById(R.id.cbCronometru);
        cbAlarma = findViewById(R.id.cbAlarma);
        cbGps = findViewById(R.id.cbGps);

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

        Ceas ceas = new Ceas(marca, pret, swRezistent.isChecked(), citesteTipul(),
                rbEvaluare.getRating(), spCurea.getSelectedItem().toString(), citesteFunctiile());

        Intent rezultat = new Intent();
        rezultat.putExtra(EXTRA_CEAS, ceas);
        setResult(RESULT_OK, rezultat);
        finish();
    }

    private TipCeas citesteTipul() {
        int selectat = rgTip.getCheckedRadioButtonId();
        if (selectat == R.id.rbDigital) {
            return TipCeas.DIGITAL;
        }
        if (selectat == R.id.rbSmart) {
            return TipCeas.SMART;
        }
        return TipCeas.ANALOG;
    }

    private String[] citesteFunctiile() {
        List<String> functii = new ArrayList<>();
        for (CheckBox optiune : new CheckBox[]{cbCronometru, cbAlarma, cbGps}) {
            if (optiune.isChecked()) {
                functii.add(optiune.getText().toString());
            }
        }
        return functii.toArray(new String[0]);
    }
}
