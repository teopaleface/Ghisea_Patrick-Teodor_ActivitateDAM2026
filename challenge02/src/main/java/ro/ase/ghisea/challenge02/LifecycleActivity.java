package ro.ase.ghisea.challenge02;

import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

// Toate activitățile moștenesc clasa asta, ca să vedem în Logcat cum trec ele prin ciclul de viață.
public abstract class LifecycleActivity extends AppCompatActivity {

    public static final String TAG = "CicluViata";

    private void logheaza(String metoda) {
        String mesaj = getClass().getSimpleName() + " " + metoda;
        Log.e(TAG, mesaj);
        Log.w(TAG, mesaj);
        Log.d(TAG, mesaj);
        Log.i(TAG, mesaj);
        Log.v(TAG, mesaj);
    }

    @Override
    protected void onStart() {
        super.onStart();
        logheaza("onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        logheaza("onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        logheaza("onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        logheaza("onStop");
    }
}
