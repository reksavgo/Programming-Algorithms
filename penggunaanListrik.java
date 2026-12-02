public class penggunaanListrik {


    public static void tampilkanData(int[][] data) {
        System.out.println("=== DATA PENGGUNAAN LISTRIK (kWh) ===");
        System.out.println("\t\tMinggu 1\tMinggu 2\tMinggu 3\tMinggu 4");
        for (int i = 0; i < data.length; i++) {
            System.out.print("Ruangan " + (i + 1) + "\t");
            for (int j = 0; j < data[i].length; j++) {
                System.out.print(data[i][j] + "\t\t");
            }
            System.out.println();
        }
    }

    public static int hitungTotalRuangan(int[] dataRuangan) {
        int total = 0;
        for (int j = 0; j < dataRuangan.length; j++) {
            total += dataRuangan[j];
        }
        return total;
    }

    public static int cariNilaiTertinggi(int[][] data) {
        int tertinggi = data[0][0];
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                if (data[i][j] > tertinggi) {
                    tertinggi = data[i][j];
                }
            }
        }
        return tertinggi;
    }

    public static int cariNilaiTerendah(int[][] data) {
        int terendah = data[0][0];
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                if (data[i][j] < terendah) {
                    terendah = data[i][j];
                }
            }
        }
        return terendah;
    }

    public static void main(String[] args) {
        int[][] listrik = {
            {120, 130, 115, 140},
            {100, 110, 105, 125},
            {150, 145, 160, 155}
        };

        tampilkanData(listrik);

        System.out.println("\n=== REKAP PER RUANGAN ===");
        int totalTerbesar = 0;
        int ruanganTerbesar = 0;

        for (int i = 0; i < listrik.length; i++) {
            int total = hitungTotalRuangan(listrik[i]);
            double rataRata = (double) total / listrik[i].length;

            System.out.printf("Ruangan %d -> Total: %d kWh | Rata-rata: %.2f kWh%n",
                    (i + 1), total, rataRata);

            if (total > totalTerbesar) {
                totalTerbesar = total;
                ruanganTerbesar = i + 1;
            }
        }

        int tertinggi = cariNilaiTertinggi(listrik);
        int terendah = cariNilaiTerendah(listrik);

        System.out.println("\n=== RINGKASAN KESELURUHAN ===");
        System.out.println("Penggunaan listrik tertinggi         : " + tertinggi + " kWh");
        System.out.println("Penggunaan listrik terendah          : " + terendah + " kWh");
        System.out.println("Ruangan dengan penggunaan terbesar   : Ruangan " + ruanganTerbesar + " (" + totalTerbesar + " kWh)");
    }
}
