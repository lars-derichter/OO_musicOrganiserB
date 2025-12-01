package music;

public class TestMusicOrganiser {
    public static void main(String[] args) {
        MusicOrganizer m = new MusicOrganizer();

        m.listAllTracks();
        System.out.println(m.getNumberOfTracks());
        //music.Track t = new music.Track("");
        m.stopPlaying();
        m.playSample(9);

        //m.playTrack(1);


    }
}
