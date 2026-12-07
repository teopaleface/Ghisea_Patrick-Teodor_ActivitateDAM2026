package ro.ase.ghisea.challenge06;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;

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
    private CeasAdapter adapter;

    private final ActivityResultLauncher<Intent> launcher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                Intent data = result.getData();
                if (result.getResultCode() != RESULT_OK || data == null) {
                    return;
                }
                Ceas primit = IntentCompat.getParcelableExtra(data, AddActivity.EXTRA_CEAS, Ceas.class);
                if (primit == null) {
                    return;
                }
                int pozitie = data.getIntExtra(AddActivity.EXTRA_POZITIE, -1);
                if (pozitie >= 0 && pozitie < ceasuri.size()) {
                    Ceas selectat = ceasuri.get(pozitie);
                    selectat.setMarca(primit.getMarca());
                    selectat.setPret(primit.getPret());
                    selectat.setRezistentLaApa(primit.isRezistentLaApa());
                    selectat.setTip(primit.getTip());
                    selectat.setExpirareGarantie(primit.getExpirareGarantie());
                } else {
                    ceasuri.add(primit);
                }
                adapter.notifyDataSetChanged();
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

        adapter = new CeasAdapter(ceasuri, this);
        ListView lvCeasuri = findViewById(R.id.lvCeasuri);
        lvCeasuri.setAdapter(adapter);
        lvCeasuri.setEmptyView(findViewById(R.id.tvListaGoala));

        lvCeasuri.setOnItemClickListener((parent, view, pozitie, id) -> {
            Intent intent = new Intent(MainActivity.this, AddActivity.class);
            intent.putExtra(AddActivity.EXTRA_CEAS, ceasuri.get(pozitie));
            intent.putExtra(AddActivity.EXTRA_POZITIE, pozitie);
            launcher.launch(intent);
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
