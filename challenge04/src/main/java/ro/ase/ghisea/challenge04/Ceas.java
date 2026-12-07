package ro.ase.ghisea.challenge04;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

import java.util.Arrays;

public class Ceas implements Parcelable {

    private String marca;
    private int pret;
    private boolean rezistentLaApa;
    private TipCeas tip;
    private float evaluare;
    private String curea;
    private String[] functii;

    public Ceas(String marca, int pret, boolean rezistentLaApa, TipCeas tip,
                float evaluare, String curea, String[] functii) {
        this.marca = marca;
        this.pret = pret;
        this.rezistentLaApa = rezistentLaApa;
        this.tip = tip;
        this.evaluare = evaluare;
        this.curea = curea;
        this.functii = functii;
    }

    // Citirea trebuie făcută exact în ordinea din writeToParcel.
    protected Ceas(Parcel in) {
        marca = in.readString();
        pret = in.readInt();
        rezistentLaApa = in.readByte() != 0;
        tip = TipCeas.valueOf(in.readString());
        evaluare = in.readFloat();
        curea = in.readString();
        functii = in.createStringArray();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(marca);
        dest.writeInt(pret);
        dest.writeByte((byte) (rezistentLaApa ? 1 : 0));
        dest.writeString(tip.name());
        dest.writeFloat(evaluare);
        dest.writeString(curea);
        dest.writeStringArray(functii);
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

    public float getEvaluare() {
        return evaluare;
    }

    public void setEvaluare(float evaluare) {
        this.evaluare = evaluare;
    }

    public String getCurea() {
        return curea;
    }

    public void setCurea(String curea) {
        this.curea = curea;
    }

    public String[] getFunctii() {
        return functii;
    }

    public void setFunctii(String[] functii) {
        this.functii = functii;
    }

    @NonNull
    @Override
    public String toString() {
        return "Ceas{Marca='" + marca + "', Pret=" + pret + ", RezistentLaApa=" + rezistentLaApa
                + ", Tip=" + tip + ", Evaluare=" + evaluare + ", Curea='" + curea
                + "', Functii=" + Arrays.toString(functii) + "}";
    }
}
