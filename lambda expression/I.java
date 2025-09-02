//lambda expression

interface I
{
  int m1(String a);
      public static void main(String[] args)
 	{
	 I obj=(a) -> {
          System.out.println(a);
          return 10;

          };
System.out.println(obj.m1("hi"));
	}
}
