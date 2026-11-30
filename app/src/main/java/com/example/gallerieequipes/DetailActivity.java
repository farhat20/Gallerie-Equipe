package com.example.gallerieequipes;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_detail);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root), (v, insets) -> {
            Insets s = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(s.left, s.top, s.right, s.bottom);
            return insets;
        });

        // Récupérer les données envoyées par l'Intent
        ((ImageView) findViewById(R.id.imageDetail))
                .setImageResource(getIntent().getIntExtra("image", 0));
        ((TextView) findViewById(R.id.textTitreDetail))
                .setText(getIntent().getStringExtra("titre"));
        ((TextView) findViewById(R.id.textDescriptionDetail))
                .setText(getIntent().getStringExtra("description"));

        ((TextView) findViewById(R.id.valType)).setText(getIntent().getStringExtra("type"));
        ((TextView) findViewById(R.id.valFondation)).setText(getIntent().getStringExtra("fondation"));
        ((TextView) findViewById(R.id.valVille)).setText(getIntent().getStringExtra("ville"));
        ((TextView) findViewById(R.id.valStade)).setText(getIntent().getStringExtra("stade"));
        ((TextView) findViewById(R.id.valSurnom)).setText(getIntent().getStringExtra("surnom"));
        ((TextView) findViewById(R.id.valCouleurs)).setText(getIntent().getStringExtra("couleurs"));

        findViewById(R.id.btnRetour).setOnClickListener(v -> finish());
    }
}