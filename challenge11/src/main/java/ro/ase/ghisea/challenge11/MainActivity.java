package ro.ase.ghisea.challenge11;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.IntentCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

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
                    FisierCeasuri.salveazaLista(this, ceasuri);
                } else {
                    ceasuri.add(primit);
                }
                adapter.notifyDataSetChanged();
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ceasuri = FisierCeasuri.citesteLista(this);

        adapter = new CeasAdapter(ceasuri, this);
        ListView lvCeasuri = findViewById(R.id.lvCeasuri);
        lvCeasuri.setAdapter(adapter);
        lvCeasuri.setEmptyView(findViewById(R.id.tvListaGoala));

        lvCeasuri.setOnItemClickListener((parent, view, pozitie, id) -> {
            Intent intent = new Intent(MainActivity.this, AddActivity.class);
            intent.putExtra(AddActivity.EXTRA_CEAS, (Parcelable) ceasuri.get(pozitie));
            intent.putExtra(AddActivity.EXTRA_POZITIE, pozitie);
            launcher.launch(intent);
        });

        lvCeasuri.setOnItemLongClickListener((parent, view, pozitie, id) -> {
            new AlertDialog.Builder(this)
                    .setMessage(R.string.confirmare_stergere)
                    .setNegativeButton(R.string.nu, null)
                    .setPositiveButton(R.string.da, (dialog, buton) -> {
                        ceasuri.remove(pozitie);
                        FisierCeasuri.salveazaLista(this, ceasuri);
                        adapter.notifyDataSetChanged();
                    })
                    .show();
            return true;
        });

        Button btnAdauga = findViewById(R.id.btnAdauga);
        btnAdauga.setOnClickListener(v ->
                launcher.launch(new Intent(MainActivity.this, AddActivity.class)));

        Button btnSetari = findViewById(R.id.btnSetari);
        btnSetari.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, SetariActivity.class)));
    }
}
