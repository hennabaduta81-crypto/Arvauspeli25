import java.util.Scanner;

public class Arvauspeli {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String oikeaNimi = "Henna";
        int arvaukset = 0;
        String arvaus = "";

        System.out.println("Tervetuloa arvauspeliin! Kirjoita 'loppu' lopettaaksesi.");

        while (true) {
            System.out.print("Arvaa nimi: ");
            arvaus = input.nextLine();
            arvaukset++;

            if (arvaus.equalsIgnoreCase("loppu")) {
                System.out.println("Peli lopetettiin.");
                break;
            } else if (arvaus.equals(oikeaNimi)) {
                System.out.println("Onnittelut! Arvasit oikein " + arvaukset + " yrityksellä.");
                break;
            } else {
                System.out.println("Väärin, yritä uudelleen.");
            }
        }

        input.close();
    }
}





