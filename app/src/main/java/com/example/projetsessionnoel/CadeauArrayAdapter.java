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

public class CadeauArrayAdapter extends ArrayAdapter<Cadeaux> {

    private Context ctx;
    private int layout;
    private ArrayList<Cadeaux> cadArraylist;

    public CadeauArrayAdapter(@NonNull Context context, int resource, @NonNull List<Cadeaux> objects) {
        super(context, resource, objects);
        this.ctx = context;
        this.layout = resource;
        this.cadArraylist = new ArrayList<Cadeaux>();
        this.cadArraylist=(ArrayList<Cadeaux>) objects;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {


        Cadeaux e = cadArraylist.get(position);

        LayoutInflater inflater = LayoutInflater.from(ctx);
        convertView = inflater.inflate(layout, parent, false);


        TextView user=(TextView) convertView.findViewById(R.id.lstUser);
        TextView type=(TextView) convertView.findViewById(R.id.lstType);
        TextView nom=(TextView) convertView.findViewById(R.id.lstNom);
        TextView desc=(TextView) convertView.findViewById(R.id.lstDesc);
        TextView prix=(TextView) convertView.findViewById(R.id.lstPrix);

user.setText(e.getUser());
type.setText("Type: "+e.getType());
nom.setText("nom: "+e.getNom());
desc.setText("desc: "+e.getDesc());
prix.setText(String.valueOf(e.getPrix())+" $");


        return convertView;
    }
}
