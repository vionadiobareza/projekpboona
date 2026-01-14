package user;

import buku.Buku;
import java.util.ArrayList;
import java.util.List;

public class User {
    private String nama;
    private int umur;
    private List<Buku> riwayatBaca;
    private List<String> genreFavorit;
    private List<String> penulisFavorit;

    public User(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
        this.riwayatBaca = new ArrayList<>();
        this.genreFavorit = new ArrayList<>();
        this.penulisFavorit = new ArrayList<>();
    }


    public String getNama() { return nama; }
    public int getUmur() { return umur; }
    public List<Buku> getRiwayatBaca() { return new ArrayList<>(riwayatBaca); }
    public List<String> getGenreFavorit() { return new ArrayList<>(genreFavorit); }
    public List<String> getPenulisFavorit() { return new ArrayList<>(penulisFavorit); }


    public void tambahRiwayatBaca(Buku buku) {
        if (!riwayatBaca.contains(buku)) {
            riwayatBaca.add(buku);
            buku.tambahBaca();


            for (String genre : buku.getGenre()) {
                tambahGenreFavorit(genre);
            }
            tambahPenulisFavorit(buku.getPenulis());
        }
    }

    public void tambahGenreFavorit(String genre) {
        if (!genreFavorit.contains(genre)) {
            genreFavorit.add(genre);
        }
    }

    public void tambahPenulisFavorit(String penulis) {
        if (!penulisFavorit.contains(penulis)) {
            penulisFavorit.add(penulis);
        }
    }

    public void hapusGenreFavorit(String genre) {
        genreFavorit.remove(genre);
    }

    public void hapusPenulisFavorit(String penulis) {
        penulisFavorit.remove(penulis);
    }


    public String getPreferensiUsia() {
        if (umur < 13) return "Anak-anak";
        else if (umur < 18) return "Remaja";
        else if (umur < 25) return "Dewasa Muda";
        else if (umur < 40) return "Dewasa";
        else return "Semua Umur";
    }

    @Override
    public String toString() {
        return nama + " (" + umur + " tahun) - " + getPreferensiUsia();
    }
}