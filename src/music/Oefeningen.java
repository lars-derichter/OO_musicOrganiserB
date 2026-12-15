package music;

public class Oefeningen {
  static void main(String[] args) {
    MusicPlayer player = new MusicPlayer();
    MusicOrganizer organizer = new MusicOrganizer();

    System.out.println("*** Oefening 1: test playSample");
    player.playSample("audio/BigBillBroonzy-BabyPleaseDontGo1.mp3");
    System.out.println();
//    System.out.println("*** Oefening 2: playAllTracks");
//    organizer.playAllTracks();
//    System.out.println();
//    System.out.println("*** Oefening 3/4: playAllTracksShuffled");
//    organizer.playAllTracksShuffled();
    System.out.println();
    System.out.println("*** Oefening 5: playArtist");
    organizer.playArtist("BliND$lemon  - JefferSON");
  }
}
