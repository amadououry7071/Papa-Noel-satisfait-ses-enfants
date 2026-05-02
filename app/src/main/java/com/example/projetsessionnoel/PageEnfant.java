package com.example.projetsessionnoel;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PageEnfant extends AppCompatActivity {
private ImageView pereenfant;
private EditText nom,prenom,age,pays,ville,username,password;
private EditText userConn,passConn;
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        MenuItem m1=menu.add(Menu.NONE,Menu.FIRST,0,"M'INSCRIRE");
        MenuItem m2=menu.add(Menu.NONE,Menu.FIRST+1,1,"Me CONNECTER");
        MenuItem m3=menu.add(Menu.NONE,Menu.FIRST+2,2,"Retour à la page d'acceuil");
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        switch (item.getItemId()){

            case Menu.FIRST:
                AlertDialog.Builder inscrire=new AlertDialog.Builder(this);
                inscrire.setTitle("INSCRIPTION");
                inscrire.setView(R.layout.inscrire_dialog);
                LayoutInflater inflater=LayoutInflater.from(this);
                View pompe=inflater.inflate(R.layout.inscrire_dialog,null);

                nom=(EditText) pompe.findViewById(R.id.txtNom);
                prenom=(EditText) pompe.findViewById(R.id.txtPrenom);
                age=(EditText) pompe.findViewById(R.id.txtAge);
                pays=(EditText) pompe.findViewById(R.id.txtPays);
                ville=(EditText) pompe.findViewById(R.id.txtVille);
                username=(EditText) pompe.findViewById(R.id.txtUsername);
                password=(EditText) pompe.findViewById(R.id.txtPassword);



                inscrire.setPositiveButton("Enregistrer", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {

                        try {
                            if (nom.getText().toString().trim().isEmpty()) {
                                Toast.makeText(getApplicationContext(), "Le champ Nom est vide", Toast.LENGTH_LONG).show();
                                return;
                            } else if (prenom.getText().toString().trim().isEmpty()) {
                                Toast.makeText(getApplicationContext(), "Le champ Prenom est vide", Toast.LENGTH_LONG).show();
                                return;
                            } else if (age.getText().toString().isEmpty()) {
                                Toast.makeText(getApplicationContext(), "Le champ Age est vide", Toast.LENGTH_LONG).show();
                                return;
                            } else if (pays.getText().toString().trim().isEmpty()) {
                                Toast.makeText(getApplicationContext(), "Le champ Pays est vide", Toast.LENGTH_LONG).show();
                                return;
                            } else if (ville.getText().toString().trim().isEmpty()) {
                                Toast.makeText(getApplicationContext(), "Le champ Ville est vide", Toast.LENGTH_LONG).show();
                                return;
                            } else if (username.getText().toString().trim().isEmpty()) {
                                Toast.makeText(getApplicationContext(), "Le champ Username est vide", Toast.LENGTH_LONG).show();
                                return;
                            } else if (password.getText().toString().trim().isEmpty()) {
                                Toast.makeText(getApplicationContext(), "Le champ Password est vide", Toast.LENGTH_LONG).show();
                                return;
                            }

                            if(!EnfantDB.lesEnfants.isEmpty()) {
                                for (Enfant petit : EnfantDB.lesEnfants) {
                                    if (username.getText().toString().equals(petit.getUsername())) {
                                        Toast.makeText(getApplicationContext(), "Desole le username existe deja", Toast.LENGTH_LONG).show();
                                        return;
                                    }
                                    if (password.getText().toString().equals(petit.getPassword())) {
                                        Toast.makeText(getApplicationContext(), "Desole le username existe deja", Toast.LENGTH_LONG).show();
                                        return;
                                    }
                                }
                            }


                                        int ageval=Integer.parseInt(age.getText().toString());
Enfant e=new Enfant(nom.getText().toString(),prenom.getText().toString(),ageval,pays.getText().toString(),ville.getText().toString(),username.getText().toString(),password.getText().toString());
                    EnfantDB.lesEnfants.add(e);
                            Toast.makeText(PageEnfant.this, "Enfant Ajoute", Toast.LENGTH_SHORT).show();

                        }catch(Exception e){
                            Toast.makeText(getApplicationContext(), e.getMessage(), Toast.LENGTH_LONG).show();

                        }
                    }




                });

                inscrire.setNegativeButton("Quitter", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();

                    }
                });

                inscrire.setView(pompe);
                inscrire.create().show();

                break;

            case Menu.FIRST + 1:
                AlertDialog.Builder seloger=new AlertDialog.Builder(this);
                seloger.setTitle("LOGIN");
                seloger.setView(R.layout.meloger);
                LayoutInflater inflater2=LayoutInflater.from(this);
                View pompe2=inflater2.inflate(R.layout.meloger,null);



                userConn=(EditText) pompe2.findViewById(R.id.txtUsernameConnect);
                passConn=(EditText) pompe2.findViewById(R.id.txtPasswordConnect);

           seloger.setPositiveButton("LOGIN", new DialogInterface.OnClickListener() {
               @Override
               public void onClick(DialogInterface dialogInterface, int i) {
                        boolean err=true;
                   for (Enfant pet:EnfantDB.lesEnfants){
                       if(userConn.getText().toString().equals(pet.getUsername())&& passConn.getText().toString().equals(pet.getPassword())){
                           Intent i2=new Intent(getApplicationContext(),MainActivity2.class); err=false;
                           i2.putExtra("key",userConn.getText().toString());
                           startActivity(i2);
                       }
                   }
                   if (err){
                       Toast.makeText(PageEnfant.this, "INCORRECT", Toast.LENGTH_SHORT).show();
                   }


               }
           });
                seloger.setView(pompe2);
                seloger.create().show();
                break;

            case Menu.FIRST+2:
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
        setContentView(R.layout.activity_page_enfant);


        this.pereenfant=(ImageView) findViewById(R.id.imgenfant);
        pereenfant.setImageResource(R.drawable.pereetenfant);





    }
}