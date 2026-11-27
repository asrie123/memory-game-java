package memory;
import java.io.File;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class amthang{
    Clip clipMain, clipTrue, clipFalse,clipWin;

    public amthang() {

        clipMain = loadMusic(xaobai.resolveAsset("audio/hs_q1.wav"));
        clipTrue = loadMusic(xaobai.resolveAsset("audio/true.wav"));
        clipWin = loadMusic(xaobai.resolveAsset("audio/bigwin.wav"));
    }

    public Clip loadMusic(String filepath) {
        try {
            File musicPath = new File(filepath);
            if (musicPath.exists()) {
                AudioInputStream audioInput = AudioSystem.getAudioInputStream(musicPath);
                Clip audioClip = AudioSystem.getClip();
                audioClip.open(audioInput);
                return audioClip;
            } else {
                System.out.println("Không tìm thấy file nhạc tại: " + filepath);
            }
        } catch (Exception ex) {
            System.out.println("Lỗi tải nhạc: " + filepath);
        }
        return null;
    }

    public void playMain() {
        if (clipMain != null) {
            clipMain.setFramePosition(0);
            clipMain.start();
            clipMain.loop(Clip.LOOP_CONTINUOUSLY);
        }
    }

    public void playTrue() {
        if (clipTrue != null) {
            if (clipTrue.isRunning()) {
                clipTrue.stop();
            }
            clipTrue.setFramePosition(0);
            clipTrue.start();
        }
    }

    public void playWin() {
        if (clipWin != null) {
            if (clipWin.isRunning()) {
                clipWin.stop();
            }
            clipWin.setFramePosition(0);
            clipWin.start();
        }
    }
    public void stopMain() {
        if (clipMain != null && clipMain.isRunning()) {
            clipMain.stop();
        }
    }
    public void stopWin()
    {
        if (clipWin != null && clipWin.isRunning()) {
            clipWin.stop();
        }
    }
}