public class jump {
    public static void main(String[] args) {
        // int a=10;
        // for(int i=0;i<=a;i++)
        // {
        //     if(i==5)
        //     {
        //         continue;
        //     }
        //     System.out.println(i);
             
        // }
        // for(int i=1;i<=10;i++)
        // {
        //     for(int j=0;j<3;j++)
        //     {
        //         System.out.print(i+""+j);
        //     }
        // }
        // int[] jp=new int[3];
        // jp[0]=1;
        // jp[2]=4;
        // System.out.println(jp[2 ]);
        // int[] num={1,2,3,4,5,6};
        // for(int i=0;i<=num.length-1;i++)
        // {
        //     if(num[i]%2==0)
        //     {
        //         System.out.println(num[i]+"it is even");
        //     }
        //     else{
        //         System.out.println(num[i]+ "it is odd");
        //     }
            
        // }
        int[][] matrix=new int[3][2];
        matrix[0][0]=1;
        matrix[1][1]=2;
        matrix[2][0]=3;
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<2;j++)
            {
                System.out.println(matrix[i][j]);
            }
        }

        
    }

    
}
