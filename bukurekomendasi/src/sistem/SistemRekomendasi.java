package sistem;

import buku.*;
import user.User;
import java.util.*;

public class SistemRekomendasi {
    private List<Buku> daftarBuku;
    private List<User> daftarUser;

    public SistemRekomendasi() {
        this.daftarBuku = new ArrayList<>();
        this.daftarUser = new ArrayList<>();
        inisialisasiDataBuku();
    }

    private void inisialisasiDataBuku() {

        daftarBuku.add(new BukuFiksi("F001", "Harry Potter dan Batu Bertuah",
                "J.K. Rowling", Arrays.asList("Fantasi", "Petualangan", "Misteri"),
                4.8, 1997,
                "Petualangan Harry Potter di sekolah sihir Hogwarts.",
                "Fantasi"));

        daftarBuku.add(new BukuFiksi("F002", "Dilan 1990",
                "Pidi Baiq", Arrays.asList("Romantis", "Drama", "Remaja"),
                4.5, 2014,
                "Kisah cinta remaja di Bandung tahun 1990.",
                "Romantis"));

        daftarBuku.add(new BukuFiksi("F003", "Laskar Pelangi",
                "Andrea Hirata", Arrays.asList("Drama", "Pendidikan", "Inspirasi"),
                4.7, 2005,
                "Kisah inspiratif anak-anak miskin di Belitung yang berjuang untuk pendidikan.",
                "Drama"));

        daftarBuku.add(new BukuFiksi("F004", "Sherlock Holmes: A Study in Scarlet",
                "Arthur Conan Doyle", Arrays.asList("Misteri", "Detektif", "Klasik"),
                4.6, 1887,
                "Kasus pertama Sherlock Holmes dan Dr. Watson.",
                "Misteri"));

        daftarBuku.add(new BukuFiksi("F005", "The Hobbit",
                "J.R.R. Tolkien", Arrays.asList("Fantasi", "Petualangan", "Klasik"),
                4.9, 1937,
                "Petualangan Bilbo Baggins menuju Erebor.",
                "Fantasi Epic"));


        daftarBuku.add(new BukuNonFiksi("NF001", "Sapiens: Riwayat Singkat Umat Manusia",
                "Yuval Noah Harari", Arrays.asList("Sejarah", "Sains", "Filsafat"),
                4.6, 2011,
                "Sejarah evolusi manusia dari zaman batu hingga revolusi kognitif.",
                "Sejarah"));

        daftarBuku.add(new BukuNonFiksi("NF002", "Atomic Habits",
                "James Clear", Arrays.asList("Pengembangan Diri", "Psikologi", "Bisnis"),
                4.9, 2018,
                "Membangun kebiasaan baik dan menghilangkan kebiasaan buruk.",
                "Pengembangan Diri"));

        daftarBuku.add(new BukuNonFiksi("NF003", "Filosofi Teras",
                "Henry Manampiring", Arrays.asList("Filsafat", "Pengembangan Diri", "Stoikisme"),
                4.7, 2018,
                "Pengenalan filsafat Stoikisme untuk kehidupan modern.",
                "Filsafat"));

        daftarBuku.add(new BukuNonFiksi("NF004", "Bumi Manusia",
                "Pramoedya Ananta Toer", Arrays.asList("Sejarah", "Drama", "Sastra"),
                4.8, 1980,
                "Kisah perjuangan Minke melawan kolonialisme Belanda.",
                "Sejarah"));

        daftarBuku.add(new BukuNonFiksi("NF005", "The Power of Habit",
                "Charles Duhigg", Arrays.asList("Psikologi", "Pengembangan Diri", "Bisnis"),
                4.5, 2012,
                "Ilmu di balik kebiasaan dan bagaimana mengubahnya.",
                "Psikologi"));

        daftarBuku.add(new BukuNonFiksi("NF006", "Clean Code",
                "Robert C. Martin", Arrays.asList("Teknologi", "Programming", "Bisnis"),
                4.7, 2008,
                "Panduan menulis kode yang bersih dan mudah dipelihara.",
                "Teknologi"));


        daftarBuku.get(0).tambahBaca(); daftarBuku.get(0).tambahBaca(); // Harry Potter populer
        daftarBuku.get(5).tambahBaca(); // Sapiens
        daftarBuku.get(6).tambahBaca(); daftarBuku.get(6).tambahBaca(); // Atomic Habits populer
    }


