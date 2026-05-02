package com.example.projetsessionnoel;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

public class RechercheparnomArrayAdapter extends ArrayAdapter<Enfant> {
    private Context ctx;
    private int layout;
    private ArrayList<Enfant> EnfArraylist;

    public RechercheparnomArrayAdapter(@NonNull Context context, int resource, @NonNull List<Enfant> objects) {
        super(context, resource, objects);
        this.ctx = context;
        this.layout = resource;
        this.EnfArraylist = new ArrayList<Enfant>();
        this.EnfArraylist=(ArrayList<Enfant>) objects;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {


        Enfant e = EnfArraylist.get(position);

        LayoutInflater inflater = LayoutInflater.from(ctx);
        convertView = inflater.inflate(layout, parent, false);

        TextView nomEarray=(TextView) convertView.findViewById(R.id.txtNomEarray);
        TextView prenomEarray=(TextView) convertView.findViewById(R.id.txtPrenomEarray);
        TextView ageEarray=(TextView) convertView.findViewById(R.id.txtAgeEarray);
        TextView paysEarray=(TextView) convertView.findViewById(R.id.txtPaysEarray);
        TextView villeEarray=(TextView) convertView.findViewById(R.id.txtVilleEarray);
        TextView userEarray=(TextView) convertView.findViewById(R.id.txtUserEarray);


        nomEarray.setText("nom: "+e.getNom());
        prenomEarray.setText("Prenom: "+e.getPrenom());
        ageEarray.setText("Age: "+e.getAge());
        paysEarray.setText("Pays: "+e.getPays());
        villeEarray.setText("Ville: "+e.getVille());
        userEarray.setText("User: "+e.getUsername());

        return convertView;
    }
}
