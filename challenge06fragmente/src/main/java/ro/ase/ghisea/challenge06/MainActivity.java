package ro.ase.ghisea.challenge06;

import android.os.Bundle;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentManager;

import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    private static final String STARE_TEXT = "stareText";

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private String textPrimit = "";
    private boolean afiseazaTextul = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.nav_view);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar,
                R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        navigationView.setNavigationItemSelectedListener(item -> {
            if (item.getItemId() == R.id.nav_scrie) {
                deschideFragmentulDeScriere();
            } else if (item.getItemId() == R.id.nav_text) {
                deschideFragmentulCuText();
            }
            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });

        FragmentManager manager = getSupportFragmentManager();

        // Fragmentul 1 trimite textul aici înainte să se închidă.
        manager.setFragmentResultListener(FragmentScriere.CHEIE_REZULTAT, this, (cheie, rezultat) -> {
            textPrimit = rezultat.getString(FragmentScriere.CHEIE_TEXT, "");
            afiseazaTextul = true;
        });

        // popBackStack rulează asincron: fragmentul 2 se deschide abia după ce fragmentul 1 a dispărut.
        manager.addOnBackStackChangedListener(() -> {
            if (manager.getBackStackEntryCount() == 0) {
                navigationView.setCheckedItem(R.id.nav_text);
                if (afiseazaTextul) {
                    afiseazaTextul = false;
                    afiseazaFragmentulCuText();
                }
            }
        });

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                    setEnabled(true);
                }
            }
        });

        if (savedInstanceState == null) {
            deschideFragmentulCuText();
        } else {
            textPrimit = savedInstanceState.getString(STARE_TEXT, "");
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(STARE_TEXT, textPrimit);
    }

    private void deschideFragmentulDeScriere() {
        FragmentManager manager = getSupportFragmentManager();
        manager.popBackStackImmediate(null, FragmentManager.POP_BACK_STACK_INCLUSIVE);
        manager.beginTransaction()
                .replace(R.id.fragment_container, new FragmentScriere())
                .addToBackStack(null)
                .commit();
        navigationView.setCheckedItem(R.id.nav_scrie);
    }

    // Din meniu putem fi încă pe fragmentul 1, așa că golim mai întâi stiva.
    private void deschideFragmentulCuText() {
        getSupportFragmentManager().popBackStackImmediate(null, FragmentManager.POP_BACK_STACK_INCLUSIVE);
        afiseazaFragmentulCuText();
    }

    // Rulează și din listenerul stivei, unde nu avem voie să apelăm popBackStackImmediate.
    private void afiseazaFragmentulCuText() {
        Bundle argumente = new Bundle();
        argumente.putString(FragmentText.ARG_TEXT, textPrimit);
        FragmentText fragment = new FragmentText();
        fragment.setArguments(argumente);

        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
        navigationView.setCheckedItem(R.id.nav_text);
    }
}
