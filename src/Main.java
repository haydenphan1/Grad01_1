public class Main {
    public static void main(String[] args)
    {
        int i = countUpByOne();
    }

    // This method will return a sequence from 0 up to 24 by 1
    public static int countUpByOne()
    {
        int i = 0;
        while (i < 25)
        {
            System.out.print(i + " ");
            i++;
        }
        return i;
    }
}