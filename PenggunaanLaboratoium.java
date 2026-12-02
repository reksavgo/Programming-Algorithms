public class PenggunaanLaboratoium {
    public static void main(String[] args) {
        int[][] penggunaan = {
            {2, 3, 1},
            {4, 2, 3},
            {1, 5, 2}
        };

        int totalSeluruh = 0;
        int penggunaanTerbanyak = 0;
        int labTerbanyak = 0;

        
        System.out.println("=== DATA PENGGUNAAN LABORATORIUM ===");
        System.out.println("\tHari 1\tHari 2\tHari 3");
        for (int i = 0; i < penggunaan.length; i++) {
            System.out.print("Lab " + (i + 1) + "\t");
            for (int j = 0; j < penggunaan[i].length; j++) {
                System.out.print(penggunaan[i][j] + "\t");
            }
            System.out.println();
        }

        
        System.out.println("\n=== TOTAL PENGGUNAAN PER LABORATORIUM ===");
        for (int i = 0; i < penggunaan.length; i++) {
            int totalPerLab = 0;
            for (int j = 0; j < penggunaan[i].length; j++) {
                totalPerLab += penggunaan[i][j];
            }
            
            System.out.println("Total penggunaan Lab " + (i + 1) + " : " + totalPerLab);
            
            
            totalSeluruh += totalPerLab;
            
        
            if (totalPerLab > penggunaanTerbanyak) {
                penggunaanTerbanyak = totalPerLab;
                labTerbanyak = i + 1;
            }
        }

        System.out.println("\n=== RINGKASAN ===");
        System.out.println("Total penggunaan seluruh laboratorium : " + totalSeluruh);
        System.out.println("Laboratorium dengan penggunaan terbanyak : Lab " + labTerbanyak + " (" + penggunaanTerbanyak + " kali)");
    }
}
