import java.util.Scanner;
class Test
{
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        int n=5;
        if(n==0)
        {
            System.out.print("Invalid Input");
        }
        else{
            n=Math.abs(n);
            for(int i=1;i<=n;i++)
            {
                int c=2;
                for(int j=1;j<=i;)
                {
                    int fc=0;
                    for(int k=1;k<=c;k++)
                    {
                        if(c%k==0)
                        fc++;
                    }
                    if(fc==2)
                    {
                        System.out.print(c+" ");
                        j++;
                    }
                    c++;
                }
                System.out.println();
            }
        }
            
        
    }
}