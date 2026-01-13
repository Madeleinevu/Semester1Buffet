import java.util.Random;

class starter {
    public static void main(String[] args) {
        Random rand = new Random();
        while (true) {
            int number = rand.nextInt(1000) + 1;
            System.out.println(number);
        }
    }
}
