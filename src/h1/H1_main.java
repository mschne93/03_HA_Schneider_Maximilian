package h1;

public class H1_main {
    public static void main(String[] args) {
        double guthaben = -100;
        double monEingang = 200;
        int rating = -2;
        boolean warnhinweis, negativ;
        negativ = guthaben < 0;

        if (guthaben > 0) {
            rating += 3;
        } else if (guthaben == 0) {
            rating += 2;
        } else {
            if (Math.abs(monEingang) >= Math.abs(guthaben)) {
                rating += 1;
            } else {
                rating -= 1;
            }
        }


        if (guthaben < 0 && Math.abs(monEingang) < Math.abs(guthaben) && rating < 0) {
            warnhinweis = true;
        } else {
            warnhinweis = false;
        }


        //System.out.println(negativ);
        //System.out.println(rating);
        //System.out.println(warnhinweis);
    }
}