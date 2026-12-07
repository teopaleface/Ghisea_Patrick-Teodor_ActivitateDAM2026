package ro.ase.ghisea.challenge06;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

public class FragmentText extends Fragment {

    public static final String ARG_TEXT = "text";

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_text, container, false);

        String text = getArguments() != null ? getArguments().getString(ARG_TEXT, "") : "";
        if (!text.isEmpty()) {
            TextView tvText = view.findViewById(R.id.tvText);
            tvText.setText(text);
        }
        return view;
    }
}
