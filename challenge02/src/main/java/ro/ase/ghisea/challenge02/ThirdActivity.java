package ro.ase.ghisea.challenge02;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

public class ThirdActivity extends LifecycleActivity {

    public static final String EXTRA_RASPUNS = "Raspuns";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        EditText etMesaj = findViewById(R.id.etMesaj);
        Button btnTrimite = findViewById(R.id.btnTrimite);

        btnTrimite.setOnClickListener(v -> {
            String text = etMesaj.getText().toString().trim();
            if (text.isEmpty()) {
                etMesaj.setError(getString(R.string.eroare_mesaj_gol));
                return;
            }
            Intent raspuns = new Intent();
            raspuns.putExtra(EXTRA_RASPUNS, text);
            setResult(RESULT_OK, raspuns);
            finish();
        });
    }
}