    public List<Buku> filterBerdasarkanGenre(String genre) {
        List<Buku> hasil = new ArrayList<>();
        for (Buku buku : daftarBuku) {
            if (buku.memilikiGenre(genre)) {
                hasil.add(buku);
            }
        }

        hasil.sort(Comparator.comparing(Buku::getRating).reversed());
        return hasil;
    }


    public List<Buku> filterBerdasarkanPenulis(String penulis) {
        List<Buku> hasil = new ArrayList<>();
        penulis = penulis.toLowerCase();

        for (Buku buku : daftarBuku) {
            if (buku.getPenulis().toLowerCase().contains(penulis)) {
                hasil.add(buku);
            }
        }
        return hasil;
    }


    public List<Buku> filterBerdasarkanRating(double minRating) {
        List<Buku> hasil = new ArrayList<>();
        for (Buku buku : daftarBuku) {
            if (buku.getRating() >= minRating) {
                hasil.add(buku);
            }
        }

        hasil.sort(Comparator.comparing(Buku::getRating).reversed());
        return hasil;
    }


    public List<Buku> filterBerdasarkanTahun(int tahunMulai, int tahunAkhir) {
        List<Buku> hasil = new ArrayList<>();
        for (Buku buku : daftarBuku) {
            if (buku.getTahunTerbit() >= tahunMulai && buku.getTahunTerbit() <= tahunAkhir) {
                hasil.add(buku);
            }
        }
        // Urutkan berdasarkan tahun terbaru
        hasil.sort(Comparator.comparing(Buku::getTahunTerbit).reversed());
        return hasil;
    }


    public List<Buku> getBukuTerpopuler(int jumlah) {
        List<Buku> semuaBuku = new ArrayList<>(daftarBuku);

        semuaBuku.sort(Comparator.comparing(Buku::getJumlahBaca).reversed());

        return semuaBuku.subList(0, Math.min(jumlah, semuaBuku.size()));
    }


    public List<Buku> rekomendasiPersonal(User user, double minRating) {
        List<Buku> hasil = new ArrayList<>();

        for (Buku buku : daftarBuku) {
            boolean cocokGenre = false;
            boolean cocokPenulis = false;


            for (String genre : user.getGenreFavorit()) {
                if (buku.memilikiGenre(genre)) {
                    cocokGenre = true;
                    break;
                }
            }

            // Cek penulis favorit
            for (String penulis : user.getPenulisFavorit()) {
                if (buku.getPenulis().equalsIgnoreCase(penulis)) {
                    cocokPenulis = true;
                    break;
                }
            }

            // Cek rating minimum
            boolean cocokRating = buku.getRating() >= minRating;


            if ((cocokGenre || cocokPenulis) && cocokRating) {
                hasil.add(buku);
            }
        }


        hasil.sort(Comparator
                .comparing(Buku::getRating).reversed()
                .thenComparing(Buku::getJumlahBaca).reversed());

        return hasil;
    }


    public List<Buku> cariBuku(String keyword) {
        List<Buku> hasil = new ArrayList<>();
        keyword = keyword.toLowerCase();

        for (Buku buku : daftarBuku) {
            if (buku.getJudul().toLowerCase().contains(keyword) ||
                    buku.getPenulis().toLowerCase().contains(keyword) ||
                    buku.getSinopsis().toLowerCase().contains(keyword)) {
                hasil.add(buku);
            }
        }
        return hasil;
    }


    public List<Buku> getDaftarBuku() {
        return new ArrayList<>(daftarBuku);
    }


    public void daftarkanUser(User user) {
        if (!daftarUser.contains(user)) {
            daftarUser.add(user);
        }
    }
}