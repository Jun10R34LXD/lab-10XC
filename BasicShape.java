/**
 * BasicShape is the superclass for text-based shapes. It stores how far a shape is
 * shifted from the left edge (xAdj) and how many lines down it starts (yAdj).
 *
 * @author Luis Castillo
 * @since 12/6/2026
 * @version v1.0
 */
public class BasicShape
{
    private int xAdj;
    private int yAdj;

    public BasicShape()
    {
        xAdj = 0;
        yAdj = 0;
    }

    public BasicShape(int xAdj, int yAdj)
    {
        this.xAdj = xAdj;
        this.yAdj = yAdj;
    }

    public void setXAdj(int newXAdj)
    {
        xAdj = newXAdj;
    }

    public int getXAdj()
    {
        return xAdj;
    }

    public void setYAdj(int newYAdj)
    {
        yAdj = newYAdj;
    }

    public int getYAdj()
    {
        return yAdj;
    }


    public void drawShapeOn()
    {
        for (int i = 0; i < yAdj; i++)
        {
            System.out.println();
        }
    }
}