package com.example.gallerieequipes;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.List;

public class EquipeAdapter extends ArrayAdapter<Equipe> {

    public EquipeAdapter(Context context, List<Equipe> equipes) {
        super(context, 0, equipes);
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_equipe, parent, false);
        }

        Equipe e = getItem(position);

        ImageView image = convertView.findViewById(R.id.imageEquipe);
        TextView titre = convertView.findViewById(R.id.textTitre);
        TextView description = convertView.findViewById(R.id.textDescription);
        TextView type = convertView.findViewById(R.id.textType);

        image.setImageResource(e.getImage());
        titre.setText(e.getTitre());
        description.setText(e.getDescription());
        type.setText(e.getType());

        return convertView;
    }
}