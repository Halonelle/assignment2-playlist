public class LabTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        }
        else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    public static void main(String[] args) {
        System.out.println("Normal cases");
        Artist artist = new Artist("Aru Nova", "pop", 2018);
        check("artist toString", artist.toString().equals("Aru Nova (pop, since 2018)"));

        Song a = new Song("A", artist, 185);
        Song b = new Song("B", artist, 60);
        Song c = new Song("C", artist, 100);
        check("185 seconds is 3:05", a.duration().equals("3:05"));

        a.play();
        a.play();
        a.like();
        check("like rate is 0.5", a.likeRate() == 0.5);

        Playlist list = new Playlist("Test", 3);
        check("add returns true", list.add(a) && list.add(b) && list.add(c));
        check("total is 345 seconds", list.totalSeconds() == 345);
        check("most played is A", list.mostPlayed() == a);
        check("moveUp swaps two songs", list.moveUp(1) && list.get(0) == b && list.get(1) == a);
        check("remove leaves no gap", list.remove(0) == b && list.getCount() == 2
                && list.get(0) == a && list.get(1) == c && list.get(2) == null);

        Song[] copy = list.getSongs();
        copy[0] = null;
        check("getSongs returns a copy", copy.length == 2 && list.get(0) == a);

        System.out.println("\nBoundary cases");
        check("years 1900 and 2026 are kept", new Artist("X", "pop", 1900).getDebutYear() == 1900
                && new Artist("X", "pop", 2026).getDebutYear() == 2026);
        check("years 1899 and 2027 become 0", new Artist("X", "pop", 1899).getDebutYear() == 0
                && new Artist("X", "pop", 2027).getDebutYear() == 0);
        check("1 and 3600 seconds are kept", new Song("X", artist, 1).getSeconds() == 1
                && new Song("X", artist, 3600).getSeconds() == 3600);
        check("3601 seconds becomes 0", new Song("X", artist, 3601).getSeconds() == 0);
        check("capacity 0 becomes 1", new Playlist("X", 0).getCapacity() == 1);
        check("capacity 101 becomes 100", new Playlist("X", 101).getCapacity() == 100);

        Playlist tie = new Playlist("Tie", 2);
        tie.add(b);
        tie.add(c);
        check("first song wins a tie", tie.mostPlayed() == b);
        check("full playlist rejects a song", !tie.add(a) && tie.getCount() == 2);
        check("moveUp(0) returns false", !tie.moveUp(0) && tie.get(0) == b);

        System.out.println("\nInvalid cases");
        Artist unknown = new Artist(null, " ", -5);
        check("bad artist becomes unknown", unknown.toString().equals("Unknown artist (other)"));
        check("unknown year is never active", !unknown.isActiveIn(2020));

        Song bad = new Song(null, null, -1);
        check("bad song gets default values", bad.getTitle().equals("Untitled")
                && bad.getArtist().getName().equals("Unknown artist") && bad.duration().equals("-:--"));
        check("like without plays is rejected", !bad.like() && bad.getLikes() == 0 && bad.likeRate() == 0.0);

        Playlist empty = new Playlist("", 5);
        check("blank name becomes New playlist", empty.getName().equals("New playlist"));
        check("null song is rejected", !empty.add(null));
        check("empty playlist has no most played song", empty.mostPlayed() == null);
        empty.add(a);
        check("same song twice is rejected", !empty.add(a) && empty.getCount() == 1);
        check("bad index gives null", empty.get(-1) == null && empty.get(1) == null
                && empty.remove(-1) == null && empty.remove(1) == null);

        System.out.println();
        System.out.println("passed: " + passed + ", failed: " + failed);
    }
}
