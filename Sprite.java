/**
 * School of Computer Science, University of Leeds,  UK 2026
 */
import java.awt.Image;
import java.awt.Graphics;

/**
 * an image that is to be displayed.
 */
public class Sprite extends Rectangle implements Drawable, Moveable{
    protected Image img;

    /**
     * constructor
     */
    public Sprite(Image img, int x, int y, int width, int height){
        super(x, y, width, height);
        this.img= img;
    }

    /**
     * implement Drawable
     */
    public void draw(Graphics g){
        g.drawImage(img, topLeftX, topLeftY, width, height, null);
    }

    /**
     * implement Moveable
     * delX: change in x axis
     * delY: change in y axis
     */
    public void shift(final int delX, final int delY){
        this.topLeftX += delX;
        this.topLeftY += delY;
    }

    public static void main(String[] args){
        System.out.println("Test sprite");
        Sprite testSprite = new Sprite(null, 0, 0, 10, 10);

        testSprite.shift(5, -5);
        if (testSprite.topLeftX == 5){
            System.out.println("Sprite test pass");
        }{
            System.out.println("Sprite test fail");
        }
    }
}