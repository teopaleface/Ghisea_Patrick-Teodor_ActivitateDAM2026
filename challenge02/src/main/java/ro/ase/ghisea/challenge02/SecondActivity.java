package ro.ase.ghisea.challenge02;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;

public class SecondActivity extends LifecycleActivity {

    // Activitatea 3 se deschide cu rezultat: când se închide, mesajul ei ajunge aici și îl afișăm în Toast.
    private final ActivityResultLauncher<Intent> launcher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                Intent data = result.getData();
                if (result.getResultCode() == RESULT_OK && data != null) {
                    String mesaj = data.getStringExtra(ThirdActivity.EXTRA_RASPUNS);
                    Toast.makeText(this, mesaj, Toast.LENGTH_LONG).show();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView tvMesaj = findViewById(R.id.tvMesaj);
        Button btnActivitate1 = findViewById(R.id.btnActivitate1);
        Button btnActivitate3 = findViewById(R.id.btnActivitate3);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            tvMesaj.setText(extras.getString(MainActivity.EXTRA_MESAJ));
        }

        btnActivitate1.setOnClickListener(v -> {
            Intent intent = new Intent(SecondActivity.this, MainActivity.class);
            intent.putExtra(MainActivity.EXTRA_MESAJ, getString(R.string.mesaj_din_2));
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });

        btnActivitate3.setOnClickListener(v ->
                launcher.launch(new Intent(SecondActivity.this, ThirdActivity.class)));
    }
}
