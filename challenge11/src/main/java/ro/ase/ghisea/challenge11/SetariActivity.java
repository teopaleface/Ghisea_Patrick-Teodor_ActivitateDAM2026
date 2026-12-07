package ro.ase.ghisea.challenge11;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SetariActivity extends AppCompatActivity {

    public static final String FISIER_SETARI = "setari";
    public static final String CHEIE_MARIME = "marimeText";
    public static final String CHEIE_CULOARE = "culoareText";
    public static final int MARIME_IMPLICITA = 16;
    public static final int CULOARE_IMPLICITA = Color.BLACK;

    private static final int MARIME_MINIMA = 12;

    private SeekBar sbMarime;
    private RadioGroup rgCuloare;
    private TextView tvMarime;
    private TextView tvExemplu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_setari);

        sbMarime = findViewById(R.id.sbMarime);
        rgCuloare = findViewById(R.id.rgCuloare);
        tvMarime = findViewById(R.id.tvMarime);
        tvExemplu = findViewById(R.id.tvExemplu);

        SharedPreferences preferinte = getSharedPreferences(FISIER_SETARI, Context.MODE_PRIVATE);
        int marime = preferinte.getInt(CHEIE_MARIME, MARIME_IMPLICITA);
        int culoare = preferinte.getInt(CHEIE_CULOARE, CULOARE_IMPLICITA);

        sbMarime.setProgress(marime - MARIME_MINIMA);
        rgCuloare.check(idPentruCuloare(culoare));
        actualizeazaExemplu();

        sbMarime.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                actualizeazaExemplu();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });
        rgCuloare.setOnCheckedChangeListener((group, checkedId) -> actualizeazaExemplu());

        Button btnSalveaza = findViewById(R.id.btnSalveazaSetari);
        btnSalveaza.setOnClickListener(v -> {
            SharedPreferences.Editor editor = preferinte.edit();
            editor.putInt(CHEIE_MARIME, marimeAleasa());
            editor.putInt(CHEIE_CULOARE, culoareAleasa());
            editor.apply();
            Toast.makeText(this, R.string.setari_salvate, Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    private int marimeAleasa() {
        return sbMarime.getProgress() + MARIME_MINIMA;
    }

    private int culoareAleasa() {
        int id = rgCuloare.getCheckedRadioButtonId();
        if (id == R.id.rbAlbastru) {
            return Color.BLUE;
        } else if (id == R.id.rbRosu) {
            return Color.RED;
        } else if (id == R.id.rbVerde) {
            return Color.rgb(0, 128, 0);
        }
        return Color.BLACK;
    }

    private int idPentruCuloare(int culoare) {
        if (culoare == Color.BLUE) {
            return R.id.rbAlbastru;
        } else if (culoare == Color.RED) {
            return R.id.rbRosu;
        } else if (culoare == Color.rgb(0, 128, 0)) {
            return R.id.rbVerde;
        }
        return R.id.rbNegru;
    }

    private void actualizeazaExemplu() {
        tvMarime.setText(getString(R.string.format_marime, marimeAleasa()));
        tvExemplu.setTextSize(marimeAleasa());
        tvExemplu.setTextColor(culoareAleasa());
    }
}
