package ro.ase.ghisea.challenge11;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Ceas implements Parcelable, Serializable {

    private static final long serialVersionUID = 1L;

    private String marca;
    private int pret;
    private boolean rezistentLaApa;
    private TipCeas tip;
    private Date expirareGarantie;

    public Ceas(String marca, int pret, boolean rezistentLaApa, TipCeas tip, Date expirareGarantie) {
        this.marca = marca;
        this.pret = pret;
        this.rezistentLaApa = rezistentLaApa;
        this.tip = tip;
        this.expirareGarantie = expirareGarantie;
    }

    protected Ceas(Parcel in) {
        marca = in.readString();
        pret = in.readInt();
        rezistentLaApa = in.readByte() != 0;
        tip = TipCeas.valueOf(in.readString());
        expirareGarantie = new Date(in.readLong());
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(marca);
        dest.writeInt(pret);
        dest.writeByte((byte) (rezistentLaApa ? 1 : 0));
        dest.writeString(tip.name());
        dest.writeLong(expirareGarantie.getTime());
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<Ceas> CREATOR = new Creator<Ceas>() {
        @Override
        public Ceas createFromParcel(Parcel in) {
            return new Ceas(in);
        }

        @Override
        public Ceas[] newArray(int size) {
            return new Ceas[size];
        }
    };

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getPret() {
        return pret;
    }

    public void setPret(int pret) {
        this.pret = pret;
    }

    public boolean isRezistentLaApa() {
        return rezistentLaApa;
    }

    public void setRezistentLaApa(boolean rezistentLaApa) {
        this.rezistentLaApa = rezistentLaApa;
    }

    public TipCeas getTip() {
        return tip;
    }

    public void setTip(TipCeas tip) {
        this.tip = tip;
    }

    public Date getExpirareGarantie() {
        return expirareGarantie;
    }

    public void setExpirareGarantie(Date expirareGarantie) {
        this.expirareGarantie = expirareGarantie;
    }

    @NonNull
    @Override
    public String toString() {
        String data = new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(expirareGarantie);
        return "Ceas{Marca='" + marca + "', Pret=" + pret + ", RezistentLaApa=" + rezistentLaApa
                + ", Tip=" + tip + ", ExpirareGarantie=" + data + "}";
    }
}
