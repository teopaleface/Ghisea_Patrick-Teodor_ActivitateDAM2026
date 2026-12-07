package ro.ase.ghisea.challenge07;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler handler = new Handler(Looper.getMainLooper());

    private TextView tvText;
    private ImageView ivImagine;
    private Button btnDescarca;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvText = findViewById(R.id.tvText);
        ivImagine = findViewById(R.id.ivImagine);
        btnDescarca = findViewById(R.id.btnDescarca);

        btnDescarca.setOnClickListener(v -> descarca());
    }

    private void descarca() {
        btnDescarca.setEnabled(false);
        tvText.setText(R.string.se_descarca);
        ivImagine.setImageDrawable(null);

        String urlText = getString(R.string.url_text);
        String urlImagine = getString(R.string.url_imagine);

        executor.execute(() -> {
            try {
                String text = Retea.downloadText(urlText);
                Bitmap imagine = Retea.downloadImage(urlImagine);
                handler.post(() -> {
                    tvText.setText(text);
                    ivImagine.setImageBitmap(imagine);
                    btnDescarca.setEnabled(true);
                });
            } catch (Exception e) {
                e.printStackTrace();
                handler.post(() -> {
                    tvText.setText(getString(R.string.eroare, e.getMessage()));
                    btnDescarca.setEnabled(true);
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
