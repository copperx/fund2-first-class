public class Swap
{
    public static void main(String[] args)
    {
        int a = 7;
        int b = 15;

        int temp = a; // Save the value of a in temp
        a = b;        // Overwrite a with b
        b = temp;     // Restore the original a in b
        
        System.out.println("a is " + a);
        System.out.println("b is " + b);
    }
}