public class Playlist{
    private final String name;
    private final Song[] songs;
    private int count;
    public Playlist(String name, int capacity){
        if(name == null || name.isBlank()){
            this.name = "New playlist";
        }else{
            this.name = name;
        }
        if (capacity >= 1 && capacity <= 100){
            this.songs = new Song[capacity];
        }else if(capacity < 1){
            this.songs = new Song[1];
        }else{
            this.songs = new Song[100];
        }
        this.count = 0;
    }
    public String getName(){
        return name;
    }
    public int getCount(){
        return count;
    }
    public int getCapacity(){
        return songs.length;
    }
    public boolean add(Song s){
        for (int i = 0; i < count; i++){
            if (s == null || count >= songs.length || s == songs[i]){
                return false;
            }
        }
        songs[count] = s;
        count++;
        return true;
    }
    public Song get(int index){
        if(index >= 0 && index < count){
            return songs[index];
        }else{
            return null;
        }
    }
    public Song remove(int index){
        if(index < 0 || index >= count){
            return null;
        }else{
            Song removed = songs[index];
            for(int i = index; i < count - 1; i++){
                songs[i] = songs[i + 1];
            }
            songs[count - 1] = null;
            count--;
            return removed;
        }
    }
    public boolean moveUp(int index){
        if(index < 1 || index >= count){
            return false;
        }else{
            Song swap = songs[index];
            songs[index] = songs[index - 1];
            songs[index - 1] = swap;
            return true;
        }
    }
    public void playAll(){
        for(int i = 0; i < count; i++){
            songs[i].play();
        }
    }
    public int totalSeconds(){
        int sum = 0;
        for(int i = 0; i < count; i++){
            sum += songs[i].getSeconds();
        }
        return sum;
    }
    public Song mostPlayed(){
        if(count == 0){
            return null;
        }else{
            Song mostPlayedSong = songs[0];
            for(int i = 0; i < count; i++){
                if(songs[i].getPlays() > mostPlayedSong.getPlays()){
                    mostPlayedSong = songs[i];
                }
            }
            return mostPlayedSong;
        }
    }
    public Song[] getSongs(){
        Song[] same = new Song[count];
        for(int i = 0; i < count; i++){
            same[i] = songs[i];
        }
        return same;
    }
    @Override
    public String toString(){
        int m = totalSeconds() / 60;
        int s = totalSeconds() % 60;
        return name + ": " + count + "/" + getCapacity() + ", " + String.format("%d:%02d", m, s);
    }
    public void printReport(){
        System.out.println(toString());
        for(int i = 0; i < count; i++){
            System.out.println((i + 1) + ". " + songs[i].toString());
        }
    }
}
