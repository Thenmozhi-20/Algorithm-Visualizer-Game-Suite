package DSA_UI;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;

public class SuccessVideo {
	private MediaPlayer mediaPlayer;
    private MediaView mediaView;
    
    public MediaView show() {
        String path = getClass().getResource("/Resources/en0eSFELbB.mp4").toExternalForm();

        Media media = new Media(path);
        mediaPlayer = new MediaPlayer(media);
        mediaView = new MediaView(mediaPlayer);
        mediaView.setVisible(false);
        
        mediaView.setFitWidth(1270);
        mediaView.setFitHeight(650);
        mediaView.setPreserveRatio(true);
        
        return mediaView;
    }

    public MediaPlayer getMediaPlayer() {
        return mediaPlayer;
    }
}
