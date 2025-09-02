package numbers.primary;
public class Prime
{
      public static String isPrime(int n)
	{
  	 for(int i=2;i<=n/2;i++)
	{
	 if(n%i==0)
	 return "not a prime";
	}
       if(n!=1)
	{
         return "Numbers is Prime";
	}
  return "Not a Prime";
	}
}