 class Fizzbuzz {
    public static void main(String args[])
    {
        int num=52;
        
        if(num%3==0 && num%5==0)
        {
            System.out.println("it is Fizz Buzz");
        }
        else if(num%3==0)
        {
            System.out.println("it is Fizz");
        }
        else if(num%5==0)
        {
            System.out.println("it is buzz");
        }
        else if(num%3==0 && num%5==0)
        {
            System.out.println("it is Fizz Buzz");
        }
        else{
            System.out.println("nothing");
        }
    }
    
}
