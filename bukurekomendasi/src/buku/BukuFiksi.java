package buku;

import java.util.List;

public class BukuFiksi extends Buku {
    private String subgenre;

    public BukuFiksi(String id, String judul, String penulis, List<String> genre,
                     double rating, int tahunTerbit, String sinopsis, String subgenre) {
        super(id, judul, penulis, genre, rating, tahunTerbit, sinopsis);
        this.subgenre = subgenre;
    }

    public String getSubgenre() {
        return subgenre;
    }


    @Override
    public String getJenis() {
        return "Buku Fiksi - " + subgenre;
    }

    @Override
    public String toString() {
        return super.toString() + " [Fiksi: " + subgenre + "]";
    }
}