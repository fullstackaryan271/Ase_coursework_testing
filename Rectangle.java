/**
 * School of Computer Science, University of Leeds,  UK 2026
 */

/**
 * a rectangle in screen coordinates
 */
public class  Rectangle{
    /**x coordinate top left corner */
    int topLeftX;

    /**y coordinate top left corner */
    int topLeftY;

    /**size on X axis*/
    int width;

    /**y coordinate bottom right corner */
    int height;

    /**
     * constructor
     * @param x, x coordinate top left corner
     * @param y, y coordinate top left corner
     * @param width, x (horizontal) size
     * @param height, y (vertical) size
     */
    public Rectangle(final int x, final int y, final int width, final int height){
        this.topLeftX = x;
        this.topLeftY = y;
        this.width = width;
        this.height = height;
    }

    /**
     * get the x coordinate of the bottom right corner
     */
    public int bottomRightX(){
        return topLeftX+width;
    }

    /**
     * get the y coordinate of the bottom right corner
     */
    public int bottomRightY(){
        return topLeftY+height;
    }

    /**
     * test if an integer is in a given range
     * @param value, number to be tested
     * @param min, low bound
     * @param max, high bound must be greater than min
     * @return true if min<= value <= mix
     */
    protected boolean valueInRange(final int value, final int min, final int max){
        return (value >= min) && (value <= max);
    }

    /**
     * test for intersection of other box with this
     * @param lhs, the other box
     * @return true if there is an intersection
     */
    public boolean intersects(final Rectangle lhs)
    {
        final boolean xOverlap = valueInRange(this.topLeftX, lhs.topLeftX, lhs.bottomRightX()) ||
                                 valueInRange(lhs.topLeftX, this.topLeftX, this.bottomRightX());

        final boolean yOverlap = valueInRange(this.topLeftY, lhs.topLeftY, lhs.bottomRightY()) ||
                                 valueInRange(lhs.bottomRightY(), this.topLeftY, this.bottomRightY());

        return xOverlap && yOverlap;
    }

    /**
     * overrides Object
     * @see java.lang.Object#toString()
     */
    public String toString(){
        final String sep = ", ";
        StringBuffer sb = new StringBuffer("<");
        sb.append(this.topLeftX);
        sb.append(sep);
        sb.append(this.topLeftY);
        sb.append(sep);
        sb.append(this.width);
        sb.append(sep);
        sb.append(this.height);
        sb.append(">");

        return sb.toString();
    }

    /**
     * test for intesection
     */
    public static void rectTest(){
        Rectangle box0 = new Rectangle(0, 5, 10, 5);
        Rectangle box1 = new Rectangle(0, 0, 10, 10);

        if(box0.intersects(box1)){
            System.out.println("test intersection pass");
        }else{
            System.out.println("test intesection fail");
        }
    }

    public static void main(String[] args){
        System.out.println("Rectangle tests");
        rectTest();
    }
}
