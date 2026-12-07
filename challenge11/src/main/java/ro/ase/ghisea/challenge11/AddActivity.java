package ro.ase.ghisea.challenge11;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.content.IntentCompat;

import java.util.Calendar;
import java.util.Date;

public class AddActivity extends AppCompatActivity {

    public static final String EXTRA_CEAS = "ceas";
    public static final String EXTRA_POZITIE = "pozitie";

    private int pozitie = -1;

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

        spTip.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, TipCeas.values()));

        Ceas deModificat = IntentCompat.getParcelableExtra(getIntent(), EXTRA_CEAS, Ceas.class);
        if (deModificat != null && savedInstanceState == null) {
            pozitie = getIntent().getIntExtra(EXTRA_POZITIE, -1);
            completeaza(deModificat);
            setTitle(R.string.titlu_modificare);
        } else if (deModificat != null) {
            pozitie = getIntent().getIntExtra(EXTRA_POZITIE, -1);
            setTitle(R.string.titlu_modificare);
        }

        Button btnSalveaza = findViewById(R.id.btnSalveaza);
        btnSalveaza.setOnClickListener(v -> salveaza());

        aplicaSetari();
    }

    private void aplicaSetari() {
        SharedPreferences preferinte = getSharedPreferences(SetariActivity.FISIER_SETARI, Context.MODE_PRIVATE);
        int marime = preferinte.getInt(SetariActivity.CHEIE_MARIME, SetariActivity.MARIME_IMPLICITA);
        int culoare = preferinte.getInt(SetariActivity.CHEIE_CULOARE, SetariActivity.CULOARE_IMPLICITA);

        LinearLayout formular = findViewById(R.id.formular);
        for (int i = 0; i < formular.getChildCount(); i++) {
            View view = formular.getChildAt(i);
            if (view instanceof TextView && view.getId() != R.id.btnSalveaza) {
                ((TextView) view).setTextSize(marime);
                ((TextView) view).setTextColor(culoare);
            }
        }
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

        if (pozitie == -1) {
            FisierCeasuri.adaugaCeas(this, ceas);
        }

        Intent rezultat = new Intent();
        rezultat.putExtra(EXTRA_CEAS, (Parcelable) ceas);
        rezultat.putExtra(EXTRA_POZITIE, pozitie);
        setResult(RESULT_OK, rezultat);
        finish();
    }

    private void completeaza(Ceas ceas) {
        etMarca.setText(ceas.getMarca());
        etPret.setText(String.valueOf(ceas.getPret()));
        swRezistent.setChecked(ceas.isRezistentLaApa());
        spTip.setSelection(ceas.getTip().ordinal());
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(ceas.getExpirareGarantie());
        dpGarantie.updateDate(calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));
    }

    private Date citesteData() {
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.set(dpGarantie.getYear(), dpGarantie.getMonth(), dpGarantie.getDayOfMonth());
        return calendar.getTime();
    }
}
