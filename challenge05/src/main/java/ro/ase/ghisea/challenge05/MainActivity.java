package ro.ase.ghisea.challenge05;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.IntentCompat;
import androidx.core.os.BundleCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private static final String STARE_LISTA = "stareLista";

    private ArrayList<Ceas> ceasuri = new ArrayList<>();
    private ArrayAdapter<Ceas> adapter;

    private final ActivityResultLauncher<Intent> launcher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                Intent data = result.getData();
                if (result.getResultCode() == RESULT_OK && data != null) {
                    Ceas ceas = IntentCompat.getParcelableExtra(data, AddActivity.EXTRA_CEAS, Ceas.class);
                    if (ceas != null) {
                        ceasuri.add(ceas);
                        adapter.notifyDataSetChanged();
                        Toast.makeText(this, ceas.toString(), Toast.LENGTH_SHORT).show();
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (savedInstanceState != null) {
            ArrayList<Ceas> salvate =
                    BundleCompat.getParcelableArrayList(savedInstanceState, STARE_LISTA, Ceas.class);
            if (salvate != null) {
                ceasuri = salvate;
            }
        }

        // ArrayAdapter afișează fiecare element prin toString().
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, ceasuri);
        ListView lvCeasuri = findViewById(R.id.lvCeasuri);
        lvCeasuri.setAdapter(adapter);
        lvCeasuri.setEmptyView(findViewById(R.id.tvListaGoala));

        lvCeasuri.setOnItemClickListener((parent, view, pozitie, id) -> {
            Intent intent = new Intent(MainActivity.this, ViewActivity.class);
            intent.putExtra(ViewActivity.EXTRA_CEAS, ceasuri.get(pozitie));
            startActivity(intent);
        });

        lvCeasuri.setOnItemLongClickListener((parent, view, pozitie, id) -> {
            new AlertDialog.Builder(this)
                    .setMessage(R.string.confirmare_stergere)
                    .setNegativeButton(R.string.nu, null)
                    .setPositiveButton(R.string.da, (dialog, buton) -> {
                        ceasuri.remove(pozitie);
                        adapter.notifyDataSetChanged();
                    })
                    .show();
            return true;
        });

        Button btnAdauga = findViewById(R.id.btnAdauga);
        btnAdauga.setOnClickListener(v ->
                launcher.launch(new Intent(MainActivity.this, AddActivity.class)));
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putParcelableArrayList(STARE_LISTA, ceasuri);
    }
}
