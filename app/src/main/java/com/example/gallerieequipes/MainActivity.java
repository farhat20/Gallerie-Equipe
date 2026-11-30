package com.example.gallerieequipes;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private final List<Equipe> toutesLesEquipes = new ArrayList<>();
    private final List<Equipe> equipesAffichees = new ArrayList<>();
    private EquipeAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root), (v, insets) -> {
            Insets s = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(s.left, s.top, s.right, s.bottom);
            return insets;
        });

        // Données
        toutesLesEquipes.add(new Equipe("MAR", "Équipe nationale du Maroc", R.drawable.maroc, Equipe.NATIONALE,
                "1955", "Rabat", "Stade Prince Moulay Abdellah", "Lions de l'Atlas", "Rouge et vert"));
        toutesLesEquipes.add(new Equipe("SEN", "Équipe nationale du Sénégal", R.drawable.senegal, Equipe.NATIONALE,
                "1960", "Dakar", "Stade Abdoulaye Wade", "Lions de la Teranga", "Vert, jaune, rouge"));
        toutesLesEquipes.add(new Equipe("EGY", "Équipe nationale d'Égypte", R.drawable.egypte, Equipe.NATIONALE,
                "1921", "Le Caire", "Stade international du Caire", "Les Pharaons", "Rouge, blanc, noir"));
        toutesLesEquipes.add(new Equipe("RCA", "Raja Club Athletic", R.drawable.raja, Equipe.CLUB,
                "1949", "Casablanca", "Stade Mohammed V", "Les Aigles Verts", "Vert et blanc"));
        toutesLesEquipes.add(new Equipe("WAC", "Wydad Athletic Club", R.drawable.wydad, Equipe.CLUB,
                "1937", "Casablanca", "Stade Mohammed V", "Les Rouges", "Rouge et blanc"));
        toutesLesEquipes.add(new Equipe("FAR", "Association Sportive des Forces Armées Royales", R.drawable.far, Equipe.CLUB,
                "1958", "Rabat", "Stade Prince Moulay Abdellah", "Les Militaires", "Jaune et noir"));
        toutesLesEquipes.add(new Equipe("RSB", "Renaissance Sportive de Berkane", R.drawable.berkane, Equipe.CLUB,
                "1938", "Berkane", "Stade Municipal de Berkane", "Les Orange", "Orange et blanc"));
        equipesAffichees.addAll(toutesLesEquipes);

        // ListView + adaptateur (chaque ligne = CardView)
        ListView listView = findViewById(R.id.listEquipes);
        adapter = new EquipeAdapter(this, equipesAffichees);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Equipe e = equipesAffichees.get(position);

            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra("titre", e.getTitre());
            intent.putExtra("description", e.getDescription());
            intent.putExtra("image", e.getImage());
            intent.putExtra("type", e.getType());
            intent.putExtra("fondation", e.getFondation());
            intent.putExtra("ville", e.getVille());
            intent.putExtra("stade", e.getStade());
            intent.putExtra("surnom", e.getSurnom());
            intent.putExtra("couleurs", e.getCouleurs());
            startActivity(intent);
        });

        // Boutons de filtre
        Button btnTous = findViewById(R.id.btnTous);
        Button btnNationales = findViewById(R.id.btnNationales);
        Button btnClubs = findViewById(R.id.btnClubs);

        btnTous.setOnClickListener(v -> filtrer(null));
        btnNationales.setOnClickListener(v -> filtrer(Equipe.NATIONALE));
        btnClubs.setOnClickListener(v -> filtrer(Equipe.CLUB));
    }

    // type == null -> toutes les équipes
    private void filtrer(String type) {
        equipesAffichees.clear();
        for (Equipe e : toutesLesEquipes) {
            if (type == null || e.getType().equals(type)) {
                equipesAffichees.add(e);
            }
        }
        adapter.notifyDataSetChanged();
    }
}