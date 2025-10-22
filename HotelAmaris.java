public class HotelAmaris {
    public static void main(String[] args) {
        char[][] kamar = {
            {'*', '*', '*', 'X', '*'},
            {'*', '*', '*', '*', '*'},
            {'*', '*', '*', '*', '*'},
            {'*', '*', '*', '*', 'X'}
        };

        for (int i = 0; i < kamar.length; i++) {
            for (int j = 0; j < kamar[i].length; j++) {
                if (kamar[i][j] == 'X') {
                    int lantai = 4 - i;
                    int noKamar = j + 1;
                    System.out.println("Tamu berada di Lantai " + lantai + " Kamar " + noKamar);
                }
            }
        }
    }
}