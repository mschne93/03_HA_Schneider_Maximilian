package h2;

public class H2_main {
    public static void main(String[] args) {
        int jahr = 1608;
        boolean schalt = false;

        if (jahr % 400 == 0) {
            schalt = true;
        } else if (jahr % 100 == 0) {
            schalt = false;
        } else {
            schalt = (jahr % 4 == 0);
        }

        //System.out.println(jahr + ": " + schalt);
    }
}