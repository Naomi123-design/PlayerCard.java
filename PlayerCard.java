public class PlayerCard {
    public static void main(String[] args) {
        String name  = "Ada";
        int    level = 7;
        double health= 92.5;
        boolean ishero=true;

        int score = 0;
        score = score + 10;
        score = score + 5;

        System.out.println("name:  " + name);
        System.out.println("level:  " + level);
        System.out.println("health:  " + health + "%");
        System.out.println("hero?:  " + ishero);
        System.out.println("score: " + score);

    }
}
