package ro.ase.ghisea.challenge06;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class CeasAdapter extends BaseAdapter {

    private final List<Ceas> ceasuri;
    private final LayoutInflater inflater;
    private final SimpleDateFormat format = new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault());

    public CeasAdapter(List<Ceas> ceasuri, Context context) {
        this.ceasuri = ceasuri;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return ceasuri.size();
    }

    @Override
    public Ceas getItem(int position) {
        return ceasuri.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_ceas, parent, false);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Ceas ceas = ceasuri.get(position);
        holder.tvMarca.setText(ceas.getMarca());
        holder.tvTip.setText(ceas.getTip().name());
        holder.tvPret.setText(convertView.getContext().getString(R.string.format_pret, ceas.getPret()));
        holder.tvApa.setText(ceas.isRezistentLaApa() ? R.string.rezistent_da : R.string.rezistent_nu);
        holder.tvGarantie.setText(convertView.getContext().getString(R.string.format_garantie, format.format(ceas.getExpirareGarantie())));
        return convertView;
    }

    private static class ViewHolder {
        final TextView tvMarca;
        final TextView tvTip;
        final TextView tvPret;
        final TextView tvApa;
        final TextView tvGarantie;

        ViewHolder(View view) {
            tvMarca = view.findViewById(R.id.tvMarca);
            tvTip = view.findViewById(R.id.tvTip);
            tvPret = view.findViewById(R.id.tvPret);
            tvApa = view.findViewById(R.id.tvApa);
            tvGarantie = view.findViewById(R.id.tvGarantie);
        }
    }
}
