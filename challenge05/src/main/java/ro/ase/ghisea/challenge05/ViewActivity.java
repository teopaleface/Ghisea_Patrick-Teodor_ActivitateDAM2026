package ro.ase.ghisea.challenge05;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.IntentCompat;

public class ViewActivity extends AppCompatActivity {

    public static final String EXTRA_CEAS = "ceasSelectat";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view);

        Ceas ceas = IntentCompat.getParcelableExtra(getIntent(), EXTRA_CEAS, Ceas.class);
        TextView tvCeas = findViewById(R.id.tvCeas);
        if (ceas != null) {
            tvCeas.setText(ceas.toString());
        }
    }
}
