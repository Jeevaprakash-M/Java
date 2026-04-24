public class Palindrome {
    public static void main(String args[])
    {
        int num=123;
        int sum=0;
        for(int i=0 ;i<=4;i++)
        {
            int dep=num%10;
            sum=sum+dep;
            num=num%10;

            
        
        }

        System.out.println(sum);
    }
    
}
