/**
 * RightArrow draws an arrow that points to the right using asterisks. The tail is on
 * the left and the head is a triangle on the right. Width is always an odd number so the
 * arrow has a single middle row.
 * 
 * @author Luis Castillo
 * @since 12/6/2026
 * @version v1.0
 */
public class RightArrow extends BasicShape
{
    private int tail;
    private int width;

    public RightArrow()
    {
        super();
        setArrowDim(5, 5);
    }

    public RightArrow(int xAdj, int yAdj, int tail, int width)
    {
        super(xAdj, yAdj);
        setArrowDim(tail, width);
    }

    public void setArrowDim(int tail, int width)
    {
        this.tail = tail;
        if (width % 2 == 0)
        {
            width++;
        }
        this.width = width;
    }

    public void drawShape()
    {
        int middle = width / 2;
        for (int row = 0; row < width; row++)
        {
            int dist = Math.min(row, width - 1 - row);

            drawSpaces(getXAdj());
            if (row == middle)
            {
                drawTail();
            }
            else
            {
                drawSpaces(tail);
            }
            System.out.print("*");            
            if (dist > 0)
            {
                drawSpaces(dist - 1);
                System.out.print("*");        
            }
            System.out.println();
        }
    }

    private void drawTail()
    {
        for (int i = 0; i < tail; i++)
        {
            System.out.print("*");
        }
    }

    private void drawSpaces(int count)
    {
        for (int i = 0; i < count; i++)
        {
            System.out.print(" ");
        }
    }
}