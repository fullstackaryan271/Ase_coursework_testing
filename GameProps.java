/**
 * University of Leeds, School of Computer Sciences 2026
 */
import java.awt.Dimension;

/**
 * store for game set-up data
 */
public class GameProps {
    public final int frameWidth;
    public final int frameHeight;
    public final int birdWidth;
    public final int birdHeight;
    public final int gravity;
    public final double pipesInterval;
    public final int frameRate;
    public final int userBoost;

    public GameProps(final Integer frameWidth, final Integer frameHeight,
                     final Integer birdWidth, final Integer birdHeight,
                     final Integer gravity, final int userBoost,
                     final double pipesInterval, final int frameRate){
        this.frameWidth = frameWidth;
        this.frameHeight = frameHeight;
        this.birdWidth = birdWidth;
        this.birdHeight = birdHeight;
        this.gravity = gravity;
        this.userBoost = userBoost;
        this.pipesInterval = pipesInterval;
        this.frameRate = frameRate;
    }

    public Dimension getFrameSize(){
        return new Dimension(frameWidth, frameHeight);
    }

    public int pipesIntervalMilliseconds(){
        return (int) (1000*pipesInterval);
    }

    public int framesIntervalMilliseconds(){
        return (1000/frameRate);
    }

    public String toString(){
        final String sep = ", ";
        StringBuilder sb = new StringBuilder("<GameProps: ");
        sb.append("frameWidth="    + frameWidth + sep);
        sb.append("frameHeight="   + frameHeight + sep);
        sb.append("birdWidth="     + birdWidth + sep);
        sb.append("birdHeight="    + birdHeight + sep);
        sb.append("gravity="       + gravity + sep);
        sb.append("userBoos="      + userBoost + sep);
        sb.append("pipesInterval=" + pipesInterval + sep);
        sb.append("frameRate="     + frameRate);
        sb.append(">");
        return sb.toString();
    }
}
