public class Main{
    public static void main(String[] args){
        Artist artist1 = new Artist("ITZY", "kpop", 2019);
        Artist artist2 = new Artist("RubyRain", "everything lol", 2012);
        Song song1 = new Song("WANNABE", artist1, 191);
        Song song2 = new Song("THAT'S A NO NO", artist1, 180);
        Song song3 = new Song("short song", artist2, 100);
        Song song4 = new Song("Sofiya", artist2, 152);
        Artist invalidA = new Artist("", null, 1502);
        Song invalidS = new Song("", null, -100);
        System.out.println("Invalid objects:");
        System.out.println("1. " + invalidA);
        System.out.println("2. " + invalidS);
        System.out.println();
        Playlist playlist1 = new Playlist("Favorites", 5);
        playlist1.add(song1);
        playlist1.add(song2);
        playlist1.add(song4);
        Playlist playlist2 = new Playlist("AnotherOne", 3);
        playlist2.add(song1);
        playlist2.add(song3);
        for(int i = 0; i < 5; i++) {
            playlist1.playAll();
            playlist2.playAll();
            if (i % 2 == 0) {
                for (int j = 0; j < playlist1.getCount(); j++) {
                    playlist1.get(j).like();
                }
            }
            if (i == 3) {
                for (int j = 0; j < playlist2.getCount(); j++) {
                    playlist2.get(j).like();
                }
            }
        }
        playlist1.printReport();
        System.out.println();
        playlist2.printReport();
        System.out.println();
        System.out.println("Plays of the shared song: " + song1.getTitle());
        System.out.println("Plays in playlist " + playlist1.getName() + ": " + playlist1.get(0).getPlays());
        System.out.println("Plays in playlist " + playlist2.getName() + ": " + playlist2.get(0).getPlays());
        System.out.println();
        playlist2.moveUp(1);
        System.out.println("moveUp(): ");
        playlist2.printReport();
        System.out.println();
        Song removed = playlist1.remove(1);
        System.out.println("remove(): ");
        playlist1.printReport();
        System.out.println("Removed song: " + removed);
        System.out.println();
        System.out.println("Most played song in playlist " + playlist1.getName() + ": " + playlist1.mostPlayed());
        System.out.println();
        Song[] copy = playlist2.getSongs();
        copy[0] = song2;
        System.out.println("getSongs(): ");
        System.out.println("1) Original - playlist2.get(0).getTitle(): " + playlist2.get(0).getTitle());
        System.out.println("2) Copy - copy[0].getTitle(): " + copy[0].getTitle());
    }
}
