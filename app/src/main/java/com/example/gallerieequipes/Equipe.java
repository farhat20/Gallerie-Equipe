package com.example.gallerieequipes;

public class Equipe {
    public static final String NATIONALE = "Nationale";
    public static final String CLUB = "Club";

    private final String titre;        // abréviation
    private final String description;  // nom complet
    private final int image;
    private final String type;
    private final String fondation;
    private final String ville;
    private final String stade;
    private final String surnom;
    private final String couleurs;

    public Equipe(String titre, String description, int image, String type,
                  String fondation, String ville, String stade,
                  String surnom, String couleurs) {
        this.titre = titre;
        this.description = description;
        this.image = image;
        this.type = type;
        this.fondation = fondation;
        this.ville = ville;
        this.stade = stade;
        this.surnom = surnom;
        this.couleurs = couleurs;
    }

    public String getTitre() { return titre; }
    public String getDescription() { return description; }
    public int getImage() { return image; }
    public String getType() { return type; }
    public String getFondation() { return fondation; }
    public String getVille() { return ville; }
    public String getStade() { return stade; }
    public String getSurnom() { return surnom; }
    public String getCouleurs() { return couleurs; }
}