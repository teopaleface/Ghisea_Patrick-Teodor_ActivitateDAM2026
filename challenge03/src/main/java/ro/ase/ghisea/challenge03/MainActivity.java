package ro.ase.ghisea.challenge03;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText etMesaj = findViewById(R.id.etMesaj);
        SwitchCompat swConfirmare = findViewById(R.id.swConfirmare);
        Button btnAfiseaza = findViewById(R.id.btnAfiseaza);
        TextView tvRezultat = findViewById(R.id.tvRezultat);

        // După o rotire Android reface starea switch-ului, deci butonul se ia după ea, nu după o valoare fixă.
        btnAfiseaza.setEnabled(swConfirmare.isChecked());
        swConfirmare.setOnCheckedChangeListener((buton, bifat) -> btnAfiseaza.setEnabled(bifat));

        btnAfiseaza.setOnClickListener(v -> {
            String text = etMesaj.getText().toString().trim();
            if (text.isEmpty()) {
                etMesaj.setError(getString(R.string.eroare_gol));
                return;
            }
            tvRezultat.setText(text);
            Toast.makeText(this, R.string.confirmare, Toast.LENGTH_SHORT).show();
        });
    }
}
