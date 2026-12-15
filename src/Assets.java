import javax.imageio.ImageIO;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;

/**
 * Loads game assets from the classpath so they work from a jar, from IntelliJ
 * (which copies the res folder to the classpath root) and from the repo root.
 */
public final class Assets {
    private Assets() {
    }

    /** Finds an asset by its name inside the res folder, e.g. "tank1.png". */
    public static URL url(String name) {
        URL url = Assets.class.getResource("/res/" + name);
        if (url == null) {
            url = Assets.class.getResource("/" + name);
        }
        if (url == null) {
            File file = new File("res", name);
            if (file.isFile()) {
                try {
                    url = file.toURI().toURL();
                } catch (MalformedURLException ignored) {
                    // fall through and report the asset as missing
                }
            }
        }
        return url;
    }

    private static URL require(String name) throws IOException {
        URL url = url(name);
        if (url == null) {
            throw new IOException("Missing asset: res/" + name);
        }
        return url;
    }

    public static BufferedImage image(String name) throws IOException {
        BufferedImage image = ImageIO.read(require(name));
        if (image == null) {
            throw new IOException("Unreadable image: res/" + name);
        }
        return image;
    }

    public static AudioInputStream audio(String name) throws IOException, UnsupportedAudioFileException {
        return AudioSystem.getAudioInputStream(require(name));
    }
}
