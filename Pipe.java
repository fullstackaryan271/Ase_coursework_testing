/**
 * University of Leeds, School of Computer Sciences 2026
 */
import java.awt.Image;

class Pipe extends Sprite{
    /**if true the bird has passed the pipe */
    boolean passed = false;

    Pipe(Image img, int x, int y, int width, int height) {
        super(img, x, y, width, height);
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder("<Pipe ");
        sb.append(super.toString());
        if(!passed){
            sb.append(" in use");
        }else{
            sb.append(" no longer used");
        }
        sb.append(">");

        return sb.toString();
    }
}
