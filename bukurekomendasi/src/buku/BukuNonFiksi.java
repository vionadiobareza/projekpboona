package buku;

import java.util.List;

public class BukuNonFiksi extends Buku {
    private String bidang;

    public BukuNonFiksi(String id, String judul, String penulis, List<String> genre,
                        double rating, int tahunTerbit, String sinopsis, String bidang) {
        super(id, judul, penulis, genre, rating, tahunTerbit, sinopsis);
        this.bidang = bidang;
    }

    public String getBidang() {
        return bidang;
    }


    @Override
    public String getJenis() {
        return "Buku Non-Fiksi - " + bidang;
    }

    @Override
    public String toString() {
        return super.toString() + " [Non-Fiksi: " + bidang + "]";
    }
}