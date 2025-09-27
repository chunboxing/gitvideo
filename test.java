public class test {
    public static void main(String[] args) {
        int likes = 4035;
        int dislikes = 0;

        double total = ratio(likes, dislikes);
        System.out.println("Hello, World!");
        System.out.println("Total: " + total);
    }
    public static double ratio(int likes, int dislikes) {
        if (dislikes == 0) {
            return likes; // Avoid division by zero
        }
        return (double) likes / (dislikes + likes) * 100;
    }
}