package buku;

import java.util.List;

public abstract class Buku {

    private String id;
    private String judul;
    private String penulis;
    private List<String> genre;
    private double rating;
    private int tahunTerbit;
    private int jumlahBaca;
    private String sinopsis;


    public Buku(String id, String judul, String penulis, List<String> genre,
                double rating, int tahunTerbit, String sinopsis) {
        this.id = id;
        this.judul = judul;
        this.penulis = penulis;
        this.genre = genre;
        this.rating = rating;
        this.tahunTerbit = tahunTerbit;
        this.jumlahBaca = 0;
        this.sinopsis = sinopsis;
    }

    // Getter methods (Enkapsulasi)
    public String getId() { return id; }
    public String getJudul() { return judul; }
    public String getPenulis() { return penulis; }
    public List<String> getGenre() { return genre; }
    public double getRating() { return rating; }
    public int getTahunTerbit() { return tahunTerbit; }
    public int getJumlahBaca() { return jumlahBaca; }
    public String getSinopsis() { return sinopsis; }

    // Setter methods
    public void tambahBaca() {
        this.jumlahBaca++;
    }

    public void setRating(double rating) {
        if (rating >= 0.0 && rating <= 5.0) {
            this.rating = rating;
        }
    }

    public void setSinopsis(String sinopsis) {
        this.sinopsis = sinopsis;
    }

    // Method untuk cek apakah buku memiliki genre tertentu
    public boolean memilikiGenre(String genreCari) {
        return genre.contains(genreCari);
    }


    public abstract String getJenis();


    public String getInfoSingkat() {
        return judul + " oleh " + penulis + " (" + tahunTerbit + ")";
    }

    @Override
    public String toString() {
        return judul + " - " + penulis + " ⭐" + rating;
    }
}