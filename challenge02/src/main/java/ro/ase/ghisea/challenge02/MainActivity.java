package ro.ase.ghisea.challenge02;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends LifecycleActivity {

    public static final String EXTRA_MESAJ = "Mesaj";

    private TextView tvMesaj;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvMesaj = findViewById(R.id.tvMesaj);
        Button btnDeschide = findViewById(R.id.btnDeschide);

        btnDeschide.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra(EXTRA_MESAJ, getString(R.string.mesaj_din_1));
            startActivity(intent);
        });

        afiseazaMesajul(getIntent());
    }

    // Activitatea 2 revine aici cu CLEAR_TOP, deci mesajul nou vine prin onNewIntent, nu prin onCreate.
    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        afiseazaMesajul(intent);
    }

    private void afiseazaMesajul(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras != null && extras.getString(EXTRA_MESAJ) != null) {
            tvMesaj.setText(extras.getString(EXTRA_MESAJ));
        }
    }
}
