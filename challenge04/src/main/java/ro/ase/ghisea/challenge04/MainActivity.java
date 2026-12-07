package ro.ase.ghisea.challenge04;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.IntentCompat;
import androidx.core.os.BundleCompat;

public class MainActivity extends AppCompatActivity {

    private static final String STARE_CEAS = "stareCeas";

    private TextView tvCeas;
    private Ceas ceas;

    private final ActivityResultLauncher<Intent> launcher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                Intent data = result.getData();
                if (result.getResultCode() == RESULT_OK && data != null) {
                    ceas = IntentCompat.getParcelableExtra(data, AddActivity.EXTRA_CEAS, Ceas.class);
                    afiseazaCeasul();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvCeas = findViewById(R.id.tvCeas);
        Button btnAdauga = findViewById(R.id.btnAdauga);
        btnAdauga.setOnClickListener(v ->
                launcher.launch(new Intent(MainActivity.this, AddActivity.class)));

        if (savedInstanceState != null) {
            ceas = BundleCompat.getParcelable(savedInstanceState, STARE_CEAS, Ceas.class);
            afiseazaCeasul();
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putParcelable(STARE_CEAS, ceas);
    }

    private void afiseazaCeasul() {
        if (ceas != null) {
            tvCeas.setText(ceas.toString());
        }
    }
}
