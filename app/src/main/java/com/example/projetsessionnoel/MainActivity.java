package com.example.projetsessionnoel;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
private ImageView pere;
private Button actEnf;
private Button actPere;
private Context ctx;
private EditText userConn,passConn;
private boolean erro=true;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
this.ctx=this;
        this.pere=(ImageView) findViewById(R.id.img);
        pere.setImageResource(R.drawable.papa);

        this.actEnf=(Button) findViewById(R.id.btnEnf);
        actEnf.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(ctx, PageEnfant.class);
                startActivity(i);
            }
        });


        this.actPere=(Button) findViewById(R.id.btnPere);
        actPere.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                AlertDialog.Builder seloger=new AlertDialog.Builder(ctx);
                seloger.setTitle("LOGIN");
                seloger.setView(R.layout.loginadmin);
                LayoutInflater inflater2=LayoutInflater.from(ctx);
                View pompe2=inflater2.inflate(R.layout.loginadmin,null);



                userConn=(EditText) pompe2.findViewById(R.id.txtAdminUsername);
                passConn=(EditText) pompe2.findViewById(R.id.txtAdminPassword);

                seloger.setPositiveButton("LOGIN", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        boolean err=true;

                            if(userConn.getText().toString().equals("papa")&& passConn.getText().toString().equals("noel")){
                                Intent i2=new Intent(getApplicationContext(), PagePereNoel.class); erro=false;
                                startActivity(i2);
                            }

                        if (erro){
                            Toast.makeText(ctx, "INCORRECT", Toast.LENGTH_LONG).show();
                        }


                    }
                });
                seloger.setView(pompe2);
                seloger.create().show();



            }
        });


    }
}