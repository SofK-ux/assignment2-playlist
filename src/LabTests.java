public class LabTests{
    private static int passed = 0, failed = 0;
    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }
    public static void main(String[] args){
        //normal
        Artist a1 = new Artist("A1", "a1", 2020);
        check("valid artist fields", a1.getName().equals("A1") && a1.getGenre().equals("a1"));
        check("artist active in 2025", a1.isActiveIn(2025));
        Song s1 = new Song("S1", a1, 180);
        check("song duration formatted", s1.duration().equals("3:00"));
        //boundary
        Artist a2 = new Artist("", "", 1900);
        check("debut year 1900 accepted", a2.getDebutYear() == 1900);
        Song s2 = new Song("S2", a2, 1);
        check("1 second accepted", s2.getSeconds() == 1);
        Playlist p1 = new Playlist("P1", 100);
        check("playlist capacity 100 accepted", p1.getCapacity() == 100);
        //invalid
        Artist a3 = new Artist(null, "", -2026);
        check("invalid artist inputs fall back to defaults", a3.getName().equals("Unknown artist") && a3.getGenre().equals("other") && a3.getDebutYear() == 0);
        Song s3 = new Song("", null, 3636);
        check("invalid song inputs fall back to defaults", s3.getTitle().equals("Untitled") && s3.getSeconds() == 0);
        Playlist p2 = new Playlist(null, -5);
        check("invalid playlist inputs fall back to defaults", p2.getName().equals("New playlist") && p2.getCapacity() == 1);
        //getSongs() check
        Playlist p3 = new Playlist("P3", 3);
        p3.add(s1);
        Song[] copy = p3.getSongs();
        copy[0] = s2;
        check("modifying getSong() array does not change original", copy[0] != p3.get(0));
        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}
