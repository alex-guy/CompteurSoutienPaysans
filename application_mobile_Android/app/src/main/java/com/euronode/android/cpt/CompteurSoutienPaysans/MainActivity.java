//
//  MainActivity
//  CompteurSoutienPaysans
//
//  Created by Alexandre GUY on 23/12/2018.
//  Copyright © 2018 Alexandre GUY. All rights reserved.
//
//  Licence: GPLv3

//
//  Activité principale
//

package com.euronode.android.cpt.CompteurSoutienPaysans;

import android.os.Bundle;
import android.os.StrictMode;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import androidx.appcompat.app.AppCompatActivity;

import android.util.Log;
import android.view.MenuItem;
import android.widget.FrameLayout;

import com.euronode.android.cpt.CompteurSoutienPaysans.ui.tabaccueil.TabAccueilFragment;
import com.euronode.android.cpt.CompteurSoutienPaysans.ui.tabapropos.TabAproposFragment;
import com.euronode.android.cpt.CompteurSoutienPaysans.ui.tabcarte.TabCarteFragment;
import com.euronode.android.cpt.CompteurSoutienPaysans.ui.tabchiffres.ChiffresRegionsFragment;


// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
// classe MainActivity
// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
public class MainActivity extends AppCompatActivity {

    FrameLayout frameLayout;
    FragmentManager fragmentManager;
    Fragment fragment;
    BottomNavigationView bottomNavigationView;
    String tab_courante = "";
    private final String TAG = "[CPTGJ] MainActivity";


    // ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    // listener sur les boutons du TabView, affiche les fragments
    // ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    private BottomNavigationView.OnNavigationItemSelectedListener mOnNavigationItemSelectedListener
            = new BottomNavigationView.OnNavigationItemSelectedListener() {

        @Override
        public boolean onNavigationItemSelected(@NonNull MenuItem item) {
            if (item.getItemId() == R.id.navigation_accueil) {
                if (!tab_courante.equals("accueil")) {
                    fragment = new TabAccueilFragment();
                    loadFragment(fragment);
                    tab_courante = "accueil";
                }
                return true;
            }
            else if (item.getItemId() == R.id.navigation_chiffres) {
                if (!tab_courante.equals("chiffres")) {
                    fragment = new ChiffresRegionsFragment();
                    loadFragment(fragment);
                    tab_courante = "chiffres";
                }
                return true;
            }
            else if (item.getItemId() == R.id.navigation_carte) {
                if (!tab_courante.equals("carte")) {
                    fragment = new TabCarteFragment();
                    loadFragment(fragment);
                    tab_courante = "carte";
                }
                return true;
            }
            else if (item.getItemId() == R.id.navigation_apropos) {
                if (!tab_courante.equals("apropos")) {
                    fragment = new TabAproposFragment();
                    loadFragment(fragment);
                    tab_courante = "apropos";
                }
                return true;
            }

            return false;
        }
    };


    // ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    // affiche un fragment
    // ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.frame_container, fragment,null);
        /* Comment this line and it should work!*/
        //transaction.addToBackStack(null);
        transaction.commit();
    }


    // ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    // onCreate
    // ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Pour autoriser les requetes POST depuis le thread principal
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);

        // Suppression du titre de l'app
        getSupportActionBar().hide();

        // Initialisation du singleton
        Brain.initInstance(getString(R.string.cle_chiffrement));

        fragmentManager = getSupportFragmentManager();

        if(findViewById(R.id.frame_container)!=null){
            if(savedInstanceState!=null){
                return;
            }
        }
        bottomNavigationView = (BottomNavigationView) findViewById(R.id.navigation);
        bottomNavigationView.setOnNavigationItemSelectedListener(mOnNavigationItemSelectedListener);

        fragment = new TabAccueilFragment();
        loadFragment(fragment);
        tab_courante = "accueil";

    }

    @Override
    protected void onSaveInstanceState(Bundle b) {
        Log.d(TAG,"onSaveInstanceState ++++++++++++++++++++++++++++++++");
        super.onSaveInstanceState(b);
    }
}
