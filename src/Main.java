public class Main {
    public static void main(String[] args) {
        Artist txt = new Artist("Tomorrow X Together", "k-pop", 2019);
        Artist kaiAngel = new Artist("Kai Angel", "hip-hop", 2022);
        Artist tvGirl = new Artist("TV Girl", "indie pop", 2010);
        Artist girlInRed = new Artist("girl in red", "indie pop", 2017);
        Artist darmenii = new Artist("Darmenii", null, 2026);

        Song angelBite = new Song("Angel Bite", txt, 153);
        Song warhol = new Song("andy warhol", kaiAngel, 176);
        Song blueHair = new Song("Blue Hair", tvGirl, 217);
        Song badIdea = new Song("bad idea!", girlInRed, 219);
        Song pon = new Song("pon 67", darmenii, 0);
        Song mine = new Song("Darmen Zhengissov", darmenii, 270);

        System.out.println("--- Artists ---");
        System.out.println(txt);
        System.out.println(kaiAngel);
        System.out.println(tvGirl);
        System.out.println(girlInRed);
        System.out.println(darmenii);
        System.out.println("TV Girl active in 2018: " + tvGirl.isActiveIn(2018));
        System.out.println("Kai Angel active in 2018: " + kaiAngel.isActiveIn(2018));
        System.out.println("pon 67 and Darmen Zhengissov have the same artist object: "
                + (pon.getArtist() == mine.getArtist()));

        System.out.println("\n--- Invalid data ---");
        Artist badArtist = new Artist("  ", null, 1500);
        Song badSong = new Song("", null, -20);
        System.out.println(badArtist);
        System.out.println(badSong);

        Playlist night = new Playlist("Night Drive", 5);
        night.add(warhol);
        night.add(angelBite);
        night.add(pon);
        night.add(mine);

        Playlist blue = new Playlist("Blue Mood", 4);
        blue.add(blueHair);
        blue.add(badIdea);
        blue.add(warhol);

        System.out.println("\n--- Playing and liking ---");
        System.out.println("Like before any play: " + warhol.like());
        night.playAll();
        night.playAll();
        blue.playAll();
        warhol.like();
        warhol.like();
        pon.like();
        blueHair.like();
        System.out.println("Second like for Blue Hair after one play: " + blueHair.like());
        System.out.printf("Like rate of andy warhol: %.2f%n", warhol.likeRate());

        System.out.println();
        night.printReport();
        System.out.println();
        blue.printReport();

        System.out.println("\n--- Shared song ---");
        System.out.println("Plays of andy warhol in Night Drive: " + night.get(0).getPlays());
        System.out.println("Plays of andy warhol in Blue Mood: " + blue.get(2).getPlays());
        System.out.println("Same object: " + (night.get(0) == blue.get(2)));

        System.out.println("\n--- mostPlayed, moveUp, remove ---");
        System.out.println("Most played in Night Drive: " + night.mostPlayed().getTitle());
        System.out.println("moveUp(2): " + night.moveUp(2));
        System.out.println("moveUp(0): " + night.moveUp(0));
        night.printReport();
        System.out.println("Removed: " + night.remove(0).getTitle());
        night.printReport();

        System.out.println("\n--- getSongs() is a copy ---");
        Song[] copy = night.getSongs();
        copy[0] = null;
        System.out.println("copy[0] after the change: " + copy[0]);
        System.out.println("First song in the playlist: " + night.get(0).getTitle());
    }
}
