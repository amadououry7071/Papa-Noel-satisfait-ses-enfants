package com.example.projetsessionnoel;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class PagePereNoel extends AppCompatActivity {
 private  String paysSelectionne;
    private ListView lstlesEnfants;
    private EnfantArrayAdapter adapte;
    private ArrayList<Enfant> EnfantView=new ArrayList<Enfant>();
    private EditText nomAr;
    private RechercheparnomArrayAdapter adapt;
    //private ListView lstlesCadeaux;
    private CadeauArrayAdapter adapte2;
    private ArrayList<Cadeaux> cadeauxView=new ArrayList<Cadeaux>();

    public boolean onCreateOptionsMenu(Menu menu) {

        MenuItem m1=menu.add(Menu.NONE,Menu.FIRST,0,"Voir tous les enfants par pays/ville");
        MenuItem m2=menu.add(Menu.NONE,Menu.FIRST+1,1,"Voir les informations personnelles d'un enfant");
        MenuItem m3=menu.add(Menu.NONE,Menu.FIRST+2,2,"Voir les cadeaux d'un enfant");
        MenuItem m4=menu.add(Menu.NONE,Menu.FIRST+3,3,"Retour à la page d'acceuil");
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        switch (item.getItemId()){

            case Menu.FIRST:





                if (Enfant.vilpays.isEmpty()) {

                    Toast.makeText(this, "Aucun pays disponible", Toast.LENGTH_SHORT).show();
                } else {
                    // Si l'ArrayList n'est pas vide
                    int index = 0;
                    AlertDialog.Builder aldE = new AlertDialog.Builder(this);

                    aldE.setSingleChoiceItems(Enfant.vilpays.toArray(new String[0]), index, new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialogInterface, int i) {

                         paysSelectionne = Enfant.vilpays.get(i);

                        }
                    });

                    aldE.setPositiveButton("Recherche", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialogInterface, int i) {

                            try {

                                EnfantView.clear();
                                for (Enfant cad2 : EnfantDB.lesEnfants) {
                                    if (cad2.getPays().equals(paysSelectionne)) {
                                        EnfantView.add(cad2);
                                    }
                                }


                                if (!EnfantView.isEmpty()) {
                                    lstlesEnfants = (ListView) findViewById(R.id.lstEnfants);
                                    adapte = new EnfantArrayAdapter(getApplicationContext(), R.layout.enfantarrayadapter, EnfantView);
                                    lstlesEnfants.setAdapter(adapte);
                                    adapte.notifyDataSetChanged();
                                }
                                else {
                                    Toast.makeText(getApplicationContext(), "non existants", Toast.LENGTH_SHORT).show();
                                }
                            }
                            catch (Exception e) {
                                Toast.makeText(getApplicationContext(), e.getMessage().toString(), Toast.LENGTH_SHORT).show();                }



                        }
                    });


                    aldE.create().show();
                }





                break;
            case Menu.FIRST+1:

                AlertDialog.Builder recher=new AlertDialog.Builder(this);
                recher.setTitle("Recherche par nom");
                recher.setView(R.layout.rechercheparnom);
                LayoutInflater inflater=LayoutInflater.from(this);
                View pompe4=inflater.inflate(R.layout.rechercheparnom,null);

                nomAr=(EditText) pompe4.findViewById(R.id.rechNomE);

                        recher.setView(pompe4);
                recher.setPositiveButton("Rechercher", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {


                        try {

                            if (nomAr.getText().toString().trim().isEmpty()) {
                                Toast.makeText(getApplicationContext(), "Le champ Nom est vide", Toast.LENGTH_LONG).show();
                                return;
                            }

                            ArrayList<Enfant>en=new ArrayList<>();


                            for (Enfant cad2 : EnfantDB.lesEnfants) {
                                if (cad2.getNom().equals(nomAr.getText().toString())){
                                    en.add(cad2);
                                }
                            }


                            if (!en.isEmpty()) {
                                lstlesEnfants = (ListView) findViewById(R.id.lstEnfants);
                                adapt = new RechercheparnomArrayAdapter(getApplicationContext(), R.layout.rechercheparnomarray,en);
                                lstlesEnfants.setAdapter(adapt);
                                adapt.notifyDataSetChanged();
                            }
                            else {
                                Toast.makeText(getApplicationContext(), "non existant", Toast.LENGTH_SHORT).show();
                            }
                        }
                        catch (Exception e) {
                            Toast.makeText(getApplicationContext(), e.getMessage().toString(), Toast.LENGTH_SHORT).show();                }



                    }
                });
                recher.create().show();

                break;
            case Menu.FIRST+2:
                try {

                    AlertDialog.Builder recher2=new AlertDialog.Builder(this);
                    recher2.setTitle("Recherche par Username");
                    recher2.setView(R.layout.rechercheparuser);
                    LayoutInflater inflater2=LayoutInflater.from(this);
                    View pompe42=inflater2.inflate(R.layout.rechercheparuser,null);

                    nomAr=(EditText) pompe42.findViewById(R.id.rechUserE);

                    recher2.setView(pompe42);
            recher2.setPositiveButton("Start", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialogInterface, int i) {


                    cadeauxView.clear();
                    for (Cadeaux cad2 : EnfantDB.lesCadeaux) {
                        if (cad2.getUser().equals(nomAr.getText().toString())) {
                            cadeauxView.add(cad2);
                        }
                    }


                    if (!cadeauxView.isEmpty()) {
                        lstlesEnfants = (ListView) findViewById(R.id.lstEnfants);
                        adapte2 = new CadeauArrayAdapter(getApplicationContext(), R.layout.cadeauarrayadapter, cadeauxView);
                      lstlesEnfants.setAdapter(adapte2);
                        adapte2.notifyDataSetChanged();
                    }
                    else {
                        Toast.makeText(getApplicationContext(), "pas de cadeaux pour cet enfant", Toast.LENGTH_SHORT).show();
                    }
                }
            });
            recher2.create().show();

        }
                catch (Exception e) {
                    Toast.makeText(getApplicationContext(), e.getMessage().toString(), Toast.LENGTH_SHORT).show();        }

                break;
            case Menu.FIRST+3:
                Intent r=new Intent(getApplicationContext(), MainActivity.class);
                startActivity(r);
                break;


        }




        return true;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_page_pere_noel);

        Toast.makeText(this, "Bonjour Papa", Toast.LENGTH_SHORT).show();
    }
}