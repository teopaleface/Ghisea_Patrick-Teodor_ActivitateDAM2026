package ro.ase.ghisea.challenge11;

import android.content.Context;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class FisierCeasuri {

    private static final String NUME_FISIER = "ceasuri.dat";

    public static void salveazaLista(Context context, ArrayList<Ceas> ceasuri) {
        try {
            FileOutputStream fos = context.openFileOutput(NUME_FISIER, Context.MODE_PRIVATE);
            ObjectOutputStream os = new ObjectOutputStream(fos);
            os.writeObject(ceasuri);
            os.close();
            fos.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @SuppressWarnings("unchecked")
    public static ArrayList<Ceas> citesteLista(Context context) {
        ArrayList<Ceas> ceasuri = new ArrayList<>();
        try {
            FileInputStream fis = context.openFileInput(NUME_FISIER);
            ObjectInputStream is = new ObjectInputStream(fis);
            ceasuri = (ArrayList<Ceas>) is.readObject();
            is.close();
            fis.close();
        } catch (FileNotFoundException ignored) {
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return ceasuri;
    }

    public static void adaugaCeas(Context context, Ceas ceas) {
        ArrayList<Ceas> ceasuri = citesteLista(context);
        ceasuri.add(ceas);
        salveazaLista(context, ceasuri);
    }
}
