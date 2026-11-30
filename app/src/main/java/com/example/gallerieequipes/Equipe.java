package com.example.gallerieequipes;

public class Equipe {
    public static final String NATIONALE = "Nationale";
    public static final String CLUB = "Club";

    private final String titre;        // abréviation : RCA, WAC...
    private final String description;  // nom complet
    private final int image;           // R.drawable.xxx
    private final String type;         // NATIONALE ou CLUB

    public Equipe(String titre, String description, int image, String type) {
        this.titre = titre;
        this.description = description;
        this.image = image;
        this.type = type;
    }

    public String getTitre() { return titre; }
    public String getDescription() { return description; }
    public int getImage() { return image; }
    public String getType() { return type; }
}