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
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity2 extends AppCompatActivity {
    private EditText userModif,passModif,cadauType,cadauNom,cadauDesc,cadauPrix;
     private   String key;
    private ListView lstlesCadeaux;
    private CadeauArrayAdapter adapte;
    private ArrayList<Cadeaux> cadeauxView=new ArrayList<Cadeaux>();
    boolean vrai=false;

    public boolean onCreateOptionsMenu(Menu menu) {

        MenuItem m1=menu.add(Menu.NONE,Menu.FIRST,0,"Modifier mes infos");
        MenuItem m2=menu.add(Menu.NONE,Menu.FIRST+1,1,"ajouter cadeaux");
        MenuItem m3=menu.add(Menu.NONE,Menu.FIRST+2,2,"voir cadeaux");
        MenuItem m4=menu.add(Menu.NONE,Menu.FIRST+3,3,"Retour à la page enfant");

        return true;
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);


            Bundle b = getIntent().getExtras();
            key = b.getString("key");

    }




    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        switch (item.getItemId()) {

            case Menu.FIRST:
                AlertDialog.Builder modif = new AlertDialog.Builder(this);
                modif.setTitle("Modification");
                modif.setView(R.layout.modifier);
                LayoutInflater inflater = LayoutInflater.from(this);
                View pomp = inflater.inflate(R.layout.modifier, null);

                this.userModif = (EditText) pomp.findViewById(R.id.txtUserModif);
                this.passModif = (EditText) pomp.findViewById(R.id.txtPassModif);

                modif.setPositiveButton("Modifier", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        try {

                            if (userModif.getText().toString().trim().isEmpty()) {
                                Toast.makeText(getApplicationContext(), "Le User  est vide", Toast.LENGTH_LONG).show();
                                return;
                            } else if (passModif.getText().toString().trim().isEmpty()) {
                                Toast.makeText(getApplicationContext(), "Le champ Password est vide", Toast.LENGTH_LONG).show();
                                return;
                            }

                            for (Enfant petit : EnfantDB.lesEnfants) {
                                if (key.equals(petit.getUsername())) {
                                    petit.setUsername(userModif.getText().toString());
                                    petit.setPassword(passModif.getText().toString());


                                    // Liste pour les cadeaux à mettre à jour
                                    ArrayList<Cadeaux> cadeauxToUpdate = new ArrayList<>();

                                    // Liste pour les cadeaux à supprimer
                                    ArrayList<Cadeaux> cadeauxToRemove = new ArrayList<>();


                                    for (Cadeaux cad3 : EnfantDB.lesCadeaux) {
                                        if (cad3.getUser().equals(key)) {

                                            Cadeaux newCadeau = new Cadeaux(userModif.getText().toString(),
                                                    cad3.getType(), cad3.getNom(), cad3.getDesc(), cad3.getPrix());

                                            cadeauxToUpdate.add(newCadeau);

                                            cadeauxToRemove.add(cad3);
                                        }
                                    }

                                // Supprimer les cadeaux de la liste d'origine
                                    EnfantDB.lesCadeaux.removeAll(cadeauxToRemove);

                                // Ajouter les cadeaux mis à jour
                                    EnfantDB.lesCadeaux.addAll(cadeauxToUpdate);

                                    Toast.makeText(getApplicationContext(), "Modification réussie", Toast.LENGTH_LONG).show();
                                    key = userModif.getText().toString();
                                        if(vrai){
                                    adapte.notifyDataSetChanged(); }
                                    break;
                                }
                            }

                        } catch (Exception e) {
                            Toast.makeText(MainActivity2.this, e.getMessage().toString(), Toast.LENGTH_LONG).show();
                        }
                    }
                });

                modif.setNegativeButton("Quitter", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();

                    }
                });


                modif.setView(pomp);
                modif.create().show();
                break;

            case Menu.FIRST + 1:

                AlertDialog.Builder cad = new AlertDialog.Builder(this);
                cad.setTitle("Add Cadeaux");
                cad.setView(R.layout.cadeaux);
                LayoutInflater inflater2 = LayoutInflater.from(this);
                View pompe2 = inflater2.inflate(R.layout.cadeaux, null);


                cadauType = (EditText) pompe2.findViewById(R.id.cadType);
                cadauNom = (EditText) pompe2.findViewById(R.id.cadNom);
                cadauDesc = (EditText) pompe2.findViewById(R.id.cadDesc);
                cadauPrix = (EditText) pompe2.findViewById(R.id.cadPrix);

                cad.setPositiveButton("Add", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {


                        try {

                            if (cadauType.getText().toString().trim().isEmpty()) {
                                Toast.makeText(getApplicationContext(), "Le champ Type est vide", Toast.LENGTH_LONG).show();
                                return;
                            } else if (cadauNom.getText().toString().trim().isEmpty()) {
                                Toast.makeText(getApplicationContext(), "Le champ Nom est vide", Toast.LENGTH_LONG).show();
                                return;
                            } else if (cadauDesc.getText().toString().isEmpty()) {
                                Toast.makeText(getApplicationContext(), "Le champ Desc est vide", Toast.LENGTH_LONG).show();
                                return;
                            } else if (cadauPrix.getText().toString().trim().isEmpty()) {
                                Toast.makeText(getApplicationContext(), "Le champ Prix est vide", Toast.LENGTH_LONG).show();
                                return;
                            }
                            double p1 = Double.parseDouble(cadauPrix.getText().toString());
                            Cadeaux c = new Cadeaux(key, cadauType.getText().toString(), cadauNom.getText().toString(), cadauDesc.getText().toString(), p1);
                            EnfantDB.lesCadeaux.add(c);


                            Toast.makeText(MainActivity2.this, "Cadeaux ajoute", Toast.LENGTH_LONG).show();

                        } catch (Exception e) {
                            Toast.makeText(MainActivity2.this, e.getMessage(), Toast.LENGTH_LONG).show();
                        }
                    }
                });


                cad.setView(pompe2);
                cad.create().show();
                break;
            case Menu.FIRST + 2:
                try {

                    cadeauxView.clear();
                    for (Cadeaux cad2 : EnfantDB.lesCadeaux) {
                        if (cad2.getUser().equals(key)) {
                            cadeauxView.add(cad2);
                            }
                        }


                if (!cadeauxView.isEmpty()) {
                    this.lstlesCadeaux = (ListView) findViewById(R.id.lstCadeaux);
                    this.adapte = new CadeauArrayAdapter(this, R.layout.cadeauarrayadapter, cadeauxView);
                    this.lstlesCadeaux.setAdapter(adapte); vrai=true;
                    adapte.notifyDataSetChanged();
                }
                else {
                    Toast.makeText(this, "pas de cadeaux pour cet enfant", Toast.LENGTH_SHORT).show();
                }
                }
                catch (Exception e) {
                    Toast.makeText(MainActivity2.this, e.getMessage(), Toast.LENGTH_LONG).show();
                }
                break;
            case Menu.FIRST+3:
                Intent r=new Intent(getApplicationContext(), PageEnfant.class);
                startActivity(r);
                break;


        }
        return true;
    }
}