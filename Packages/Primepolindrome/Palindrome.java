package numbers.secondary;
public class Palindrome
{
public static String isPol(int n)
{
	int rev = 0;
	int t = n;
	while (t > 0)
	{
		rev = rev * 10 + (t % 10);
		t = t / 10;
	}
	if (rev == n)
		return "Palindrome";
	return "Not a Palindrome";
}


}