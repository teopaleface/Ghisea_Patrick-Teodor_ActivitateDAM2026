package ro.ase.ghisea.challenge09;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final List<Ceas> ceasuri = new ArrayList<>();

    private ArrayAdapter<Ceas> adapter;
    private TextView tvListaGoala;
    private Button btnIncarca;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvListaGoala = findViewById(R.id.tvListaGoala);
        btnIncarca = findViewById(R.id.btnIncarca);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, ceasuri);
        ListView lvCeasuri = findViewById(R.id.lvCeasuri);
        lvCeasuri.setAdapter(adapter);
        lvCeasuri.setEmptyView(tvListaGoala);

        btnIncarca.setOnClickListener(v -> incarca());
    }

    private void incarca() {
        btnIncarca.setEnabled(false);
        tvListaGoala.setText(R.string.se_incarca);
        String url = getString(R.string.url_json);

        executor.execute(() -> {
            try {
                String json = JsonParser.downloadText(url);
                List<Ceas> lista = JsonParser.parsareJson(json);
                handler.post(() -> {
                    ceasuri.clear();
                    ceasuri.addAll(lista);
                    adapter.notifyDataSetChanged();
                    btnIncarca.setEnabled(true);
                    Toast.makeText(this, getString(R.string.numar_incarcate, lista.size()), Toast.LENGTH_SHORT).show();
                });
            } catch (Exception e) {
                e.printStackTrace();
                handler.post(() -> {
                    tvListaGoala.setText(getString(R.string.eroare, e.getMessage()));
                    btnIncarca.setEnabled(true);
                });
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}
