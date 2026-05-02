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

public class EnfantArrayAdapter extends ArrayAdapter<Enfant> {

    private Context ctx;
    private int layout;
    private ArrayList<Enfant> EnfArraylist;

    public EnfantArrayAdapter(@NonNull Context context, int resource, @NonNull List<Enfant> objects) {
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

        TextView nomE=(TextView) convertView.findViewById(R.id.txtNomE);
        TextView prenomE=(TextView) convertView.findViewById(R.id.txtPrenomE);



        nomE.setText("nom: "+e.getNom());
        prenomE.setText("Prenom: "+e.getPrenom());


        return convertView;
    }
}