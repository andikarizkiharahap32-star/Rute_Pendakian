import java.util.Scanner;

public class pendakian {
    
    // Peta pendakian dari bawah ke atas (baris 0 = P1, baris terakhir = Puncak)
    // Array 2D: [baris][kolom], 0 = jalur hijau, 1 = jurang
    // Berdasarkan gambar: P1 di paling bawah, puncak di paling atas
    private static int[][] peta = {
        // Kolom: 0  1  2  3  4  5  6  7
        {0, 0, 0, 1, 1, 0, 0, 0},  // Baris 0: P1
        {1, 1, 0, 1, 1, 0, 1, 0},  // Baris 1: P2
        {0, 0, 0, 0, 1, 0, 1, 0},  // Baris 2: P3
        {0, 1, 1, 0, 1, 0, 1, 0},  // Baris 3: P4
        {0, 0, 0, 0, 0, 0, 1, 0},  // Baris 4: Pos Watu Rejeng
        {1, 1, 0, 1, 0, 1, 0, 0},  // Baris 5: Pos Ranu Kumbolo
        {0, 0, 0, 1, 1, 1, 0, 1},  // Baris 6: Pos Kalimati
        {0, 1, 0, 1, 0, 1, 0, 0},  // Baris 7: Tanjakan Cinta
        {0, 0, 0, 0, 0, 0, 0, 0},  // Baris 8: TC
        {0, 1, 1, 0, 1, 0, 1, 0},  // Baris 9: Pos 3
        {1, 0, 0, 0, 1, 0, 1, 0},  // Baris 10: Pos 4
        {0, 0, 0, 0, 0, 0, 0, 0}   // Baris 11: Puncak Mahameru
    };
    
    // Posisi puncak Mahameru (baris 11, kolom 4)
    private static final int PUNCAK_X = 11;
    private static final int PUNCAK_Y = 4;
    
    // Posisi pos-pos istirahat yang tersedia
    private static int[][] posIstirahat = {
        {2, 0},   // P3
        {4, 3},   // Pos Watu Rejeng
        {6, 2},   // Pos Kalimati
        {8, 3},   // TC
        {10, 1}   // Pos 4
    };
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("==================================");
        System.out.println("   PENDAKIAN GUNUNG SEMERU");
        System.out.println("==================================");
        System.out.print("Masukkan jumlah tenaga awal: ");
        int tenaga = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Masukkan jalur pendakian (L/R/U/D): ");
        String jalur = scanner.nextLine().toUpperCase();
        
        System.out.println("\n--- Memproses pendakian ---");
        prosesPendakian(tenaga, jalur);
        
        scanner.close();
    }
    
    public static void prosesPendakian(int tenagaAwal, String jalur) {
        int x = 0;  // posisi baris (mulai dari P1)
        int y = 0;  // posisi kolom
        int tenaga = tenagaAwal;
        boolean sampaiPuncak = false;
        boolean istirahatSalah = false;
        boolean masukJurang = false;
        int langkahKe = 0;
        
        System.out.println("Mulai dari P1 (0,0) dengan tenaga " + tenaga);
        
        for (int i = 0; i < jalur.length(); i++) {
            char langkah = jalur.charAt(i);
            langkahKe = i + 1;
            
            System.out.print("Langkah " + langkahKe + ": " + langkah + " ");
            
            // Cek apakah istirahat
            if (langkah == 'I') {
                boolean diPosIstirahat = false;
                String namaPos = "";
                
                for (int j = 0; j < posIstirahat.length; j++) {
                    if (x == posIstirahat[j][0] && y == posIstirahat[j][1]) {
                        diPosIstirahat = true;
                        switch(j) {
                            case 0: namaPos = "P3"; break;
                            case 1: namaPos = "Pos Watu Rejeng"; break;
                            case 2: namaPos = "Pos Kalimati"; break;
                            case 3: namaPos = "TC"; break;
                            case 4: namaPos = "Pos 4"; break;
                        }
                        break;
                    }
                }
                
                if (diPosIstirahat) {
                    tenaga += 10;
                    System.out.println("Istirahat di " + namaPos + " (+10 energi)");
                    System.out.println("  Tenaga sekarang: " + tenaga);
                } else {
                    istirahatSalah = true;
                    System.out.println("Istirahat di luar pos yang tersedia!");
                    break;
                }
                continue;
            }
            
            // Simpan posisi sebelumnya untuk tracking
            int prevX = x;
            int prevY = y;
            
            // Gerakkan sesuai arah
            switch (langkah) {
                case 'L': 
                    y--; 
                    System.out.print("ke kiri -> ");
                    break;
                case 'R': 
                    y++; 
                    System.out.print("ke kanan -> ");
                    break;
                case 'U': 
                    x--; 
                    System.out.print("ke atas -> ");
                    break;
                case 'D': 
                    x++; 
                    System.out.print("ke bawah -> ");
                    break;
                default:
                    System.out.println("Arah tidak valid! Gunakan L/R/U/D");
                    return;
            }
            
            System.out.println("posisi (" + x + "," + y + ")");
            
            // Cek apakah keluar dari peta
            if (x < 0 || x >= peta.length || y < 0 || y >= peta[0].length) {
                masukJurang = true;
                System.out.println("  >> Keluar dari jalur pendakian!");
                break;
            }
            
            // Cek apakah jalur hijau (boleh dilalui)
            if (peta[x][y] == 1) {
                masukJurang = true;
                System.out.println("  >> Masuk ke jurang/blank!");
                break;
            }
            
            // Kurangi tenaga
            tenaga--;
            System.out.println("  Tenaga berkurang 1 -> sisa: " + tenaga);
            
            // Cek apakah sampai puncak
            if (x == PUNCAK_X && y == PUNCAK_Y) {
                sampaiPuncak = true;
                System.out.println("  >> MENCAPAI PUNCAK MAHAMERU!");
                break;
            }
            
            // Cek jika tenaga habis sebelum mencapai puncak
            if (tenaga <= 0) {
                System.out.println("  >> TENAGA HABIS!");
                break;
            }
        }
        
        // Output hasil akhir
        System.out.println("\n==================================");
        System.out.println("HASIL PENDAKIAN:");
        System.out.println("==================================");
        
        if (masukJurang) {
            System.out.println("Jalur anda salah, anda masuk ke jurang/blank");
        } else if (istirahatSalah) {
            System.out.println("Mohon maaf, istirahat hanya diperbolehkan di Pos-pos yang tersedia");
        } else if (sampaiPuncak) {
            if (tenaga >= 0) {
                System.out.println("Selamat Pendakian anda berhasil mencapai Puncak Mahameru, sisa tenaga anda " + tenaga);
            } else {
                System.out.println("Jalur anda benar, tapi tenaga anda tidak akan kuat, coba jalur lain atau sempatkan istirahat terlebih dahulu");
            }
        } else if (tenaga <= 0 && !sampaiPuncak) {
            System.out.println("Jalur anda benar, tapi tenaga anda tidak akan kuat, coba jalur lain atau sempatkan istirahat terlebih dahulu");
        } else {
            System.out.println("Anda belum mencapai puncak, tenaga sisa: " + tenaga + ". Posisi terakhir: (" + x + "," + y + ")");
        }
        System.out.println("==================================");
    }
}