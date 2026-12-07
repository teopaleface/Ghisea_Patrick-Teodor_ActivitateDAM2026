package ro.ase.ghisea.challenge06;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

public class FragmentScriere extends Fragment {

    public static final String CHEIE_REZULTAT = "rezultatScriere";
    public static final String CHEIE_TEXT = "text";

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_scriere, container, false);

        EditText etText = view.findViewById(R.id.etText);
        Button btnTrimite = view.findViewById(R.id.btnTrimite);

        btnTrimite.setOnClickListener(v -> {
            String text = etText.getText().toString().trim();
            if (text.isEmpty()) {
                etText.setError(getString(R.string.eroare_text));
                return;
            }
            Toast.makeText(requireContext(), getString(R.string.ati_scris, text), Toast.LENGTH_SHORT).show();

            Bundle rezultat = new Bundle();
            rezultat.putString(CHEIE_TEXT, text);
            getParentFragmentManager().setFragmentResult(CHEIE_REZULTAT, rezultat);
            getParentFragmentManager().popBackStack();
        });

        return view;
    }
}
