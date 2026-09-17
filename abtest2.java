abstract class Programing
{
    public abstract void Developer();
    public abstract void Rank();
}

abstract class HTML extends Programing
{
    @Override
    public void Developer()
    {
        System.out.println("Tim Berners Lee");
    }
}

class JAVA extends HTML
{
    @Override
    public void Rank()
    {
        System.out.println("3rd");
    }
}

public class abtest2
{
    public static void main(String[] args)
    {
        Programing h = new JAVA();

        h.Developer();
        h.Rank();
    }
}