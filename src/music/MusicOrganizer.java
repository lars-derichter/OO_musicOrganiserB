package music;

import java.util.ArrayList;
import java.util.Collections;

/**
 * A class to hold details of audio tracks.
 * Individual tracks may be played.
 *
 * @author David J. Barnes and Michael Kölling
 * @version 2011.07.31
 */
public class MusicOrganizer {
  // An ArrayList for storing music tracks.
  private ArrayList<Track> tracks = new ArrayList<Track>();
  // A player for the music tracks.
  private MusicPlayer player = new MusicPlayer();
  // A reader that can read music files and load them as tracks.
  private TrackReader reader = new TrackReader();

  /**
   * Create a music.MusicOrganizer
   */
  public MusicOrganizer() {
    readLibrary("audio");
    System.out.println("Music library loaded. " + getNumberOfTracks() + " tracks.");
    System.out.println();
  }

  /**
   * Add a track file to the collection.
   *
   * @param filename The file name of the track to be added.
   */
  public void addFile(String filename) {
    tracks.add(new Track(filename));
  }

  /**
   * Add a track to the collection.
   *
   * @param track The track to be added.
   */
  public void addTrack(Track track) {
    tracks.add(track);
  }

  /**
   * Play a track in the collection and waits until it is finished
   *
   * @param index The index of the track to be played.
   */
  public void playTrack(int index) {
    if (indexValid(index)) {
      Track track = tracks.get(index);
      System.out.println("Now playing: " + track.getArtist() + " - " + track.getTitle());
      player.playSample(track.getFilename());
      System.out.println("... done: " + track.getArtist() + " - " + track.getTitle());
    }
  }

  /**
   * Return the number of tracks in the collection.
   *
   * @return The number of tracks in the collection.
   */
  public int getNumberOfTracks() {
    return tracks.size();
  }

  /**
   * List a track from the collection.
   *
   * @param index The index of the track to be listed.
   */
  public void listTrack(int index) {
    if (indexValid(index)) {
      System.out.print("music.Track " + index + ": ");
      Track track = tracks.get(index);
      System.out.println(track.getDetails());
    }
  }

  /**
   * Show a list of all the tracks in the collection.
   */
  public void listAllTracks() {
    System.out.println("music.Track listing: ");
    for (Track track : tracks) {
      System.out.println(track.getDetails());
    }
    System.out.println();
  }

  /**
   * Remove a track from the collection.
   *
   * @param index The index of the track to be removed.
   */
  public void removeTrack(int index) {
    if (indexValid(index)) {
      tracks.remove(index);
    }
  }

  /**
   * Play the first track in the collection, if there is one.
   */
  public void playFirst() {
    if (tracks.size() > 0) {
      player.playSample(tracks.get(0).getFilename());
    }
  }

  /**
   * Stop the player.
   */
  public void stopPlaying() {
    player.stop();
  }

  /**
   * Determine whether the given index is valid for the collection.
   * Print an error message if it is not.
   *
   * @param index The index to be checked.
   * @return true if the index is valid, false otherwise.
   */
  private boolean indexValid(int index) {
    // The return value.
    // Set according to whether the index is valid or not.
    boolean valid;

    if (index < 0) {
      System.out.println("Index cannot be negative: " + index);
      valid = false;
    } else if (index >= tracks.size()) {
      System.out.println("Index is too large: " + index);
      valid = false;
    } else {
      valid = true;
    }
    return valid;
  }

  private void readLibrary(String folderName) {
    ArrayList<Track> tempTracks = reader.readTracks(folderName, ".mp3");

    // Put all the tracks into the organizer.
    for (Track track : tempTracks) {
      addTrack(track);
    }
  }

  /**
   * Plays all tracks from the ArrayList tracks
   */
  public void playAllTracks() {
    for (Track track : tracks) {
      System.out.println("Now playing: " + track.getDetails());
      player.playSample(track.getFilename());
    }
  }

  /**
   * Plays all tracks in a random order
   */
  public void playAllTracksShuffled() {
    // we nemen een kopie die we dooreen kunnen schudden,
    // zo verandert de volgorde van tracks zelf niet
    ArrayList<Track> tempTracks = (ArrayList<Track>) tracks.clone();
    Collections.shuffle(tempTracks);
    System.out.println("De volgende tracks worden gespeeld.\n");

    for (Track track : tempTracks) {
      // we moeten de index weten die het nummer normaal heeft in tracks, dus tracks.indexOf
      System.out.println(tracks.indexOf(track) + ": " + track.getArtist() + " - " + track.getTitle());
    }

    for (Track track : tempTracks) {
      player.playSample(track.getFilename());
    }
  }

  /**
   * Plays all tracks by an Artist
   */
  public void playArtist(String artist) {
    String artistClean = artist.replaceAll("[^A-Za-z]", "");
    for (Track track : tracks) {
      if (artistClean.equalsIgnoreCase(track.getArtist().replaceAll("[^A-Za-z]", ""))) {
        System.out.println("Now playing: " + track.getDetails());
        player.playSample(track.getFilename());
      }
    }
  }

}
