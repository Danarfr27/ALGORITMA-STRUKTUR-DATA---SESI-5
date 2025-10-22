public class HitungKamarKosong {
    public static void main(String[] args) {
        char[][] kamar = {
            {'*', '*', '*', 'X', '*'},
            {'*', '*', '*', '*', '*'},
            {'*', '*', '*', '*', '*'},
            {'*', '*', '*', '*', 'X'}
        };

        int jumlahKosong = 0;

        for (int i = 0; i < kamar.length; i++) {
            for (int j = 0; j < kamar[i].length; j++) {
                if (kamar[i][j] == '*') {
                    jumlahKosong++;
                }
            }
        }

        System.out.println("Jumlah kamar yang tersedia adalah " + jumlahKosong + " kamar");
    }
}