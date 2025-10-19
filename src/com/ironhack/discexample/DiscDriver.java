package com.ironhack.discexample;

import java.util.ArrayList;

public class DiscDriver {
    public static void main(String[] args) {
        ArrayList<Disc> discs = new ArrayList<>();

        // Add discs
        discs.add(new Disc("Pink Floyd", "The Dark Side of the Moon", 1973, 43.0));
        discs.add(new Disc("Daft Punk", "Discovery", 2001, 60.0));
        discs.add(new Disc("Adele", "25", 2015, 45.5));
        discs.add(new Disc("Coldplay", "Parachutes", 2000, 42.0));
        discs.add(new Disc("The Weeknd", "After Hours", 2020, 56.0));

        // Show all discs
        for (Disc disc : discs) {
            System.out.println(disc);
        }

        // Show one particular: the year of the third disc
        Disc thirdDisc = discs.get(2);
        System.out.println("\nYear of the third disc: " + thirdDisc.getYear());

        // Change the year of the third Disc
        thirdDisc.setYear(1983);
        System.out.println("Year after change " + thirdDisc.getYear());

        // Example: find if Coldplay is on the list
        String searchArtist = "Coldplay";
        boolean found = false;

        for(int i = 0; i < discs.size(); i++) {
            if(discs.get(i).getArtist().equalsIgnoreCase(searchArtist)){
                System.out.println("\nArtist " + searchArtist + " found at position: " + i);
                found = true;
            }
        }

        if (!found){
            System.out.println("\nArtist " + searchArtist + "not found");
        }



    }
}
