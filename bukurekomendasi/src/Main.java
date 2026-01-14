import buku.*;
import user.User;
import sistem.SistemRekomendasi;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SistemRekomendasi sistem = new SistemRekomendasi();

        System.out.println("╔═══════════════════════════════════════╗");
        System.out.println("║      SISTEM REKOMENDASI BUKU         ║");
        System.out.println("╚═══════════════════════════════════════╝\n");

        // Input data user
        System.out.println("📋 MASUKKAN DATA DIRI");
        System.out.println("────────────────────");
        System.out.print("Nama: ");
        String nama = scanner.nextLine();
        System.out.print("Umur: ");
        int umur = scanner.nextInt();
        scanner.nextLine(); // Clear buffer

        User user = new User(nama, umur);

        // Menampilkan menu filter
        boolean lanjut = true;
        while (lanjut) {
            System.out.println("\n🎯 PILIH FILTER REKOMENDASI:");
            System.out.println("────────────────────────────");
            System.out.println("1. Berdasarkan Genre");
            System.out.println("2. Berdasarkan Penulis");
            System.out.println("3. Berdasarkan Rating Tertinggi");
            System.out.println("4. Buku Terpopuler");
            System.out.println("5. Buku Terbaru (Tahun Terbit)");
            System.out.println("6. Rekomendasi Personal");
            System.out.println("7. Keluar");
            System.out.print("Pilihan Anda (1-7): ");

            int pilihan = scanner.nextInt();
            scanner.nextLine(); // Clear buffer

            switch (pilihan) {
                case 1:
                    filterBerdasarkanGenre(scanner, sistem, user);
                    break;
                case 2:
                    filterBerdasarkanPenulis(scanner, sistem);
                    break;
                case 3:
                    filterBerdasarkanRating(sistem);
                    break;
                case 4:
                    filterBerdasarkanPopularitas(sistem);
                    break;
                case 5:
                    filterBerdasarkanTahunTerbit(scanner, sistem);
                    break;
                case 6:
                    rekomendasiPersonal(scanner, sistem, user);
                    break;
                case 7:
                    lanjut = false;
                    System.out.println("\n👋 Terima kasih telah menggunakan sistem!");
                    break;
                default:
                    System.out.println("❌ Pilihan tidak valid!");
            }
        }

        scanner.close();
    }

    // Method untuk filter berdasarkan genre
    private static void filterBerdasarkanGenre(Scanner scanner, SistemRekomendasi sistem, User user) {
        System.out.println("\n📚 GENRE YANG TERSEDIA:");
        String[] genres = {"Fantasi", "Romantis", "Drama", "Sejarah",
                "Sains", "Pengembangan Diri", "Misteri", "Teknologi"};

        for (int i = 0; i < genres.length; i++) {
            System.out.println((i + 1) + ". " + genres[i]);
        }

        System.out.print("\nPilih nomor genre: ");
        int pilihan = scanner.nextInt();
        scanner.nextLine();

        if (pilihan >= 1 && pilihan <= genres.length) {
            String genrePilihan = genres[pilihan - 1];
            user.tambahGenreFavorit(genrePilihan);

            List<Buku> rekomendasi = sistem.filterBerdasarkanGenre(genrePilihan);
            tampilkanRekomendasi(rekomendasi, "Genre: " + genrePilihan);
        }
    }

    // Method untuk filter berdasarkan penulis
    private static void filterBerdasarkanPenulis(Scanner scanner, SistemRekomendasi sistem) {
        System.out.print("\n🔍 Cari berdasarkan nama penulis: ");
        String penulis = scanner.nextLine();

        List<Buku> rekomendasi = sistem.filterBerdasarkanPenulis(penulis);
        tampilkanRekomendasi(rekomendasi, "Penulis: " + penulis);
    }

    // Method untuk filter berdasarkan rating
    private static void filterBerdasarkanRating(SistemRekomendasi sistem) {
        System.out.println("\n⭐ BUKU DENGAN RATING TERTINGGI:");
        List<Buku> rekomendasi = sistem.filterBerdasarkanRating(4.0);
        tampilkanRekomendasi(rekomendasi, "Rating ≥ 4.0");
    }

    // Method untuk filter berdasarkan popularitas
    private static void filterBerdasarkanPopularitas(SistemRekomendasi sistem) {
        System.out.println("\n🔥 BUKU TERPOPULER:");
        List<Buku> rekomendasi = sistem.getBukuTerpopuler(5);
        tampilkanRekomendasi(rekomendasi, "Buku Terpopuler");
    }

    // Method untuk filter berdasarkan tahun terbit
    private static void filterBerdasarkanTahunTerbit(Scanner scanner, SistemRekomendasi sistem) {
        System.out.println("\n📅 FILTER BERDASARKAN TAHUN TERBIT");
        System.out.println("1. Buku Terbaru (≥ 2020)");
        System.out.println("2. Buku Klasik (< 2000)");
        System.out.println("3. Cari tahun spesifik");
        System.out.print("Pilihan: ");

        int pilihan = scanner.nextInt();
        scanner.nextLine();

        List<Buku> rekomendasi;
        switch (pilihan) {
            case 1:
                rekomendasi = sistem.filterBerdasarkanTahun(2020, 2024);
                tampilkanRekomendasi(rekomendasi, "Buku Terbaru (2020-2024)");
                break;
            case 2:
                rekomendasi = sistem.filterBerdasarkanTahun(1900, 1999);
                tampilkanRekomendasi(rekomendasi, "Buku Klasik (< 2000)");
                break;
            case 3:
                System.out.print("Masukkan tahun mulai: ");
                int tahunMulai = scanner.nextInt();
                System.out.print("Masukkan tahun akhir: ");
                int tahunAkhir = scanner.nextInt();
                scanner.nextLine();

                rekomendasi = sistem.filterBerdasarkanTahun(tahunMulai, tahunAkhir);
                tampilkanRekomendasi(rekomendasi, "Tahun " + tahunMulai + "-" + tahunAkhir);
                break;
        }
    }

    // Method untuk rekomendasi personal
    private static void rekomendasiPersonal(Scanner scanner, SistemRekomendasi sistem, User user) {
        System.out.println("\n✨ REKOMENDASI PERSONAL UNTUK " + user.getNama());
        System.out.print("Masukkan genre favorit (pisahkan koma): ");
        String input = scanner.nextLine();
        String[] genreList = input.split(",");

        for (String genre : genreList) {
            user.tambahGenreFavorit(genre.trim());
        }

        System.out.print("Minimum rating yang diinginkan (0-5): ");
        double minRating = scanner.nextDouble();
        scanner.nextLine();

        List<Buku> rekomendasi = sistem.rekomendasiPersonal(user, minRating);
        tampilkanRekomendasi(rekomendasi, "Rekomendasi Personal");
    }

    // Method untuk menampilkan rekomendasi
    private static void tampilkanRekomendasi(List<Buku> rekomendasi, String judul) {
        System.out.println("\n══════════════════════════════════════════════════");
        System.out.println("           " + judul.toUpperCase());
        System.out.println("══════════════════════════════════════════════════");

        if (rekomendasi.isEmpty()) {
            System.out.println("❌ Tidak ada buku yang sesuai dengan filter.");
        } else {
            for (int i = 0; i < rekomendasi.size(); i++) {
                Buku buku = rekomendasi.get(i);
                System.out.println("\n📖 " + (i + 1) + ". " + buku.getJudul().toUpperCase());
                System.out.println("   Penulis     : " + buku.getPenulis());
                System.out.println("   Genre       : " + String.join(", ", buku.getGenre()));
                System.out.println("   Tahun Terbit: " + buku.getTahunTerbit());
                System.out.println("   Rating      : " + "⭐".repeat((int) buku.getRating()) +
                        " (" + buku.getRating() + "/5)");
                System.out.println("   Popularitas : " + buku.getJumlahBaca() + "x dibaca");
                System.out.println("   Jenis       : " + buku.getJenis());
                System.out.println("   Sinopsis    : " + buku.getSinopsis());
            }
        }
        System.out.println("\n══════════════════════════════════════════════════");
    }
}