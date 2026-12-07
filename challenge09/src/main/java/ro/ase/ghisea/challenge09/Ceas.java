package ro.ase.ghisea.challenge09;

import androidx.annotation.NonNull;

public class Ceas {

    private String marca;
    private int pret;
    private boolean rezistentLaApa;
    private String tip;

    public Ceas() {
    }

    public Ceas(String marca, int pret, boolean rezistentLaApa, String tip) {
        this.marca = marca;
        this.pret = pret;
        this.rezistentLaApa = rezistentLaApa;
        this.tip = tip;
    }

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

    public String getTip() {
        return tip;
    }

    public void setTip(String tip) {
        this.tip = tip;
    }

    @NonNull
    @Override
    public String toString() {
        return marca + " - " + tip + ", " + pret + " lei" + (rezistentLaApa ? ", rezistent la apă" : "");
    }
}
